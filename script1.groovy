pipeline {
    agent any

    stages {
        stage('Pull') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Sujal-thool/jenkinfile.git'
            }
        }

        stage('Deploy index.html') {
            steps {
                sh 'sudo cp index.html /usr/share/nginx/html/'
            }
        }
    }
}