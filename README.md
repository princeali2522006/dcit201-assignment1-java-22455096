# DCIT 201 Assignment 1 – Java

**Student Name:** Ahmed Sabit Ali
**Student ID:** 22455096
**Course:** DCIT 201 – Programming I
**Academic Year:** 2026/2027

**GitHub Repository:** https://github.com/princeali2522006/dcit201-assignment1-java-22455096

## Project Description

This project contains four Java programming exercises demonstrating the four major principles of Object-Oriented Programming (OOP):

1. Encapsulation – Mobile Money Wallet
2. Inheritance – Transport Fare System
3. Polymorphism – Employee Payroll System
4. Abstraction – Notification System

Each question is stored in a separate folder and can be compiled and executed independently.

## Project Structure

```text
dcit201-assignment1-java-22455096/
│
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
│
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
│
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
│
├── q4-abstraction/
│   ├── Notification.java
│   ├── Schedulable.java
│   ├── SmsNotification.java
│   ├── EmailNotification.java
│   ├── PushNotification.java
│   ├── NotificationService.java
│   └── NotificationTest.java
│
├── .gitignore
└── README.md
```

## Requirements

- Java Development Kit (JDK) 21 or later.
- A terminal or command prompt.
- Git for version control.

## How to Compile and Run

Open a terminal in the project directory and navigate to the folder for the question you want to run.

### Question 1 – Encapsulation

```powershell
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2 – Inheritance

```powershell
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3 – Polymorphism

```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4 – Abstraction

```powershell
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1 – Encapsulation: Mobile Money Wallet

The `MoMoWallet` class protects its data by declaring its fields private. This prevents other classes from directly changing sensitive information such as the wallet balance and PIN.

The class provides controlled methods for depositing, withdrawing, transferring money and changing the PIN.

### Why is there no `setBalance()` method?

A public `setBalance()` method would allow external classes to change the wallet balance directly, potentially bypassing important checks such as transaction validation, sufficient funds and withdrawal limits. The balance should only change through controlled operations such as deposits, withdrawals and transfers.

### Why is there no `getPin()` method?

A PIN is confidential authentication information. Providing a getter would expose it to other classes and weaken the security of the wallet. The PIN should only be used internally to verify transactions and PIN changes.

### What are the risks of making the balance public?

If the balance were public, any class could modify it without following the wallet's rules. This could allow invalid balances, unauthorized withdrawals or inconsistent transaction records. Keeping it private protects the integrity of the wallet.

### Program Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Insufficient balance: false
Daily limit exceeded: false
Change PIN: true
Invalid phone caught: Invalid phone number

Final Wallet Details:
Ali (024****567): GHS 6200.00
John (055****567): GHS 300.00
```

## Question 2 – Inheritance: Transport Fare System

The transport fare system uses inheritance to share common vehicle properties and behaviour.

The `Vehicle` class is the parent class. `Trotro`, `Taxi` and `IntercityBus` inherit from it. `VipBus` inherits from `IntercityBus`.

### Class Hierarchy

```text
                 Vehicle
                /   |    \
               /    |     \
          Trotro   Taxi   IntercityBus
                            |
                            |
                          VipBus
```

### Why use inheritance?

Inheritance reduces code duplication by allowing child classes to reuse common properties and methods from a parent class. Each child class can also introduce its own features or override inherited methods when necessary.

### Demonstrating the `final` method restriction

The `getRegistrationNumber()` method in `Vehicle` was declared `final`. An attempt was made to override it in `Taxi`.

The compiler produced this error:

```text
Taxi.java:35: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

This error occurs because a method declared `final` cannot be overridden by a subclass. This protects the implementation of that method from being changed by child classes.

### Program Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 21.00
--------------------------------
Reg: GW-5678-25 | Capacity: 4 | Air Conditioned: true
Fare for 20 km: GHS 48.00
--------------------------------
Reg: GT-9012-24 | Capacity: 50 | Company: VIP Jeoun
Fare for 20 km: GHS 50.00
--------------------------------
Reg: GS-3456-25 | Capacity: 40 | Company: STC | Wi-Fi: true
Fare for 20 km: GHS 90.00
--------------------------------
```

## Question 3 – Polymorphism: Employee Payroll System

The payroll system demonstrates polymorphism through method overloading and method overriding.

### Compile-time polymorphism

Compile-time polymorphism occurs when methods have the same name but different parameter lists. The compiler determines which method to call based on the arguments supplied.

In this project, the `calculateBonus()` method in the `Payroll` class is overloaded:

- `calculateBonus(Employee employee)` calculates the default bonus.
- `calculateBonus(Employee employee, double percent)` calculates a bonus using a specified percentage.

### Runtime polymorphism

Runtime polymorphism occurs when a subclass overrides a method inherited from its parent class. The version of the method executed is determined by the actual object type at runtime.

For example, `HourlyEmployee`, `CommissionEmployee` and `Intern` provide their own implementations of methods such as `calculatePay()` or `getRole()`.

### Why does an `Employee[]` display the correct roles?

An `Employee[]` array can store objects of different subclasses because they all inherit from `Employee`. When an overridden method is called on an array element, Java executes the implementation belonging to that object's actual class. This is runtime polymorphism.

### Program Output

```text
EMPLOYEE PAYROLL
================
ID: EMP001 | Name: Ama | Role: Salaried | Pay: GHS 3000.00
ID: EMP002 | Name: Kojo | Role: Hourly | Pay: GHS 3800.00
ID: EMP003 | Name: Akosua | Role: Commission | Pay: GHS 2500.00
ID: EMP004 | Name: Kwame | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 10500.00

Default Bonus (10%): GHS 300.00
Custom Bonus (20%): GHS 600.00

EMPLOYEE DESCRIPTIONS
Employee receives a fixed amount of GHS 3000.00.
Hourly employee: 180.0 hours worked.
Commission employee: GHS 10000.00 in sales.
Employee receives a fixed amount of GHS 1200.00.
```

## Question 4 – Abstraction: Notification System

The notification system demonstrates abstraction through an abstract class and an interface.

### Abstract Notification class

The `Notification` class is abstract because it represents a general notification rather than a specific notification channel.

It defines common properties such as the recipient and message, alongside abstract methods that subclasses must implement:

- `getChannel()`
- `isValidRecipient()`
- `getCost()`

The concrete classes `SmsNotification`, `EmailNotification` and `PushNotification` implement these methods according to their individual requirements.

### Why can an abstract class not be instantiated?

An abstract class may contain abstract methods that have no implementation. It is designed to serve as a base for subclasses. Therefore, Java does not allow objects to be created directly from it.

An attempt was made to instantiate `Notification`:

```java
Notification test = new Notification("0241234567", "Test message");
```

The compiler produced this error:

```text
NotificationTest.java:11: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("0241234567", "Test message");
                            ^
1 error
```

This demonstrates that the abstract class must be extended by a concrete subclass before an object can be created.

### Schedulable interface

The `Schedulable` interface defines the `schedule()` method. Classes that implement this interface must provide their own scheduling implementation.

`SmsNotification` and `EmailNotification` implement `Schedulable`, while `PushNotification` does not. This allows the notification service to schedule only notification types that support scheduling.

### Program Output

```text
NOTIFICATION RESULTS
====================
Channel: SMS | Recipient: 0241234567 | Message: Your payment was successful. | Cost: GHS 0.05
Channel: SMS | Recipient: 0551234567 | Message: This is a long SMS notificatio... | Cost: GHS 0.10
Channel: Email | Recipient: customer@gmail.com | Message: Your order has been confirmed. | Cost: GHS 0.00
Failed: Invalid recipient
Channel: Push | Recipient: tok_123456789 | Message: You have a new message. | Cost: GHS 0.00
Failed: Invalid recipient

Total Notification Cost: GHS 0.15

SCHEDULING RESULTS
==================
SMS scheduled for 2026-12-27 09:00 to 0241234567
SMS scheduled for 2026-12-27 09:00 to 0551234567
Email scheduled for 2026-12-27 09:00 to customer@gmail.com
```

## AI Usage Declaration

AI tools were used to assist with explaining portions of the Java implementation, understanding OOP concepts, and troubleshooting compilation and testing issues.

## Conclusion

This assignment demonstrates the four major principles of Object-Oriented Programming in Java: encapsulation, inheritance, polymorphism and abstraction. Each question uses separate classes to demonstrate how OOP principles can be applied to build modular, reusable and maintainable programs.
