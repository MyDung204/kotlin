fun main(args: Array<String>) {
    var dtn: Float = 0.0f
    println("Mời nhập điểm tốt nghiệp: ")
    var s: String? = readLine()
    // kiểm tra s khác null
    if (s!=null)
    {
        dtn= s.toFloat()
        if (dtn>=7.0)
            println("Bạn đã đỗ")
        else
            println("Bạn đã trượt")
    }

}