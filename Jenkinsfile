
pipeline {
    agent any

    environment {
        JAVA_HOME = 'C:/Program Files/Java/jdk-21'
        MAVEN_HOME = 'C:/Users/Abhilash Sharma/Maven/apache-maven-3.10.3'

        PATH = "C:/Program Files/Java/jdk-21/bin;C:/Users/Abhilash Sharma/Maven/apache-maven-3.10.3/bin;${env.PATH}"
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out API Automation Framework'
            }
        }

        stage('Environment Setup') {
            steps {
                bat 'echo Checking Java version'
                bat 'java -version'

                bat 'echo Checking Maven version'
                bat 'mvn -version'
            }
        }

stage('Build') {
    steps {
        bat 'mvn clean compile'
    }
}
        stage('Execute API Tests') {
            steps {
                bat '''
                            if exist allure-results rmdir /s /q allure-results
                            mvn test -Dsurefire.suiteXmlFiles=testng.xml
                        '''
            }
        }

        stage('Publish Reports') {
            steps {
               testNG reportFilenamePattern: '**/target/surefire-reports/testng-results.xml'

               allure commandline: 'ALLURE_HOME',
                              includeProperties: false,
                              jdk: '',
                              resultPolicy: 'LEAVE_AS_IS',
                              results: [[path: 'allure-results']]
            }
        }
    }
}

 post {
        success {
            echo 'Pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Please check the console output.'
        }

        always {
            echo 'Pipeline execution has finished.'
        }
    }
}  // End of pipeline