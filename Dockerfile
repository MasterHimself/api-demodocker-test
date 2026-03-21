FROM debian:bullseye-slim

RUN apt-get update \
    && apt-get install -y --no-install-recommends openjdk-17-jdk maven \
    && rm -rf /var/lib/apt/lists/*

# Set environment variables jor Java and Maven
ENV JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
ENV MAVEN_HOME=/usr/share/maven
ENV PATH="${JAVA_HOME}/bin:${MAVEN_HOME}/bin:${PATH}"

# Set working directory
WORKDIR /app

# Declare the volume mount point inside the container
VOLUME ["/data"]

# Copy the project files into the container
COPY . .

# Run the TestNG suite through Surefire when the container starts.
CMD ["mvn", "clean", "test", "-Dsurefire.suiteXmlFiles=testng.xml"]
