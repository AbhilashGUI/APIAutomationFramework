
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out API Automation Framework'
            }
        }

        stage('Environment Setup') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Execute API Tests') {
            steps {
                echo 'Executing RestAssured API tests'
            }
        }

        stage('Publish Reports') {
            steps {
                echo 'Publishing Allure and TestNG reports'
            }
        }
    }
}
