import { Sequelize } from 'sequelize';
import User from './models/userSequelize.js';
import FuelReceipt from './models/fuelReceiptSequelize.js';
import Car from './models/carSequelize.js';


const host = process.env.POSTGRES_HOST;
const username = process.env.POSTGRES_USERNAME;
const password = process.env.POSTGRES_PASSWORD;
const database = process.env.POSTGRES_DATABASE;


const sequelize = new Sequelize(database, username, password, {
  host: host,
  port: 5432,
  dialect: 'postgres',
  ssl: true,
  // logging: false,
  define: {
    timestamps: false,
  },
});

sequelize
  .authenticate()
  .then(() => console.log('Connection has been established successfully.'))
  .catch((err) => console.error('Unable to connect to the database:', err));

const db = {};
db.Sequelize = Sequelize;
db.sequelize = sequelize;

// Tables
db.user = User(sequelize, Sequelize);
db.fuelReceipt = FuelReceipt(sequelize, Sequelize);
db.car = Car(sequelize, Sequelize);

// Relations
// user - fuelReceipt
db.user.hasMany(db.fuelReceipt, {
  foreignKey: 'userId',
});
db.fuelReceipt.belongsTo(db.user, {
  foreignKey: 'userId',
});
// user - car
db.user.hasMany(db.car, {
  foreignKey: 'userId',
});
db.car.belongsTo(db.user, {
  foreignKey: 'userId',
});
// fuelReceipt - car
db.car.hasMany(db.fuelReceipt, {
  foreignKey: 'carId',
});
db.fuelReceipt.belongsTo(db.car, {
  foreignKey: 'carId',
});

export default db;
