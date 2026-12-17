docker build -f db/Dockerfile -t my-postgres .
docker run -d --name pg -p 5433:5432 my-postgres

docker pull grafana/k6

C:\Users\hosam.chung\Desktop\jmc-9.1.2_windows-x64\JDK Mission Control> .\jmc.exe -vm "C:\Users\hosam.chung\.jdks\openjdk-25.0.2\bin\javaw.exe"

docker run --rm -i grafana/k6 run - -e VUS=10 -e DURATION=2s -e TARGET_URL="http://host.docker.internal:8080/api/pool/contend" < k6-script.js