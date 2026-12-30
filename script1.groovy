pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
    }

    stages {
        stage('Pull Code') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Sujal-thool/jenkinfile.git'
            }
        }

        stage('Validate') {
            steps {
                sh 'test -s index.html'
            }
        }

        stage('Deploy') {
            steps {
                sh 'sudo cp index.html /var/www/html/index.html'
            }
        }

        stage('Test Deployment') {
            steps {
                sh 'curl -f http://localhost'
            }
        }
    }

    post {
        success {
            echo 'Deployment successful!'
        }

        failure {
            echo 'Deployment failed!'
        }
    }
}