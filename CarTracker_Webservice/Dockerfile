FROM node:24

WORKDIR /webservice

COPY . /webservice

RUN npm install
# RUN if [ ! -f ./certificates/selfsigned.key ] || [ ! -f ./certificates/selfsigned.crt ]; then \
#     echo "Generating self-signed certificate..."; \
#     openssl req -x509 -nodes -days 365 -newkey rsa:2048 \
#     -keyout ./certificates/selfsigned.key \
#     -out ./certificates/selfsigned.crt \
#     -subj "/C=DE/ST=BAY/L=Plattling/O=CarTracker/CN=localhost"; \
#     else \
#     echo "Certificate already exists. Skipping."; \
#     fi

EXPOSE 3001

CMD ["npm", "start"]