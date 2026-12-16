FROM postgres:18-alpine

ENV POSTGRES_USER=user
ENV POSTGRES_PASSWORD=password
ENV POSTGRES_DB=mydb

COPY ./db/scripts/init-employees.sql /docker-entrypoint-initdb.d/

EXPOSE 5432