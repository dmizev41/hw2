package ru.netology

const val MASTERCARD_LIMIT = 75_000
const val DAILY_LIMIT = 150_000
const val MONTHLY_LIMIT = 600_000
const val MIN_VISA_COMMISSION = 35

fun main() {
    val cardType = "VISA"
    val transferAmount = 150_000

    val message = transferCalculation(cardType, transferAmount = transferAmount)
    println(message)
}

fun transferCalculation(cardType: String = "MIR",
                        previousTransfer: Int = 0,
                        transferAmount: Int): String{
    val totalAmount = previousTransfer + transferAmount
    if (transferAmount > DAILY_LIMIT) {
        return "Вы не можете сделать перевод превышающий суточный лимит: $transferAmount"
    } else if (totalAmount > MONTHLY_LIMIT) {
        return "Вы не можете сделать перевод превышающий месячный лимит: $totalAmount"
    }

    return when(cardType) {
        "MIR" -> "Перевод денежных средств на сумму $transferAmount осуществлён"
        "MASTERCARD" -> mastercardPay(transferAmount)
        "VISA" -> visaPay(transferAmount)
        else -> "Указанная платежная система не найдена"
    }
}

// За переводы с карты Visa комиссия составит 0,75%, минимальная сумма комиссии 35 руб.
fun visaPay(transferAmount: Int): String {
    val percentCommission = 0.75
    val commission = (transferAmount * percentCommission / 100).toInt()
    val resultSum = if (commission < MIN_VISA_COMMISSION) {
        transferAmount + MIN_VISA_COMMISSION
    } else {
        transferAmount + commission
    }
    return "Перевод денежных средств на сумму $resultSum осуществлён"
}

fun mastercardPay(transferAmount: Int): String {
    val commission = 0.6
    val resultSum = if (transferAmount > MASTERCARD_LIMIT) {
        val sum = transferAmount - MASTERCARD_LIMIT
        transferAmount + (sum * commission / 100).toInt() + 20
    } else {
        transferAmount
    }
    return "Перевод денежных средств на сумму $resultSum осуществлён"
}
