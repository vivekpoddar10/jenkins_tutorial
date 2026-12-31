/*
----------------------------------------------------------------------------------------------------------------------
* Jenkins Controller - Responsible for scheduling, orchestration, monitoring and managing jobs
* Jenkins Agent - Responsible for executing the actual build task, such as shell command, python script and tests
* Executors - Execution slot available at each agent i.e how many builds a single agent can run parallel at same time
----------------------------------------------------------------------------------------------------------------------

----------------------------------------------------------------------------------------------------------------------
? what do we mean by agent any
----------------------------------------------------------------------------------------------------------------------
* agent any means controller can assign the task to any available agent at that time
* we can use label to specify the particular agent we want to run our code
* eg. agent {label 'linux'} - controller will only assign task to linux agent
*     agent {label 'linux && python'} - controller will assign task to the agent which have both linux and python label

----------------------------------------------------------------------------------------------------------------------
? stage level agent
----------------------------------------------------------------------------------------------------------------------
* we can define agents at each stage level as well
pipeline{
    agent any
    stages{
        ? git checkout stage has its own agent, and it will override the global pipeline agent
        stage('git checkout'){
            agent {label 'python'}
            steps{
                git branch: 'main',
                    url: 'https://github.com/vivekpoddar10/'
            }
        }
        ? Build stage don't have any specified agent, so it will use the agent defined at pipeline level
        stage('Build'){
            steps{
                echo 'Building application'
            }
        }
    }
}
* if each stage has its own agent requirement, then we can use agent none, so we don't block any global executor whole time
* then each stage requests its own agent and they use different execution environment
* If each stage has its own agent, then those agent doesn't share the same workspace 
* and anything which agent A has already done will not be accessible to another agent

----------------------------------------------------------------------------------------------------------------------
? Transferring data b/w two stages with separate agents: stash and unstash
----------------------------------------------------------------------------------------------------------------------
* stash - save selected workspace file temporarily
* unstash - retrieve those files in another stage or agent

pipeline{
    agent none
    stages{
        stage('Python Tests'){
            agent {label 'python'}
            steps{
                sh 'python3 -m pytest -V'
                stash{
                    name: 'source-code',
                    includes: "**"
                }
            }
        }
        stage{
            agent{label 'docker'}
            steps{
                unstash 'source-code'
                sh 'docker build -t employee_etl .'
            }
        }
    }
}
*/
