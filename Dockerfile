# Use eclipse-temurin as the parent image (openjdk is deprecated)
FROM eclipse-temurin:17-jdk

# Set the working directory in the container
WORKDIR /app

# Copy the current directory contents into the container at /app
COPY . /app

# Compile the Java files
# We need to include the MySQL connector in the classpath during compilation and runtime
RUN javac -cp "src:src/mysql-connector-j-9.6.0.jar" src/*.java

# Run the application
# Use -cp to include the compiled classes and the JAR
CMD ["java", "-cp", "src:src/mysql-connector-j-9.6.0.jar", "Main"]
