pipeline {
    agent any

    stages {
        stage('Pull') {
            steps {
                git branch: 'main', url: 'https://github.com/Sujal-thool/jenkinfile.git'
            }
        }
         stage("deploy") {
            steps {
                build 'script3'
            }
        }
      
    }
}