/************* Jenkins Pipline Script to create for this Repo ************************/


pipeline {
    agent any

    tools {
        maven 'MAVEN'
        jdk 'JDK21'
    }

    stages {
        stage('Git Clone') {
            steps {
                git(
                    branch: 'main',
                    url: 'https://github.com/anshulnew19-java/sb-hellorest-dockerfile.git'
                )
            }
        }
        stage('Maven Build') {
            steps {
                sh 'mvn clean package'
            }
        }        
    }
}


/*******************************************************************************************************/
