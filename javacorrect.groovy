
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scmGit(branches: [[name: '*/main']], extensions: [], userRemoteConfigs: [[url: 'https://github.com/USERNAME/REPOSITORY.git']])
            }
        }

        stage('Compile')
        {
            steps{
                bat 'javac hello.java'
            }
        }

        stage('Run')
        {
            steps{
                bat 'java Hello'
            }
        }
    }
}
