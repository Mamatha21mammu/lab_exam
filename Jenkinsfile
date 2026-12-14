
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java application'
                bat 'javac App.java Apptest.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing tests'
                bat 'java -cp . Apptest'
            }
        }

        stage('Run Application') {
            steps {
                echo 'Running Java application'
                bat 'java -cp . App'
            }
        }
    }

    post {
        success {
            echo 'successfully'
        }
        failure {
            echo 'failed'
        }
    }
}
