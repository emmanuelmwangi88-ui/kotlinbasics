//arithmetic operators + - *,/,%
//operators are used to perform operations on variables and values
//+-addition
fun main() {
var x = 10
var y = 5
    //+-addition
    println("the sum of $x and $y is ${x+y}")
    //- minus
    println("The difference of $x and $y is ${x-y}")
    //*-multiplication
    println("The product of $x and $y is ${x*y}")
    //division-/
    println("The divison of $x and $y is ${x/y}")
    //modulus-%-the reminder of division
    println("The reminder of $x and $y is ${x%y}")
    //increment-adds 1 to variable
    ++x //x=x+1
    println("The new value of x is $x")
    //decrement-decreases the value by 1
    --y
    println("The new value of y is $y")
    //assignment operators-used to assign values to variables=
    var a=30
    println("a is $a")
    //additional assignment operator +=
    x+=5 //x=x+5
    println("a is $a")
    //logical operators and &&,or ||,not !
    //and && return true if both statements are true
    var b=5
    println(b>3 && b<10)
    println(b<3 || b>10)
    //not || -return the reverse
    println(!(b<3))
    //comparison operators >,>=,<=,==
    var c=30
    var d=50
    println("is $c greater than? $d ${c>d}")
    println("is less than $d ?${c<d}")
    println("is equal to $d ? ${c==d}")
    println("is greater than or equal to $d? ${c>=d}")
    println("is less than or equal to $d? ${c<=d}")
    println("is $c not equal to $d? ${c!=d}")
    //null safety operators
        // ?.-safety operators-checks for null before calling a function
    //?:elvis operator-provides a default value on the expression on the left is null
    //!! -not -null assertion-forces kotlin to treat something as non-null

}
