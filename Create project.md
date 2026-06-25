## Create producer project
mvn io.quarkus.platform:quarkus-maven-plugin:3.36.2:create  -DprojectGroupId=com.example  -DprojectArtifactId=kafka-producer -Dextensions="kafka-client,rest-jackson"

## Create consumer project
mvn io.quarkus.platform:quarkus-maven-plugin:3.36.2:create   -DprojectGroupId=com.example   -DprojectArtifactId=kafka-consumer   -Dextensions="kafka-client,rest-jackson"

## run kafka container
open cmd on docker-compose.yml path and run: 
docker compose up -d

# docker compose up -d démarrer les services définis dans le fichier docker-compose.yml (ou compose.yaml)
La commande up :
  crée les conteneurs s'ils n'existent pas ;
  télécharge les images Docker si nécessaire ;
  crée le réseau entre les conteneurs ;
  démarre les conteneurs.

Avec -d :
  docker compose up -d
  les conteneurs démarrent en arrière-plan 

## Afficher la liste des conteneurs Docker en cours d'exécution.
docker ps