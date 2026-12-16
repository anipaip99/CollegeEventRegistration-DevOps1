
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Code downloaded from GitHub'
            }
        }

        stage('Maven Build and Test') {
            steps {
                bat '"C:\\Maven\\apache-maven-3.10.3\\bin\\mvn.cmd" clean package'
            }
        }

        stage('Docker Image Build') {
            steps {
                bat '"C:\\Users\\Anirudh\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" build -t college-event:latest .'
            }
        }

        stage('Deploy Container') {
            steps {
                bat '''
                "C:\\Users\\Anirudh\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" inspect event-app >NUL 2>&1
                if not errorlevel 1 (
                    "C:\\Users\\Anirudh\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" rm -f event-app
                )
                "C:\\Users\\Anirudh\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" run -d --name event-app -p 8080:8080 college-event:latest
                '''
            }
        }

        stage('Deployment Check') {
            steps {
                bat '"C:\\Users\\Anirudh\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" ps'
            }
        }
    }
}
