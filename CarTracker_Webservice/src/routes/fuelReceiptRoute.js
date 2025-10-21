import express from 'express';
import ResponseModel from '../models/responseModel.js';
import ErrorResponseModel from '../models/errorResponseModel.js';
import db from '../db/db.js';

const fuelReceiptRoute = express.Router();

fuelReceiptRoute.post('/add', async (req, res) => {
  try {
    const data = req.body;

    if (req.auth.id == null) {
      return res.status(400).send(new ErrorResponseModel('Your token is out of date'));
    }

    let newReceipt;
    const result = await db.sequelize.transaction(async (t) => {
      newReceipt = await db.fuelReceipt.create(
        {
          id: data.id,
          userId: req.auth.id,
          car: data.car,
          date: data.date,
          cost: data.cost,
          fuelAmount: data.fuelAmount,
          kilometerReading: data.kilometerReading,
          hasRefueledFully: data.hasRefueledFully,
        },
        { transaction: t }
      );
    });
    console.log(newReceipt);
    return res.status(200).send(new ResponseModel(true, 'Entry successfully added', newReceipt));
  } catch (error) {
    console.log(error);
    return res.status(400).send(new ErrorResponseModel(error));
  }
});

fuelReceiptRoute.get('/getAll', async (req, res) => {
  try {
    const data = req.body;

    if (req.auth.id == null) {
      return res.status(400).send(new ErrorResponseModel('Your token is out of date'));
    }

    const receipts = await db.fuelReceipt.findAll({
      attributes: { exclude: ['userId'] },
      where: { userId: req.auth.id },
      order: [['date', 'DESC']],
    });

    return res.status(200).send(new ResponseModel(true, 'All receipts for the user', receipts));
  } catch (error) {
    console.log(error);
    return res.status(400).send(new ErrorResponseModel(error));
  }
});

export default fuelReceiptRoute;
