fun main(args: Array<String>) {
    var a: Int = 0
    print("Nhập số: ")
    var s: String? = readLine()
    if (s!=null)
    {
        a=s.toInt()
        if (a%2 ==0 )
            println("$a là số chẵn")
        else
            println("$a là số lẻ ")

    }
    println("Số bạn vừa nhập là: "+a::class.java.typeName)
}