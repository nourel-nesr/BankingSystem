# JKNM Banking System

A Java Object-Oriented Programming project (`com.mycompany.bankingsystem`) for **JKNM Bank**, built with Maven and Apache NetBeans 32. It includes both a console menu (`BankingSystem`) and a Swing desktop interface (`BankGUI`).

## Architecture & Three-Layer Design
- **Model (Data & Rules):** `Transaction`, `Customer`, `Account` (abstract), `SavingsAccount`, `CurrentAccount`, `FixedDepositAccount`, `Loan`, and `Transfer`.
- **Service (Registry & Coordination):** `Bank` acts as the single source of truth for customers and loans, aggregates accounts on demand via `getAllAccounts()`, enforces uniqueness/registration checks, and runs `runMonthEnd()`.
- **User Interfaces:** `BankingSystem` (text-based menu loop) and `BankGUI` (Swing UI with the JKNM Bank logo and action cards; pre-seeded with `Ali` (`C1`), `Mona` (`C2`), and accounts `A1`, `A2`, `A3`).

## OOP Pillars & Design Decisions
- **Abstraction:** `Statementable` interface (`getStatement()`, `printStatement()`) shared by `Account` and `Loan`; `Account` abstract class with hook methods (`getType()`, `getMinimumBalance()`, `calculateInterest()`, `calculateMonthlyFee()`, and default `calculateWithdrawalFee()`).
- **Inheritance:** `SavingsAccount`, `CurrentAccount`, and `FixedDepositAccount` extend `Account`; `FixedDepositAccount.applyMonthEnd()` extends the parent logic via `super.applyMonthEnd()` before incrementing `monthsPassed`.
- **Polymorphism:** `Account` references hold concrete account subclasses; `withdraw()`, `close()`, `applyMonthEnd()`, and `Bank.getStatementItems()` dispatch to each object's own implementation at runtime.
- **Encapsulation:** Private fields, no `setBalance()`, `Collections.unmodifiableList(...)` read-only views, and `Account.money(amount)` centralized validation (returns `-1` sentinel for `<= 0`).
- **Overloading & Overriding:** Overloaded constructors and `deposit()`/`withdraw()` variants alongside `@Override` implementations for account hooks, `Statementable` methods, and `toString()`.
- **Result Reporting:** Boolean return values paired with `lastMessage` instead of exceptions for normal refusals.

## Account Types at a Glance
| Type | Minimum Balance | Monthly Interest | Monthly Fee | Withdrawal / Close Fee |
| :--- | :---: | :--- | :--- | :--- |
| **Savings** | 500 | `balance * annualRate / 12` (default 12%) | None | Flat 5 |
| **Current** | 100 | None | 20 if balance < 5000 | None (inherited 0) |
| **Fixed-Deposit** | 1000 | `balance * 0.18 / 12` while `monthsPassed < termMonths` (default 12) | None | 2% of amount while term active |

## Project Structure
```text
BankingSystem/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    └── main/
        └── java/
            └── com/
                └── mycompany/
                    └── bankingsystem/
                        ├── Account.java
                        ├── Bank.java
                        ├── BankGUI.java
                        ├── BankingSystem.java
                        ├── CurrentAccount.java
                        ├── Customer.java
                        ├── FixedDepositAccount.java
                        ├── Loan.java
                        ├── SavingsAccount.java
                        ├── Statementable.java
                        ├── Transaction.java
                        └── Transfer.java