# DCIT 201 Assignment 1

**Name:** Nkansah Stephen Darko
**Student ID:** 22462308
**Repository:** https://github.com/nkansahstephendarko-rgb/dcit201-assignment1-java-22462308

## AI use
I used Claude (an AI tool),to clarify object-oriented programming concepts (encapsulation, inheritance, polymorphism, and abstraction), understand specific assignment requirements and edge cases, and explain compiler and error messages. I did not ask AI to write my assignment code; I wrote the Java classes, test programs, and repository setup myself and can explain every line of code.

## Q1: Encapsulation
Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 10000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to self: false
Transfer to null: false
Kofi withdraws more than balance: false
Ama breaks daily limit: false
Change PIN: true
Change PIN with wrong old PIN: false
Caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 9200.00
Kofi Boateng (020****543): GHS 300.00
```

### In your README

There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules. There is no `getPin()` because no outside code needs to know the PIN. It only gets checked inside the class. If `balance` were public, any code could write `wallet.balance = 1000000` or make it negative, skipping the PIN, the daily limit and the transaction count.

## Q2: Inheritance
Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 70.00
Reg: GW-1357-25 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 135.00
```

### In your README

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Overriding `getRegistrationNumber()` in `Taxi` gives:

```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so no subclass is allowed to override it.

## Q3: Polymorphism
Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
E001 | Abena Owusu | Salaried | GHS 4000.00
E002 | Yaw Asante | Hourly | GHS 3500.00
E003 | Efua Danso | Commission | GHS 2500.00
E004 | Kwame Appiah | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Abena Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Danso sold GHS 20000.00
Kwame Appiah is on a fixed amount
```

### In your README

**Compile-time polymorphism:** the two `calculateBonus` methods in `Payroll`. The compiler picks one based on the arguments.

**Run-time polymorphism:** `calculatePay()` and `getRole()` are overridden in the subclasses. When `toString()` or `totalPayroll()` calls them, Java picks the version at run time.

Each employee prints the correct role although the array type is `Employee[]` because the array type only controls which methods we may call. The method that actually runs depends on the real object (dynamic dispatch).

## Q4: Abstraction
Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
SMS to 0209876543: Reminder: Reminder: Reminder: ... (GHS 0.10)
Email to student@st.ug.edu.gh: Your results are now available... (GHS 0.00)
FAILED: invalid Email recipient wrong-address
Push to tok_abc12345: New assignment posted. (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2026-12-20 08:00
SMS to 0209876543 scheduled for 2026-12-20 08:00
Email to student@st.ug.edu.gh scheduled for 2026-12-20 08:00
```

### In your README

Writing `new Notification("a", "b")` in `main` gives:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` is abstract, so it has methods with no body and cannot be created on its own.

`Notification` is an abstract class because all channels share state (recipient, message) and code (`send()`). `Schedulable` is an interface because it is only an ability that some channels have. A class can extend one class but still implement interfaces, and `PushNotification` simply does not implement it.
