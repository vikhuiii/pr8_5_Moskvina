fun main(){
val students=arrayOfNulls<Student>(3)
    for(i in 0..2){
        println("Выберите тип студента: ")
        println("1 - обычный")
        println("2 - спортсмен")
        println("3 - староста")
        var choice=readln().toInt()
        when(choice){
            1-> {
                val student=Student()
                println("Имя:")
                student.name=readln()
                println("Отчество:")
                student.otch=readln()
                println("Фамилия:")
                student.fam=readln()
                println("Пол:")
                student.gender=readln()
                println("Группа:")
                student.group=readln().toInt()
                println("Дата рождения:")
                student.date=readln()
                println("Рост:")
                student.rost=readln().toInt()
                println("Вес:")
                student.weight= readln().toInt()
                println("Вид спорта:")
                student.sport= readln()
                students[i]=student
            }
            2->{
                val sportsmen=Sports()
                println("Имя:")
                sportsmen.name=readln()
                println("Отчество:")
                sportsmen.otch=readln()
                println("Фамилия:")
                sportsmen.fam=readln()
                println("Пол:")
                sportsmen.gender=readln()
                println("Группа:")
                sportsmen.group=readln().toInt()
                println("Дата рождения:")
                sportsmen.date=readln()
                println("Рост:")
                sportsmen.rost=readln().toInt()
                println("Вес:")
                sportsmen.weight= readln().toInt()
                println("Вид спорта:")
                sportsmen.sport= readln()
                println("Ранг в спорте:")
                sportsmen.sportsRank=readln()
                students[i]=sportsmen
            }
            3->{
                val starosta=Starosta()

            }
        }




    }
}