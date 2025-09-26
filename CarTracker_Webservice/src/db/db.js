import { Sequelize } from 'sequelize';
import User from './models/userSequelize.js';

// const username = process.env.MARIADB_USERNAME;
// const password = process.env.MARIADB_PASSWORD;
// const host = process.env.MARIADB_HOST;

const username = 'postgres';
const password = 'example';
const host = 'db_service';
const database = 'carTracker';

const sequelize = new Sequelize(database, username, password, {
  host: host,
  port: 5432,
  dialect: 'postgres',
  ssl: true,
  logging: false,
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

// // Tables
// db.projectProposal = ProjectProposal(sequelize, Sequelize);
// db.attachment = Attachment(sequelize, Sequelize);
db.user = User(sequelize, Sequelize);
// // Relations
// db.projectProposal.hasMany(db.attachment);
// db.attachment.belongsTo(db.projectProposal);

export default db;
