# --- ETAPA 1: El Constructor ---
# Usamos una imagen de Maven con Java 17 para "compilar" el proyecto
FROM maven:3.8-openjdk-17 AS build

# Creamos una carpeta de trabajo
WORKDIR /app
# Copiamos el "molde" de maven
COPY pom.xml .
# Copiamos todo el código fuente
COPY src ./src

# Corremos el comando de Maven para crear el .jar (el paquete final)
RUN mvn clean package -DskipTests

# --- ETAPA 2: El Paquete Final ---
# Usamos una imagen ligera que SOLO tiene Java 17 para correr
FROM openjdk:17-slim

# Creamos una carpeta de trabajo
WORKDIR /app

# Copiamos SÓLO el .jar que se creó en la Etapa 1
COPY --from=build /app/target/*.jar app.jar

# Le decimos a Docker que este programa usa el puerto 8080
EXPOSE 8080

# El comando final para arrancar el programa
ENTRYPOINT ["java", "-jar", "app.jar"]