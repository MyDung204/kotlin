fun main(args: Array<String>) {
    var dtb: Float =0.0f
    println("Nhập điểm trung bình: ")
    var s: String? = readLine()
    if (s!=null)
    {
        dtb=s.toFloat()
        if (dtb>=8 && dtb<=10)
            println("Xếp loại giỏi")
        else if (dtb <8 && dtb >=6.5)
            println("Xếp loại khá")
        else if (dtb >=5 && dtb <6.5)
            println("Xếp loại trung bình")
        else if (dtb <5 && dtb >=0)
            println("Xếp loại yếu")
        else
            println("Bạn nhập điểm sai")

    }
    println("Điểm trung bình bạn vừa nhập là: "+dtb)
}