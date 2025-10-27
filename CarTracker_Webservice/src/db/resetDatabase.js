import db from './db.js';

const startTime = performance.now();

try {
  await db.sequelize.sync({ force: true, logging: false });
  console.log('\nThe database was reset and synchronized!');
} catch (error) {
  console.error('Error creating database:', err.message);
} finally {
  await db.sequelize.close();
}

const endTime = performance.now();
console.log(`The script took ${(endTime - startTime).toFixed(2)} milliseconds`);
