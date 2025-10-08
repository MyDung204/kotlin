fun main() {
    // kiểm tra 2 số xem giá trị max = ?
    var a: Int = 15
    var b: Int = 16
    var max: Int
//    if (a>b)
//        max=a
//    else
//        max=b
//    println("Số lớn nhất là:"+max )
    // cách khác
    max = if (a>b) a else b
    println("Số lớn nhất là: "+ max)
}