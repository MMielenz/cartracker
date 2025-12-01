import { expressjwt } from 'express-jwt';

const checkJwt = expressjwt({
  secret: process.env.TOKEN_KEY,
  algorithms: ['HS256'],
}).unless({
  path: ['/carTracker/auth/register', '/carTracker/auth/login', '/carTracker/auth/createOneTimeLogin', '/carTracker/auth/oneTimeLogin', /^\/api-docs\/?.*/],
});

export default checkJwt;
