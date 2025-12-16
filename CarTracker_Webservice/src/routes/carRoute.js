import express from 'express';
import ResponseModel from '../models/responseModel.js';
import ErrorResponseModel from '../models/errorResponseModel.js';
import db from '../db/db.js';

const carRoute = express.Router();

carRoute.post('/add', async (req, res) => {
  // #swagger.tags = ['Car']
  try {
    const data = req.body;

    if (req.auth.id == null) {
      return res.status(400).send(new ErrorResponseModel('Your token is out of date'));
    }

    const result = await db.sequelize.transaction(async (t) => {
      const newCar = await db.car.create(
        {
          id: data.id,
          userId: req.auth.id,
          name: data.name,
          fuelType: data.fuelType,
        },
        { transaction: t }
      );
      return newCar;
    });

    return res.status(200).send(new ResponseModel(true, 'Entry successfully added', result));
  } catch (error) {
    return res.status(400).send(new ErrorResponseModel(error));
  }
});

carRoute.get('/getAll', async (req, res) => {
  // #swagger.tags = ['Car']
  try {
    if (req.auth.id == null) {
      return res.status(400).send(new ErrorResponseModel('Your token is out of date'));
    }

    const cars = await db.car.findAll({
      attributes: { exclude: ['userId'] },
      where: { userId: req.auth.id },
    });

    return res.status(200).send(new ResponseModel(true, 'All receipts for the user', cars));
  } catch (error) {
    return res.status(400).send(new ErrorResponseModel(error));
  }
});

export default carRoute;
