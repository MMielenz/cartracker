FROM node:24

WORKDIR /webservice

COPY . /webservice

RUN npm install
RUN npm run swagger

EXPOSE 3001

CMD ["npm", "start"]