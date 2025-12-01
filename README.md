# Maven Web Application Guide

## Overview

This project continues our previous journey from [Java_dev_understanding](https://github.com/bhaveshtaparia/Java_dev_understanding), where we created applications using Servlet + JSP + manual jar importing and WAR structure creation.

Now we are replacing the manual jar importing and WAR structure creation with Maven.

## How Maven Helps

Maven helps to:
- Automate the build process
- Manage dependencies
- Manage resources

## How Maven Automates the Process

### Question: How does Maven automate what we did manually?

In previous development, we created JAR files manually and put them into the WAR structure.

### Answer: Maven automates through two key mechanisms

#### 1. **Fixed Project Structure**

Maven enforces a standard directory structure:

- **`src/main/java`** - Our Java files come here
- **`src/main/webapp`** - JSP + web.xml come here
- **`src/test`** - Test cases come here

#### 2. **Dependency Management via pom.xml**

The **`pom.xml`** file:
- Manages dependencies
- Pulls the JARs into our local repository
- These JARs later help to compile our Java code

### Final Step: Build Automation

Now Maven has everything needed to create a JAR/WAR file, so it creates them with the help of **plugins**.

#### Building the WAR file

**Option 1: Command Line**
```bash
mvn clean package
```

**Option 2: IntelliJ IDEA**
- Click on Maven icon on the right side
- Navigate to Lifecycle
- Double click on `package`


(war Generated in target folder.)

#### Deployment

Now put the WAR file in `tomcat/webapps/` to deploy the application.