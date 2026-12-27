# dcit201-assignment1-java-22448981

**Full name:** Oduro Benedicta Asumaa  
**Student ID:** 22448981  
**Public repository:** https://github.com/Bene-OD/dcit201-assignment1-java-22448981

## AI tool statement

I used GitHub Copilot (an AI coding assistant) to create the Java source files, test programs, README documentation, and run/verify the commands. I reviewed the generated code and test outputs for correctness.

## How to run

Run all commands from a question folder.

### Question 1

```text
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2

```text
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3

```text
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4

```text
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1: Encapsulation

`MoMoWallet` has no `setBalance()` and no `getPin()` because balance and PIN are sensitive state that must only change through checked operations. There is no direct setter for the balance, and the PIN is never exposed. If `balance` were public, any external code could set it to an arbitrary or negative value, bypass daily-limit checks and transaction counting, corrupt account records, or create money without a valid deposit. If `getPin()` existed or `pin` were public, PIN disclosure could permit unauthorized withdrawals and PIN changes.

### Q1 output

```text
Valid deposit: true
Invalid deposit: false
Wrong-PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Amount larger than balance: false
Withdrawal breaks daily limit: false
PIN change: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 5800.00
Kwame Ofori (055****321): GHS 400.00
```

## Question 2: Inheritance

### Class hierarchy

```text
Vehicle
  |-- Trotro
  |-- Taxi
  |-- IntercityBus
  |     |-- VipBus
```

The compiler experiment I added conceptually by attempting the following in `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "custom";
}
```

Compiler error:

```text
Taxi.java:...: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared `public final String getRegistrationNumber()` in `Vehicle`, so Java does not allow subclasses to override it. This protects the registration number's shared behavior and keeps it consistent.

### Q2 output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Accra - Madina
Fare for 20 km: GHS 21.00
Reg: GT-2222-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 45.60
Reg: GB-3001-24 | Capacity: 45 | Company: Metro Express
Fare for 20 km: GHS 50.00
Reg: VP-4004-26 | Capacity: 36 | Company: Royal Coaches | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

## Question 3: Polymorphism

Compile-time polymorphism is shown by overloaded `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` methods, plus the calls that use the `Employee[]` reference type. The compiler chooses the overload from the method signature and argument list.

Run-time polymorphism is shown by storing every subclass in an `Employee[]` array and calling `calculatePay()`, `getRole()`, and `toString()`. The JVM dispatches each call to the implementation belonging to the actual object type.

Although the array is declared `Employee[]`, each element is one of the subclass objects. `Employee.toString()` calls virtual methods `getRole()` and `calculatePay()` rather than fixed fields, so dispatch reaches `HourlyEmployee`, `CommissionEmployee`, or `Intern` at run time and prints the correct role and pay.

### Q3 output

```text
ST-100 | Ama Mensah | Salaried | GHS 3500.00
ST-101 | Kojo Addo | Hourly | GHS 4375.00
ST-102 | Esi Quaye | Commission | GHS 2400.00
ST-103 | Naa Lartey | Intern | GHS 1200.00
Total payroll: GHS 11475.00
10% bonus for Kojo: GHS 437.50
15% bonus for Kojo: GHS 656.25
Ama Mensah is on a fixed amount.
Kojo Addo worked 170.0 hours.
Esi Quaye sold GHS 8000.00.
Naa Lartey is on a fixed amount.
```

## Question 4: Abstraction

The attempted statement:

```java
Notification notification = new Notification("0241234567", "Hello");
```

produced this compiler error:

```text
NotificationTest.java: error: Notification is abstract; cannot be instantiated
        Notification notification = new Notification("0241234567", "Hello");
                                     ^
1 error
```

`Notification` is an abstract class because it represents a general notification while providing shared state and a concrete `send()` implementation. It also declares channel-specific abstract operations. `Schedulable` is an interface because scheduling is a capability that only some notifications implement; it declares a contract without representing a kind of notification.

### Q4 output

```text
SMS | 0241234567 | Lectures resume tomorrow. | GHS 0.05
Email | student@ug.edu.gh | Course details are available. | GHS 0.00
Push | tok_abc123456789 | Check the app. | GHS 0.00
FAILED: Invalid recipient
SMS | 0557654321 | This is an SMS message that de... | GHS 0.10
Total cost: GHS 0.15
Scheduled SMS to 0241234567 for 2026-12-28 09:00
Scheduled Email to student@ug.edu.gh for 2026-12-28 09:00
Scheduled SMS to 0557654321 for 2026-12-28 09:00
```