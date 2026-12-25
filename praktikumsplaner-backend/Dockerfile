# For documentation see https://jboss-container-images.github.io/openjdk/
FROM registry.access.redhat.com/ubi9/openjdk-21-runtime:1.24-17@sha256:b93ab85bbb317a3de389884ab84066b888a3fd9e447a24480281668704fdf21b

# Copy runnable jar to deployments
COPY target/*.jar /deployments/application.jar