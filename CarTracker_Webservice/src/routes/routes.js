import express from 'express';
import fuelReceiptRoute from './fuel_receipt/fuelReceipt_route.js';

const routes = express.Router();
routes.use('/fuelReceipt', fuelReceiptRoute);

export default routes;
