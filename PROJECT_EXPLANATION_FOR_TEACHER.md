# Simple Explanation for Teacher

Our project is a small College Event Registration webpage with an automated DevOps pipeline. The student enters a name and email and sees a success message. It is a demo and does not store records in a database.

- **DevOps:** combines development and operations to build, test, release software efficiently.
- **Git:** tracks code changes.
- **GitHub:** hosts the Git repository online.
- **Maven:** compiles Java, runs tests, and packages the web app into a WAR.
- **JUnit:** runs automated checks on validation logic.
- **Jenkins:** runs pipeline stages automatically.
- **Docker:** packages Tomcat and our WAR into an image.
- **Image:** packaged template. **Container:** running instance of an image.
- **CI:** automatically integrates/builds/tests code changes.
- **CD:** deploys a successful build. Here it deploys locally to Docker/Tomcat.

Flow: GitHub → Jenkins checkout → Maven build/test → Docker image → container deployment → localhost:8080.

Limitations: no database, user login, or permanent registration storage; deployment is local, not cloud-hosted.

Future work: database, admin dashboard, authentication, HTTPS, cloud deployment, and notifications.
