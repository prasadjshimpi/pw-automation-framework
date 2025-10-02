FROM openjdk:11-jdk-slim

# Install Node.js for Playwright
RUN apt-get update && apt-get install -y \
    curl \
    gnupg \
    && curl -fsSL https://deb.nodesource.com/setup_18.x | bash - \
    && apt-get install -y nodejs \
    && rm -rf /var/lib/apt/lists/*

# Install Maven
RUN apt-get update && apt-get install -y maven && rm -rf /var/lib/apt/lists/*

# Set working directory
WORKDIR /app

# Copy project files
COPY . .

# Install Playwright browsers
RUN npx playwright install --with-deps

# Install Maven dependencies
RUN mvn clean install -DskipTests

# Create reports directory
RUN mkdir -p reports/allure-results

# Default command
CMD ["mvn", "test"]
