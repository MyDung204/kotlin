fun main(args: Array<String>) {
    var i = 100
    // kiểm tra số i > 0 và i < 10
    println(i>0 && i<10)
    // phép hoặc
    println(i>0 || i<10)
    // phép phủ định
    println(!(i>0 || i<10))
    println("--------")
    // sử dụng phương thức
    println((i>0).and(i<10))
    println((i>0).or(i<10))
    println(!(i>0).or(i<10))



}