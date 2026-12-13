pipeline{
    agent any 
    stages{
        stage('git checkout'){
            // total time allotted to this step is 5 minutes
            options{
                timeout(time:5, unit:'MINUTES')
            }
            steps{
                /*
                The block will retry 3 times
                let's say each retry takes 2 minutes, then while 3rd retry is in execution
                the alloted time for this step is over, so execution will be interrupted
                */
                retry(3) {
                    git branch: 'main',
                        url: 'https://github.com/vivekpoddar10/jenkins_tutorial.git'
                }
            }
            post{
                aborted{
                    echo 'Timeout interruption'
                }
                failure{
                    echo 'Unable to checkout the repo, tried 3 times!'
                }
                success{
                    echo 'Fetched the git repo'
                }
            }
        }
    }
}