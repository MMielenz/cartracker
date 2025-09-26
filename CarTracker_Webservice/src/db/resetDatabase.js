import db from './db.js';

const User = db.user;

await db.sequelize.drop();
await db.sequelize.sync();
console.log('\nTable was created\n');
