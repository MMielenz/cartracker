import swaggerAutogen from 'swagger-autogen';

const doc = {
  info: {
    title: 'Cartracker API',
    description: 'This API handels authentication and database operations for the CarTracker-App',
  },
  host: `${process.env.IP_HOST ?? 'localhost'}:${3001}`,
  schemes: ['https'],
  basePath: '/',
  // basePath: '/carTracker', // zeigt zwar die swagger schöner an, aber macht fehler

  tags: [
    { name: 'Authentication', description: 'Authentication endpoints' },
    { name: 'Car', description: 'Car related endpoints' },
    { name: 'FuelReceipt', description: 'Fuel receipt management' }
  ],

  // Security Definition for Bearer Token
  securityDefinitions: {
    bearerAuth: {
      type: 'apiKey',
      name: 'Authorization', // Headertype
      in: 'header',
      description: 'Bearer token im Format: Bearer <token>',
    },
  },

  security: [
    {
      bearerAuth: [],
    },
  ],
};

const outputFile = './swagger-output.json';
const routes = ['../app.js'];

swaggerAutogen()(outputFile, routes, doc)
  .then(() => {
    console.log('Swagger documentation successfully generated.');
    process.exit(0);
  })
  .catch((err) => {
    console.error('Error with generating the swagger-doc:', err);
    process.exit(1);
  });
