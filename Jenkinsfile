pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    environment {
        IMAGE = "rashmitha1812/ecommerce-demo:latest"
        DOCKER_HUB_CREDENTIALS = credentials('dockerhub')
        SONARQUBE = 'sonarqube'
    }

    stages {
        stage('Checkout') {
            steps {
                git 'https://github.com/yourusername/devops-demo.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn -f app/pom.xml clean package -DskipTests'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('sonarqube') {
                    sh 'mvn sonar:sonar'
                }
            }
        }

        stage('Docker Build & Push') {
            steps {
                script {
                    sh "docker build -t $IMAGE ."
                    sh "echo $DOCKER_HUB_CREDENTIALS_PSW | docker login -u $DOCKER_HUB_CREDENTIALS_USR --password-stdin"
                    sh "docker push $IMAGE"
                }
            }
        }

        stage('Deploy to Kubernetes') {
            steps {
                sh 'kubectl apply -f k8s/'
            }
        }
    }

    post {
        success {
            mail to: 'team@example.com',
                subject: "✅ Build Success - ${env.JOB_NAME}",
                body: "Build ${env.BUILD_NUMBER} completed successfully."
        }
        failure {
            mail to: 'team@example.com',
                subject: "❌ Build Failed - ${env.JOB_NAME}",
                body: "Build ${env.BUILD_NUMBER} failed. Check Jenkins logs."
        }
    }
}

