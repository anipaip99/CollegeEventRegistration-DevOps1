pipeline {
    agent any
    stages {
        stage('Checkout') { steps { checkout scm } }
        stage('Maven Build and JUnit Test') {
            steps {
                // Replace mvn with your actual full mvn.cmd path if Jenkins PATH does not include Maven.
                bat 'C:\\Maven\\apache-maven-3.10.3\\bin\\mvn.cmd clean package'
            }
        }
        stage('Docker Image Build') {
            steps { bat 'docker build -t college-event:latest .' }
        }
        stage('Deploy Container') {
            steps {
                bat 'docker rm -f event-app || exit /b 0'
                bat 'docker run -d --name event-app -p 8080:8080 college-event:latest'
            }
        }
        stage('Deployment Check') {
            steps { bat 'docker ps'; echo 'Open http://localhost:8080 to verify the site.' }
        }
    }
    post {
        success { echo 'Build, tests, image build and deployment stages completed.' }
        failure { echo 'Pipeline failed. Inspect Console Output and README troubleshooting.' }
    }
}
