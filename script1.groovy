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
    

        stage('Deploy') {
            steps {
                sh 'sudo cp index.html /var/www/html/index.html'
            }
        }
 
    }
   
}