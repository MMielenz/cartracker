import express from 'express';

const fuelReceiptRoute = express.Router();

const fuelReceipts = [];

fuelReceiptRoute.post('/add', async (req, res) => {
  const data = req.body;
  fuelReceipts.push(data);
  return res.status(200).send('Yeah');
});

fuelReceiptRoute.get('/getAll', async (req, res) => {
  return res.status(200).send(fuelReceipts);
});

export default fuelReceiptRoute;
