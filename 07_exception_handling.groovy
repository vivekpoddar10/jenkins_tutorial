/*
TODO: Throwing error explicitly:
* exit(1)
* error()
* throw ''

TODO: Handling error
* try catch finally
* catchError

*/


def validateSalary(a,b){
    return a/b
}
pipeline{
    agent any 
    stages{
        stage('Exception Handling'){
            steps{
                script{
                    try{
                        def ans = validateSalary(10,0)
                        echo "result is ${ans}"
                    }
                    catch(Exception e){
                        echo "Exception: ${e.message}"
                        throw e 
                        // error('Invalid division')
                    }
                    finally{
                        echo "stage ends"
                    }
                }
            }
        }
        stage('returnStatus'){
            steps{
                script{
                    /*
                    if any sh command return non zero code, then jenkins treat it as a failure and fails the pipeline
                    but, even if sh returns non zero and we want to process the next step then we need to add returnStatus attribute to true
                    if we want to store the output of sh, then returnStdout: true can be used
                    */
                    def status = sh(
                        script: 'python3 --version'
                        returnStatus: true
                    )
                    if (status != 0) {
                        error("${env.STAGE_NAME} failed due with exit code: ${status}")
                    } else{
                        echo("${env.STAGE_NAME} completed")
                    }
                }
            }
        }
        stage('catch error'){
            steps{
                /*
                suppose running abc.py returns an exit code 1
                so the stage will be treated as failure and overall stage will be treated as Unstable as we have defined it in its configuration
                next stage will execute, even though this stage has failed because this stage error has been handled by catchError
                if any error occurred outside this catchError, then the overall build will be affected
                */
                catchError(buildResult: 'Unstable', stageResult: 'Failure'){
                    sh 'python3 abc.py'
                }
            }
        }
        stage('error outside catchError'){
            steps{
                /*
                even though the error thrown by python script is handled by catchError, and overall result is success as per config
                but we are manually throwing an error outside the catchError block
                so overall build will be treated as failure and next step will not run
                */
                catchError(buildResult: 'SUCCESS', stageResult: 'Failure'){
                    sh 'python3 abc.py'
                }
                error('Throwing an error')
            }
        }
    }
}