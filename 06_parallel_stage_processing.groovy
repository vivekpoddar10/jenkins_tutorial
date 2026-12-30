pipeline{
    agent any
    stages{
        stage('Validation'){
            /*
            if any of the parallel task fails, the overall pipeline will fail
            but by default, jenkin will execute the other parallel tasks to complete
            if any of the task fails and we don't want the agent to process the rest of the task
            we need to use failfast true
            */
            // failfast true
            parallel{
                stage('First'){
                    steps{
                        echo 'First Parallel Task'
                    }
                }
                stage('Second'){
                    steps{
                        echo 'Second Parallel Task'
                        error('Manually failing the stage')
                    }
                    post{
                        failure {
                            echo "stage failed: ${env.STAGE_NAME}"
                        }
                    }
                }
                stage('Third'){
                    steps{
                        echo 'Third Parallel Task'
                    }
                }
            }
        }
        stage('Final result'){
            when{
                expression{
                    currentBuild.currentResult == 'SUCCESS'
                }
            }
            steps{
                echo 'All pipeline succeed'
            }
        }
    }
}