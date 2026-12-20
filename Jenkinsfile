pipeline {
    agent any

    options {
        timestamps()
        timeout(time: 30, unit: 'MINUTES')
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '20', artifactNumToKeepStr: '5'))
    }

    parameters {
        choice(name: 'BUILD_TYPE', choices: ['debug', 'release'], description: 'Build variant (manual builds only)')
        booleanParam(name: 'DISTRIBUTE', defaultValue: true, description: 'Upload APK to Firebase App Distribution (manual builds only)')
        string(name: 'TESTER_GROUPS', defaultValue: 'tester', description: 'Firebase tester group aliases, comma separated')
    }

    triggers {
        pollSCM('H/2 * * * *')
    }

    environment {
        GRADLE_OPTS = '-Dorg.gradle.daemon=false'
        GRADLE_ARGS = '--stacktrace --console=plain'
    }

    stages {
        stage('Resolve config') {
            steps {
                script {
                    def manual = !currentBuild.getBuildCauses('hudson.model.Cause$UserIdCause').isEmpty()
                    def isMain = env.BRANCH_NAME == 'main'

                    // Push builds: main -> release + Firebase, other branches -> debug only
                    env.APP_BUILD_TYPE = manual ? (params.BUILD_TYPE ?: 'debug') : (isMain ? 'release' : 'debug')
                    env.DISTRIBUTE = (manual ? params.DISTRIBUTE : isMain).toString()
                    env.FIREBASE_GROUPS = params.TESTER_GROUPS ?: 'tester'
                    env.GRADLE_VARIANT = env.APP_BUILD_TYPE == 'release' ? 'Release' : 'Debug'

                    currentBuild.description = env.APP_BUILD_TYPE + (env.DISTRIBUTE == 'true' ? ' -> Firebase' : '')
                    echo "Trigger: ${manual ? 'manual' : 'automatic'}, build type: ${env.APP_BUILD_TYPE}, distribute: ${env.DISTRIBUTE}"
                }
            }
        }

        stage('Verify environment') {
            steps {
                sh '''
                    test -n "$ANDROID_HOME" || { echo "ANDROID_HOME is not set on this agent"; exit 1; }
                    java -version
                    chmod +x gradlew
                    ./gradlew --version
                    if [ "$DISTRIBUTE" = "true" ]; then firebase --version; fi
                '''
            }
        }

        stage('Lint') {
            steps {
                // Lint findings mark the build UNSTABLE instead of failing it
                catchError(buildResult: 'UNSTABLE', stageResult: 'UNSTABLE') {
                    sh './gradlew lintDebug $GRADLE_ARGS'
                }
            }
            post {
                always {
                    archiveArtifacts artifacts: 'app/build/reports/lint-results-*.html', allowEmptyArchive: true
                }
            }
        }

        stage('Unit tests') {
            steps {
                sh './gradlew testDebugUnitTest $GRADLE_ARGS'
            }
            post {
                always {
                    junit testResults: 'app/build/test-results/**/*.xml', allowEmptyResults: true
                }
            }
        }

        stage('Build') {
            steps {
                script {
                    if (env.APP_BUILD_TYPE == 'release') {
                        withCredentials([
                            file(credentialsId: 'clock-keystore', variable: 'KEYSTORE_FILE'),
                            string(credentialsId: 'clock-keystore-password', variable: 'KEYSTORE_PASSWORD'),
                            string(credentialsId: 'clock-key-alias', variable: 'KEY_ALIAS'),
                            string(credentialsId: 'clock-key-password', variable: 'KEY_PASSWORD')
                        ]) {
                            // Single quotes: secrets are expanded by the shell, never by Groovy
                            sh '''
                                cp "$KEYSTORE_FILE" clock_keystore
                                ./gradlew assembleRelease bundleRelease $GRADLE_ARGS
                            '''
                        }
                    } else {
                        sh './gradlew assembleDebug $GRADLE_ARGS'
                    }
                }
            }
            post {
                success {
                    archiveArtifacts artifacts: "app/build/outputs/apk/${env.APP_BUILD_TYPE}/*.apk", fingerprint: true
                    archiveArtifacts artifacts: 'app/build/outputs/bundle/release/*.aab', fingerprint: true, allowEmptyArchive: true
                }
            }
        }

        stage('Firebase App Distribution') {
            when {
                environment name: 'DISTRIBUTE', value: 'true'
            }
            steps {
                withCredentials([
                    file(credentialsId: 'firebase-service-account', variable: 'GOOGLE_APPLICATION_CREDENTIALS'),
                    string(credentialsId: 'firebase-app-id', variable: 'FIREBASE_APP_ID')
                ]) {
                    sh '''
                        APK=$(ls app/build/outputs/apk/"$APP_BUILD_TYPE"/*.apk | head -n 1)
                        printf "%s #%s (%s)\\n\\n%s\\n" "$BRANCH_NAME" "$BUILD_NUMBER" "$APP_BUILD_TYPE" "$(git log -1 --pretty=%B)" > release-notes.txt

                        firebase appdistribution:distribute "$APK" \
                            --app "$FIREBASE_APP_ID" \
                            --groups "$FIREBASE_GROUPS" \
                            --release-notes-file release-notes.txt
                    '''
                }
            }
        }
    }

    post {
        always {
            sh 'rm -f clock_keystore release-notes.txt'
        }
        success {
            echo "Build #${env.BUILD_NUMBER} (${env.APP_BUILD_TYPE}) succeeded on ${env.BRANCH_NAME ?: 'unknown branch'}"
        }
        failure {
            echo 'Build failed - open Console Output and search for "What went wrong" or "Error:"'
        }
    }
}
