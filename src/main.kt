fun main(args: Array<String>) {
    var a = 8
    var b = 3
    // so sánh bằng
    println("So sánh bằng: "+ (a == b))
    // so sánh khác
    println("So sánh khác: "+ (a != b))
    // so sánh lớn hơn
    println("So sánh lớn hơn: "+ (a > b))
    // so sánh nhỏ hơn
    println("So sánh nhỏ hơn: "+ (a < b))
    // so sánh nhỏ hơn bằng
    println("So sánh nhỏ hơn bằng: "+ (a <= b))
    // so sánh lớn hơn bằng
    println("So sánh lớn hơn bằng: "+ (a >= b))

    // phương thức
    println("------------")
    println(a.equals(b))
    println(!a.equals(b))
    println(a.compareTo(b)) // a<b => compareto <0; a=b => =0; a>b => >0
    println(a.compareTo(b)>=0)
    println(a.compareTo(b)==0)
    println(a.compareTo(b)<=0)
}