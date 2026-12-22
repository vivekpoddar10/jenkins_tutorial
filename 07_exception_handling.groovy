def validateSalary(a,b){
    return a/b
}
pipeline{
    agent any 
    stages{
        stage('Error Testing'){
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
    }
}