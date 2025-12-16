import express from 'express';
import ResponseModel from '../models/responseModel.js';
import ErrorResponseModel from '../models/errorResponseModel.js';
import db from '../db/db.js';

const fuelReceiptRoute = express.Router();

fuelReceiptRoute.post('/add', async (req, res) => {
  // #swagger.tags = ['FuelReceipt']
  try {
    const data = req.body;

    if (req.auth.id == null) {
      return res.status(400).send(new ErrorResponseModel('Your token is out of date'));
    }

    const result = await db.sequelize.transaction(async (t) => {
      const newReceipt = await db.fuelReceipt.create(
        {
          // pk
          id: data.id,
          // values
          date: data.date,
          cost: data.cost,
          fuelAmount: data.fuelAmount,
          kilometerReading: data.kilometerReading,
          hasRefueledFully: data.hasRefueledFully,
          // foreignKeys
          userId: req.auth.id,
          carId: data.carId,
        },
        { transaction: t }
      );
      return newReceipt;
    });
    return res.status(200).send(new ResponseModel(true, 'Entry successfully added', result));
  } catch (error) {
    return res.status(400).send(new ErrorResponseModel(error));
  }
});

fuelReceiptRoute.get('/getAll', async (req, res) => {
  // #swagger.tags = ['FuelReceipt']
  try {
    if (req.auth.id == null) {
      return res.status(400).send(new ErrorResponseModel('Your token is out of date'));
    }

    const receipts = await db.fuelReceipt.findAll({
      include: {
        model: db.car,
        attributes: { exclude: ['userId'] },
      },
      attributes: { exclude: ['userId', 'carId'] },
      where: { userId: req.auth.id },
      order: [['date', 'DESC']],
    });

    return res.status(200).send(new ResponseModel(true, 'All receipts for the user', receipts));
  } catch (error) {
    return res.status(400).send(new ErrorResponseModel(error));
  }
});

export default fuelReceiptRoute;
