import express from 'express';
import db from '../db/db.js';
import bcrypt from 'bcrypt';
import jwt from 'jsonwebtoken';
import ResponseModel from '../models/responseModel.js';
import ErrorResponseModel from '../models/errorResponseModel.js';

const authRoute = express.Router();
const User = db.user;
const JWT_SECRET = process.env.TOKEN_KEY;

authRoute.post('/register', async (req, res) => {
  try {
    const data = req.body;
    const hashedPassword = await bcrypt.hash(data.password, 10);

    await db.sequelize.transaction(async (t) => {
      const newUser = await User.create(
        {
          email: data.email,
          hashedPassword: hashedPassword,
        },
        { transaction: t }
      );
    });

    const token = jwt.sign({ email: data.email }, JWT_SECRET, { expiresIn: '7d' });
    return res.status(200).send(new ResponseModel(true, 'User registriert', { token: token }));
  } catch (error) {
    return res.status(500).send(new ErrorResponseModel(error));
  }
});

authRoute.post('/login', async (req, res) => {
  try {
    const data = req.body;

    const result = await User.findOne({
      attributes: ['hashedPassword'],
      where: {
        email: data.email,
      },
    });

    if (result == null) {
      console.log('kacke');
      return res.status(401).send(new ErrorResponseModel('User was not found'));
    }

    const isValid = await bcrypt.compare(data.password, result.hashedPassword);
    if (!isValid) return res.status(401).send('Ungültiges Passwort');

    const token = jwt.sign({ email: data.email }, JWT_SECRET, { expiresIn: '7d' });
    return res.status(200).send(new ResponseModel(true, 'Authentication successful', { token: token }));
  } catch (error) {
    return res.status(500).send(new ErrorResponseModel(error));
  }
});

export default authRoute;
