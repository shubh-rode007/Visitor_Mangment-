# Environment setup

Create a `.env` file in the project root (same folder as `pom.xml`). The app loads it automatically at startup.

Example `.env` content (Gmail SMTP):

SPRING_DATA_MONGODB_URI=mongodb://localhost:27017/visitor-management
SPRING_MAIL_HOST=smtp.gmail.com
SPRING_MAIL_PORT=587
SPRING_MAIL_USERNAME=your@gmail.com
# Use a Gmail App Password (16 characters)
SPRING_MAIL_PASSWORD=your-app-password
SPRING_MAIL_PROPERTIES_MAIL_SMTP_AUTH=true
SPRING_MAIL_PROPERTIES_MAIL_SMTP_STARTTLS_ENABLE=true

Run:

On PowerShell:

mvn spring-boot:run


