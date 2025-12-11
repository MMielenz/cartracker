import express from 'express';
import bcrypt from 'bcrypt';
import jwt from 'jsonwebtoken';
import crypto from 'crypto';
import db from '../db/db.js';
import ResponseModel from '../models/responseModel.js';
import ErrorResponseModel from '../models/errorResponseModel.js';
import sendMail from '../nodemailer/sendMail.js';
import { oneTimePasswordText } from '../nodemailer/mailTexts.js';

const authRoute = express.Router();
const JWT_SECRET = process.env.TOKEN_KEY;
const genToken = (id, email) => jwt.sign({ id: id, email: email }, JWT_SECRET, { expiresIn: '7d' });

authRoute.post('/register', async (req, res) => {
  try {
    const data = req.body;
    const hashedPassword = await bcrypt.hash(data.password, 10);

    const userForMail = await db.user.findOne({ where: { email: data.email } });
    if (userForMail != null) {
      return res.status(401).send(new ErrorResponseModel('A User already exists for this email'));
    }

    let newUser;
    await db.sequelize.transaction(async (t) => {
      newUser = await db.user.create(
        {
          email: data.email,
          hashedPassword: hashedPassword,
        },
        { transaction: t }
      );
    });

    const token = genToken(newUser.id, data.email);
    return res.status(200).send(new ResponseModel(true, 'User registered', { token: token }));
  } catch (error) {
    return res.status(500).send(new ErrorResponseModel(error));
  }
});

authRoute.post('/login', async (req, res) => {
  try {
    const data = req.body;

    const result = await db.user.findOne({
      attributes: ['id', 'hashedPassword'],
      where: {
        email: data.email,
      },
    });

    if (result == null) {
      return res.status(401).send(new ErrorResponseModel('User was not found'));
    }

    const isValid = await bcrypt.compare(data.password, result.hashedPassword);
    if (!isValid) return res.status(401).send(new ErrorResponseModel('Invalid Password'));

    const token = genToken(result.id, data.email);
    return res.status(200).send(new ResponseModel(true, 'Authentication successful', { token: token }));
  } catch (error) {
    return res.status(500).send(new ErrorResponseModel(error));
  }
});

authRoute.post('/createOneTimeLogin', async (req, res) => {
  try {
    const data = req.body;

    const oneTimePassword = crypto.randomBytes(6).toString('hex');
    const hashedOneTimePassword = await bcrypt.hash(oneTimePassword, 10);

    let noUser = false;
    await db.sequelize.transaction(async (t) => {
      const [affectedRows] = await db.user.update(
        {
          hashedOneTimePassword: hashedOneTimePassword
        },
        {
          where: {
            email: data.email
          },
          transaction: t,
        }
      );

      if (affectedRows === 0) {
        noUser = true;
        return;
      }

      // send mail
      const subject = 'Einmalpasswort';
      const text = oneTimePasswordText(data.email, oneTimePassword);
      await sendMail(data.email, subject, text);
    });
    if (noUser) return res.status(401).send(new ErrorResponseModel("No user has been found"))

    return res.status(200).send(new ResponseModel(true, 'Password generated and send', {}));
  } catch (error) {
    return res.status(500).send(new ErrorResponseModel(error));
  };
});

authRoute.post('/oneTimeLogin', async (req, res) => {
  try {
    const data = req.body;

    const result = await db.user.findOne({
      attributes: ['id', 'hashedOneTimePassword'],
      where: {
        email: data.email,
      },
    });

    if (result == null) {
      return res.status(401).send(new ErrorResponseModel('User was not found'));
    }

    const isValid = await bcrypt.compare(data.oneTimePassword, result.hashedOneTimePassword);
    if (!isValid) return res.status(401).send(new ErrorResponseModel('Invalid Password'));

    const token = genToken(result.id, data.email);
    return res.status(200).send(new ResponseModel(true, 'Authentication successful', { token: token }));
  } catch (error) {
    return res.status(500).send(new ErrorResponseModel(error));
  };
});

authRoute.patch('/setNewPassword', async (req, res) => {
  try {
    const data = req.body;
    console.log(data);

    if (data.email !== req.auth.email) {
      return res.status(401).send(new ErrorResponseModel("Invalid Token for the provided e-mail"))
    }

    const hashedPassword = await bcrypt.hash(data.password, 10);
    let user;
    await db.sequelize.transaction(async (t) => {
      const [affectedRows] = await db.user.update(
        {
          hashedOneTimePassword: null,
          hashedPassword: hashedPassword
        },
        {
          where: {
            email: req.auth.email
          },
          transaction: t,
        }
      );

      if (affectedRows === 0) {
        return res.status(401).send(new ErrorResponseModel("No user has been found"))
      }

      user = await db.user.findOne(
        {
          where: { email: req.auth.email }
        }
      );
    });

    const token = genToken(user.id, req.auth.email);
    return res.status(200).send(new ResponseModel(true, 'Authentication successful', { token: token }));
  } catch (error) {
    console.log(error);
    return res.status(500).send(new ErrorResponseModel(error));
  };
});

export default authRoute;
