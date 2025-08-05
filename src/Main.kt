//Homework practice
//1.Write a function isPositive(number: Int): Boolean that returns true if number is positive.
fun isPositive(number: Int): Boolean = if(number>0) true else false

//2.Convert into single expression function
fun isEven(n: Int): Boolean {
    return n % 2 == 0
}

fun isEvenConvert(n: Int): Boolean = n%2 == 0

//3.Write a generic function getFirstElement<T>(list: List<T>) : T?
fun <T> getFirstElement(list: List<T>) : T? = if(list.isNotEmpty()) list.first() else null

//5.Write a function repeatOperation(n : Int, block : () → Unit)
fun repeatOperation(n: Int, block: () -> Unit) {
    repeat(n) {
        block()
    }
}

//6.Create a lambda that returns a random string of given length
fun randomString(length:Int){
    repeat(length) {
        println(('a'..'z').random())
    }
}

//7.Implement fun <T> findDuplicates(list : List<T>) : List<T>
fun <T> findDuplicates(list : List<T>) : List<T> {
    val duplicateList = mutableListOf<T>()
    val duplicateElement = mutableListOf<T>()
    for(i in list){
        if (duplicateList.contains(i)){
            duplicateElement.add(i)
        }else{
            duplicateList.add(i)
        }
    }
    return duplicateElement
}

fun main(){
    val list = emptyList<Int>()
    println(isPositive(10))
    println(isEvenConvert(9))
    println(getFirstElement(list))

    //4.Use a lambda with filter to extract words longer than 4 letters
    val words = listOf("cat", "umbrella", "hat", "kangaroo")
    val longWords = words.filter { it.length > 4 }
    println(longWords) // Output: ["umbrella", "kangaroo"]

    repeatOperation(3) {
        println("Hello")
    }

    randomString(10)

    val originalList = listOf(1,2,3,3,1,4,2,1,3,3,1,4,5,3,6,6,7)
    println(findDuplicates(originalList))
}
