import express from 'express';
import fuelReceiptRoute from './fuelReceiptRoute.js';

const routes = express.Router();
routes.use('/fuelReceipt', fuelReceiptRoute);

export default routes;
