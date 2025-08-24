class BankAccount {
    private var balance: Double = 0.0   // balance is private

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited: $amount, New Balance: $balance")
        } else {
            println("Deposit amount must be positive")
        }
    }

    fun withdraw(amount: Double) {
        if (amount > 0 && amount <= balance) {
            balance -= amount
            println("Withdrew: $amount, New Balance: $balance")
        } else {
            println("Withdrawal failed: Insufficient funds or invalid amount")
        }
    }

    fun getBalance(): Double {
        return balance
    }
}

fun main() {
    val account = BankAccount()

    account.deposit(100.0)
    account.withdraw(40.0)
    account.withdraw(100.0)  // should fail
    println("Final Balance: ${account.getBalance()}")
}
