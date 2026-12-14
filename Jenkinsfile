
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Recuperation du projet...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compilation du projet...'
                bat 'mvn clean compile'
            }
        }

        stage('Tests JUnit') {
            steps {
                echo 'Execution des tests...'
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }

        success {
            echo 'Tous les tests sont termines avec succes !'
        }

        failure {
            echo 'Une erreur est survenue pendant le Pipeline.'
        }
    }
}
