import { expressjwt } from 'express-jwt';

const checkJwt = expressjwt({
  secret: process.env.TOKEN_KEY,
  algorithms: ['HS256'],
}).unless({
  path: ['/carTracker/auth/register', '/carTracker/auth/login', /^\/api-docs\/?.*/],
});

export default checkJwt;
