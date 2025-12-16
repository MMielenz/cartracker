import swaggerAutogen from 'swagger-autogen';

const doc = {
  info: {
    title: 'My API',
    description: 'Description',
  },
  host: `${process.env.IP_HOST ?? 'localhost'}:${3001}`,
  schemes: ['https'],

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
