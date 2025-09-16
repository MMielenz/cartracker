import express from 'express';

const app = express();
pp.use(express.json({ limit: '120mb' }));

const port = 3001;

app.listen(port, () => {
  console.log(`Server started on Port ${port}`);
});

export default app;
