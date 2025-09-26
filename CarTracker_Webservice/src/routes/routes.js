import express from 'express';
import fuelReceiptRoute from './fuelReceiptRoute.js';
import authRoute from './authRoute.js';

const routes = express.Router();
routes.use('/fuelReceipt', fuelReceiptRoute);
routes.use('/auth', authRoute);

export default routes;
