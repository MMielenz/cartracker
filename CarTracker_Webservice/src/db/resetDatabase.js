import { Sequelize } from 'sequelize';
import db from './db.js';

const startTime = performance.now();
const dbName = 'carTracker';

const adminSequelize = new Sequelize('postgres', 'postgres', 'example', {
  host: 'db_service',
  dialect: 'postgres',
});

try {
  const [results] = await adminSequelize.query(`SELECT 1 FROM pg_database WHERE datname = '${dbName}'`);

  if (results.length === 0) {
    await adminSequelize.query(`CREATE DATABASE "${dbName}"`);
    console.log('Database CarTracker created successfully!');
  }

  await db.sequelize.drop();
  await db.sequelize.sync();

  console.log('\nTables were created');
  console.log('\nThe database was reset and synchronized!');
} catch (err) {
  console.error('Error creating database:', err.message);
} finally {
  await adminSequelize.close();
  await db.sequelize.close();
}

const endTime = performance.now();
console.log(`The script took ${(endTime - startTime).toFixed(2)} milliseconds`);
