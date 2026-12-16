docker build -f db/Dockerfile -t my-postgres .
docker run -d --name pg -p 5433:5432 my-postgres
