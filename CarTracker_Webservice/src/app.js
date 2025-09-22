import express from 'express';
import routes from './routes/routes.js';
import swaggerUi from 'swagger-ui-express';
import cors from 'cors';
import fs from 'fs';

const swaggerFile = JSON.parse(fs.readFileSync('./src/swagger/swagger-output.json', 'utf-8'));

const app = express();
app.use(express.json({ limit: '120mb' }));
app.use(cors());
app.use('/api-docs', swaggerUi.serve, swaggerUi.setup(swaggerFile));
app.use('/carTracker', routes);

const port = 3001;

app.listen(port, () => {
  console.log(`Server started on Port ${port}`);
  console.log(`http://localhost:${port}/api-docs`);
});

export default app;
