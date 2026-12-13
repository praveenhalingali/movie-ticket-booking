
pipeline {
    agent any

    tools {
        jdk 'JDK-21'
        maven 'Maven-3.9.9'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/praveenhalingali/movie-ticket-booking.git'
            }
        }

        stage('Build') {
            steps {
                dir('movie-ticket-booking') {
                    bat 'mvn clean package -DskipTests'
                }
            }
        }

        stage('Test') {
            steps {
                dir('movie-ticket-booking') {
                    bat 'mvn test'
                }
            }
        }

        stage('Docker Build') {
            steps {
                dir('movie-ticket-booking') {
                    bat 'docker build -t praveen4040/movie-ticket-booking:latest .'
                }
            }
        }

        stage('Docker Hub Login and Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-final',
                    usernameVariable: 'DOCKERHUB_USERNAME',
                    passwordVariable: 'DOCKERHUB_PASSWORD'
                )]) {
                    powershell '''
                        $tempFile = Join-Path $env:TEMP ("docker-password-" + [guid]::NewGuid().ToString("N") + ".txt")

                        try {
                            $encoding = New-Object System.Text.UTF8Encoding($false)

                            [System.IO.File]::WriteAllText(
                                $tempFile,
                                $env:DOCKERHUB_PASSWORD,
                                $encoding
                            )

                            $command = "docker login --username $env:DOCKERHUB_USERNAME --password-stdin < `"$tempFile`""
                            & cmd.exe /c $command

                            if ($LASTEXITCODE -ne 0) {
                                throw "Docker Hub login failed"
                            }

                            Write-Host "Docker Hub login successful!"
                        }
                        finally {
                            if (Test-Path $tempFile) {
                                Remove-Item $tempFile -Force
                            }
                        }
                    '''

                    bat 'docker push praveen4040/movie-ticket-booking:latest'
                }
            }
        }
    }
}
