#Etape 1: Construire l'application
FROM maven:3.8.3-openjdk-17 AS builder
WORKDIR /app

#copier le fichier de configfuration Maven et le code source
COPY pom.xml .
COPY src ./src

#telecharger les depandances et construire le projet
RUN mvm clean package -DskipTests

#Etape 2: executer l'application
FROM openjdk:17-alpine
WORKDIR /app

# copier le JAR de l'etape precedente
COPY --from=builder /app/target/*.jar app.jar

# Expose le port de votre application
EXPOSE 8070

#Commande pour demarrer votre application
ENTRYPOINT ["java", "-jar", "app.jar"]


#
#COPY . /app
#RUN mvn clean package -DskipTests
#
#FROM openjdk:17-alpine AS prod
#ENV PROFILE prod
#COPY --from=builder /app/target/*.jar /app.jar
#COPY config ./config
#CMD java -jar -Dspring.profiles.active=$PROFILE /app.jar
#EXPOSE 8070