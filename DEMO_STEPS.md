# Project Demonstration Checklist

1. Start Docker Desktop and Jenkins.
2. Open http://localhost:8080 and show the registration form.
3. Enter sample name/email and click Register.
4. Show the code files: index.html, pom.xml, Dockerfile, Jenkinsfile.
5. Run `mvn clean package` and show JUnit results in `target/surefire-reports`.
6. Push a small code change to GitHub or run Jenkins Build Now on the latest commit.
7. Show Jenkins Console Output and pipeline stages.
8. Run `docker images` and `docker ps` to show image and running container.
9. Explain the flow: GitHub → Jenkins → Maven/JUnit → Docker → Tomcat.
10. Mention honestly that this is a demo form without database persistence.
