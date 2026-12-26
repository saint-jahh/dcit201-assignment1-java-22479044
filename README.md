# DCIT 201 Programming I: Assignment 1

**Name:** Dzah Kelvin Eli Kofi
**Student ID:** 22479044
**Repository:** https://github.com/saint-jahh/dcit201-assignment1-java-22479044

## Question 1

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Withdraw more than balance: false
Withdraw over daily limit: false
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN correctly: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 3
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

### Answer

There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules first. A setter would let any code skip those checks. There is no `getPin()` because nothing outside the wallet needs to read the PIN. The wallet compares it internally.

If `balance` were public, any code could write `wallet.balance = 1000000;` or set it to a negative number, ignoring the PIN, the daily limit and the transaction count.

## Question 2

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Answer

Class hierarchy:

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Compiler error after trying to override `getRegistrationNumber()` in `Taxi`:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so no subclass may replace it. This guarantees that every vehicle reports its registration number in the same way.

## Question 3

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Efua Sackey | Commission | GHS 2500.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus for Akosua Owusu: GHS 400.00
15% bonus for Akosua Owusu: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Sackey sold GHS 20000.00
Kwame Addo is on a fixed amount
```

### Answer

**Compile-time polymorphism:** the two `calculateBonus` methods in `Payroll` are overloaded. The compiler picks one from the number and types of the arguments.

**Run-time polymorphism:** `calculatePay()` and `getRole()` are overridden in the subclasses. In `toString()` and `totalPayroll()`, the version that runs depends on the actual object.

Each employee prints the correct role although the array type is `Employee[]` because Java uses dynamic method dispatch. The array type decides which methods can be called, but the object's real class decides which version runs.

## Question 4

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Lectures start on Monday. (cost GHS 0.05)
SMS to 0209876543: Reminder: Reminder: Reminder: ... (cost GHS 0.10)
FAILED: invalid SMS recipient 12345
Email to student@st.ug.edu.gh: Your assignment one has been m... (cost GHS 0.00)
Push to tok_abc123456: New notice posted. (cost GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 08:00
```

### Answer

Compiler error after trying `new Notification("a", "b")` in `main`:

```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` is abstract because it is incomplete: `getChannel()`, `isValidRecipient()` and `getCost()` have no bodies, so there is nothing to run for them.

`Notification` is an abstract class because all channels share fields (`recipient`, `message`), a constructor and the `send()` method. `Schedulable` is an interface because it only describes an ability that some notifications have and others do not. A class can extend one class only, but it can also implement interfaces.


