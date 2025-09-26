import crypto from 'crypto';
import express from 'express';

const authRoute = express.Router();
const nonces = new Map();
const sha256 = (buffer) => crypto.createHash('sha256').update(buffer).digest();

const users = {
  alice: {
    saltBase64: 'vL5xkMfprVrXf8Ns8UI0vQ==', // Beispiel-Salt (Base64)
    verifierBase64: 'B+57c54y1mSbrqYDFvWvU4zzmHXqxJ9x9PzOq+JwsXk=', // PBKDF2 Ergebnis Base64
  },
};

authRoute.get('/challange', async (req, res) => {
  const username = req.query.username;
  const user = users[username];
  if (!user) return res.status(404).json({ error: 'User not found' });

  const nonce = crypto.randomBytes(16).toString('hex');
  nonces.set(username, { nonce, created: Date.now() });

  const storedVerifier = Buffer.from(user.verifierBase64, 'base64');
  const proof = sha256(Buffer.concat([storedVerifier, Buffer.from(nonce, 'utf8')]));

  res.json({
    salt: user.saltBase64,
    nonce,
    proof: proof.toString('base64'),
  });
});

// setInterval(() => {
//   const now = Date.now();
//   for (const [username, { created }] of nonces.entries()) {
//     if (now - created > 60000) nonces.delete(username);
//   }
// }, 30000);

export default authRoute;
