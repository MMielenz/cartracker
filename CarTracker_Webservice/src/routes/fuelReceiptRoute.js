import express from 'express';
import ResponseModel from '../models/responseModel.js';
import ErrorResponseModel from '../models/errorResponseModel.js';
import db from '../db/db.js';

const fuelReceiptRoute = express.Router();
// const FuelReceipt = db.FuelReceipt;

const fuelReceipts = [];

fuelReceiptRoute.post('/add', async (req, res) => {
  try {
    const data = req.body;

    const newReceipt = {
      car: data.car,
      date: data.date,
      cost: data.cost,
      fuelAmount: data.fuelAmount,
    };
    fuelReceipts.push(newReceipt);

    console.log(newReceipt);

    return res.status(200).send(new ResponseModel(true, 'Entry successfully added', newReceipt));
  } catch (error) {
    return res.status(400).send(new ErrorResponseModel(error));
  }
});

fuelReceiptRoute.get('/getAll', async (req, res) => {
  return res.status(200).send(new ResponseModel(true, 'Success', fuelReceipts));
});

export default fuelReceiptRoute;
