fun main(){
    /*
    while-executes a block of code as long as condition is true
    while(condition){
        block of code to be executed if condition is true
    }
     */
    var x=1
    while(x<=5){
        println(x)
        x++
    }
    //use whole loop to print 3..9
        /*
        do{
        block of code to be executed if condition is true
        }while (condition)
         */
    //print 3..9
    var y=3
    do {
        println("The number is ${y}")
        y++
    }while (y<=9)
}