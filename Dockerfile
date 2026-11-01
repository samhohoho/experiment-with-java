FROM postgres:18-alpine

ENV POSTGRES_USER=user
ENV POSTGRES_PASSWORD=password
ENV POSTGRES_DB=mydb

# COPY ./init-scripts/ /docker-entrypoint-initdb.d/

EXPOSE 5432