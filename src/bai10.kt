fun main(args: Array<String>) {
    var tong: Float = 0f
    var hieu: Float = 0f
    var s: String?
    println("Mời nhập tổng hai số: ")
    s=readLine()
    if (s!=null)
    {
        tong=s.toFloat()
    }
    println("Mời nhập hiệu hai số: ")
    s=readLine()
    if (s!=null)
    {
        hieu=s.toFloat()
    }
    println("Tổng bạn vừa nhập là: "+tong)
    println("Hiệu bạn vừa nhập là: "+hieu)
    var x = (tong+hieu)/2
    var y = tong -x
    println("x= "+x)
    println("y= "+y)
}