class MolProd {
    var name:String=""
    var weight:Double=0.0
    var fat: Double=0.0
    var fab: String=""
    var price:Double=0.0

    constructor(){}
    fun print(){
        println("Название: $name")
        println("Вес: $weight")
        println("Жирность: $fat")
        println("Производитель: $fab")
        println("Цена: $price")
    }
    fun priceZaKg():Double{
        return(price/weight)*1000
    }
    fun Zhir():Boolean{
        return fat<1.0
    }
}