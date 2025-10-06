import swaggerAutogen from 'swagger-autogen';

const doc = {
  info: {
    title: 'My API',
    description: 'Description',
  },
  host: `${process.env.IP_HOST ?? 'localhost'}:${3001}`,
  schemes: ['https'],

  // Security Definition für Bearer Token
  securityDefinitions: {
    bearerAuth: {
      type: 'apiKey', // apiKey für Header Auth
      name: 'Authorization', // Header-Name
      in: 'header', // im Header
      description: 'Bearer token im Format: Bearer <token>',
    },
  },

  // Global setzen, dass alle Endpunkte den Bearer Token brauchen
  security: [
    {
      bearerAuth: [],
    },
  ],
};

const outputFile = './swagger-output.json';
const routes = ['../app.js'];

swaggerAutogen()(outputFile, routes, doc).then(async () => {
  await import('../app.js');
});
