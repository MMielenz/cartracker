import express from 'express';
import routes from './routes/routes.js';
import swaggerUi from 'swagger-ui-express';
import cors from 'cors';
import fs from 'fs';
import https from 'https';
import checkJwt from './middleware/checkJwt.js';
import errorHandling from './middleware/globalErrorHandling.js';

const swaggerFile = JSON.parse(fs.readFileSync('./src/swagger/swagger-output.json', 'utf-8'));
const swaggerOptions = {
  swaggerOptions: {
    authAction: {
      bearerAuth: {
        name: 'bearerAuth',
        schema: {
          type: 'http',
          scheme: 'bearer',
          bearerFormat: 'JWT',
        },
        value:
          'Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6MSwiZW1haWwiOiJ0ZXN0QGdtYWlsLmNvbSIsImlhdCI6MTc2MTAzMTc5MiwiZXhwIjoxNzYxNjM2NTkyfQ.KxmY--ihcyN3L56mCOgkqc4H5ts1m04p1DOTJm-LFkQ',
      },
    },
  },
};
const key = fs.readFileSync('./certificates/selfsigned.key', 'utf-8');
const cert = fs.readFileSync('./certificates/selfsigned.crt', 'utf-8');
const options = {
  key: key,
  cert: cert,
};

const app = express();
app.use(
  cors({
    origin: true, // allows all Origins
    credentials: true,
  })
);
app.use(express.json({ limit: '120mb' }));
app.use(checkJwt);
app.use(errorHandling);
app.use('/api-docs', swaggerUi.serve, swaggerUi.setup(swaggerFile, swaggerOptions));
app.use('/carTracker', routes);

const server = https.createServer(options, app);
const port = 3001;

server.listen(port, () => {
  console.log(`Server started on Port ${port}`);
  console.log(`https://${process.env.IP_HOST ?? 'localhost'}:${port}/api-docs`);
});

export default app;
