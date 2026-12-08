FROM eclipse-temurin:21-jdk

WORKDIR /opt/plazmodrive

COPY backend/payara-micro.jar /opt/plazmodrive/payara-micro.jar
COPY backend/target/plazmodrive.war /opt/plazmodrive/plazmodrive.war

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "/opt/plazmodrive/payara-micro.jar", "--deploy", "/opt/plazmodrive/plazmodrive.war", "--port", "8081"]
