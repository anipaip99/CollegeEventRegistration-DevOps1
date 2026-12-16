# College Event Registration — DevOps CI/CD Project
Beginner-friendly 20-mark project for Windows 11 using Java 21, Maven, Git/GitHub, Jenkins, Docker, Tomcat, and JUnit.

## Pipeline
GitHub → Jenkins checkout → Maven build and JUnit tests → Docker image → deploy Tomcat container → website at http://localhost:8080

The website is a demo registration form. It displays a success message but does not save registrations in a database.

## Requirements
JDK 21, Maven 3.9+, Git, Jenkins LTS, Docker Desktop running, GitHub repository.

## Build locally
In CMD, from this project folder:
`mvn clean package`
If Maven is not on PATH, use your installed full path, e.g.:
`C:\Maven\apache-maven-3.10.3\bin\mvn.cmd clean package`
Expected artifact: `target\ROOT.war`

## Run Docker manually
`docker build -t college-event:latest .`
`docker rm -f event-app`
`docker run -d --name event-app -p 8080:8080 college-event:latest`
Open http://localhost:8080. First `docker rm` may report no container exists; that's okay.

## Jenkins setup (Windows)
1. Use Jenkins at your configured local URL (often localhost:8081).
2. Keep Jenkins on a port other than 8080 because Docker app uses 8080.
3. Start Docker Desktop and verify `docker version` in the same Windows user session.
4. Create a Pipeline job → Pipeline script from SCM → Git → repository URL → branch `*/main` → script path `Jenkinsfile`.
5. Public repo needs no credentials. Private repo requires Jenkins Credentials; never paste a token in Jenkinsfile.
6. Click Build Now and inspect Console Output.
7. This Jenkinsfile uses Windows `bat` commands and avoids Jenkins `tools {}` names that commonly fail when not configured. Ensure Java and Maven are available in Jenkins PATH, or replace `mvn` in Jenkinsfile with your exact full `mvn.cmd` path.

## Troubleshooting
- Git not found: install Git, add `git.exe` to system PATH, restart Jenkins.
- Maven not found: add Maven `bin` to PATH and set `JAVA_HOME`; restart Jenkins, or use full path in Jenkinsfile.
- Jenkins cannot access Docker: start Docker Desktop; check `docker version` in the Jenkins account. A Windows service may have a different PATH/permissions than your CMD.
- Jenkins service environment differs: on a private demo PC, configure Jenkins service Log On to a suitable local account, then restart. Use Windows account password, not PIN. Avoid exposing Jenkins publicly.
- Git checkout fails: check repo URL, branch, and credentials if private.
- Port conflict: remove old container `docker rm -f event-app`, or map another host port such as `8082:8080`.

## Teacher explanation
Git tracks changes; GitHub hosts the repository; Jenkins automates pipeline stages; Maven builds and packages a WAR; JUnit tests validation logic; Docker packages the WAR and Tomcat; a container runs the image. CI means build/test changes; CD here means local automated deployment.
