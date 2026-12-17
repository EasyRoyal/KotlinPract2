package ru.mirea.belenkov.module2

fun main() {
    check(WaterState().addGlass().waterCount == 350)
    check(WaterState().addGlass().addGlass().waterCount == 600)
    check(WaterState(1499, 3).finishDay() == WaterState(0, 0))
    check(WaterState(1500, 1).finishDay() == WaterState(0, 2))
    check(WaterState(1750, 2).finishDay() == WaterState(0, 3))
    var water = WaterState().finishDay()
    repeat(2) { day ->
        repeat(6) { water = water.addGlass() }
        check(water.waterCount == 1500)
        water = water.finishDay()
        check(water.consecutiveDays == day + 1 && water.waterCount == 0)
    }
    repeat(5) { water = water.addGlass() }
    check(water.finishDay() == WaterState(0, 0))
    println("OK: water addition, reset, exact goal, above goal, consecutive days")

    var cart = Cart.initial()
    check(cart.total == 306 && !cart.freeDelivery)
    cart = cart.add(94).add(99).add(1)
    check(cart.total == 500 && !cart.freeDelivery)
    cart = cart.add(1)
    check(cart.total == 501 && cart.freeDelivery)
    check(cart.total == 501) // повторное вычисление не изменяет сумму
    val previousId = cart.products.last().id
    cart = cart.removeLast()
    check(cart.total == 500 && !cart.freeDelivery)
    cart = cart.add(25)
    check(cart.products.last().id > previousId)
    while (cart.products.isNotEmpty()) cart = cart.removeLast()
    check(cart.total == 0 && cart.removeLast() == cart)
    println("OK: cart total, strict threshold, repeat calculation, deletion, empty cart")
}
