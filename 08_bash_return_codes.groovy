/*
TODO: What is a shell?
* A shell is a program that accepts commands and executes them through the operating system.

TODO: Return Codes
* Bash returns 0 as exit code for successful completion of the code
* any non zero return is treated as failure

TODO: Input, Output, and Error
* Process streams
    * stdin — Standard Input (0) - Data entering the process
        * Example: keyboard input or redirected file input.

    * stdout — Standard Output (1) - Normal output from the process
        * Example: Python print("ETL completed").

    * stderr — Standard Error (2) - Error messages from the process
        * Example: Python exception traceback.

TODO: Shell redirection
? Redirect output to a file
    python3 employee_etl.py > output.txt      
? Redirect error to a file
    python3 employee_etl.py 2> output.txt
? Redirect output and error to same file
    python3 employee_etl.py > output.txt 2>&1
? Display output and save it to a file
    python3 employee_etl.py 2>&1 | tee output.txt
    * | tee displays the output
    * 2>&1 store the error to same file where output 1 is written
? echo $?
    $? stores the return code of last executed bash command
    example
        sh 'python3 employee_etl.py' -- returns 1
        echo 'Hi'
        echo '$?'
    Here $? will store 0, as the latest return code before $? is 0

TODO: Shell Operator
* -eq : equal to
* -ne : not equal
* -gt : greater than
* -lt : less than
* -ge : greater or equal
* -le : less or equal to
*/