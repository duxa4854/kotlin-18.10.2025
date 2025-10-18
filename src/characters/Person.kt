package characters

import world.Quest

fun main() {
    val naruto = Hero("Наруто", "мужской", "Шиной", 5, "Ветер", 150, 200)
    naruto.showStats()
    val kakashi = Hero( "Какаши", "мужской", "Шиной",  15, "Иолиня", 250, 300)
    kakashi.showStats()
    val orochimaru = Enemy( "Орочинару",  350,  "Ветер"); naruto.castSpellOn( orochimaru,  "Расенган",  30)
    naruto.duel( kakashi)

    val hero1 = Hero( "Артур",  "мужской",  "Воин",  1,  "Огонь",  100,  50)
    println("Герой жив? ${hero1.isAlive()}")
    val hero2 = Hero( "Артур",  "мужской",  "Воин",  1,  "Огонь",  0,  50)
    println("Герой жив? ${hero2.isAlive()}")

    val hero = Hero( "Артур",  "мужской",  "Воин",  4,  "Огонь",  100,  50)
    val easyQuest = Quest("Сбор траф",2,100,"Лёгкий")
    val hardQuest = Quest("Охота на дракона",10,1000,"Сложный")
    hero.canAcceptQuest(easyQuest)
    hero.canAcceptQuest(hardQuest)

    val enemy1 = Enemy("Гоблин", 30, "Земля")
    println(enemy1.getThreatLevel())
    val enemy2 = Enemy( "Орк", 100, "Огонь")
    println(enemy2.getThreatLevel())
    val enemy3 = Enemy("Дракон", 200, "Огонь")
    println(enemy3.getThreatLevel())
    val zombie = Enemy("Зомби", -100, "Тьма")
    println(zombie.getThreatLevel())
}