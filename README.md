# dcit201-assignment1-java-22485193
Name: Bess Kuukua Aseda Bassaw
Student ID: 22485193
Repository: https://github.com/bess-ss/dcit201-assignment1-java-22485193

##Question 1: Encapsulation
Output:
```
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Good withdrawal: true
Zero withdrawal: false
Transfer: true
Transfer to null: false
Transfer to self: false
More than balance: false
Over daily limit: false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Old PIN after change: false
New PIN after change: true
Caught: Phone number must be 10 digits starting with 0
Caught: Pin must be exactly 4 digits
Phone: 0241234567, owner: Aj Shabeel
Aj balance: 6690.0
Aj transactions: 5
Lindsay transactions: 1
Aj Shabeel (024****567): GHS 6690.00
Lindsay Straube (020****543): GHS 100.00
```

There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because the PIN is secret and the class only needs to compare it. If balance were public, any code could set it to a negative or made-up amount, skipping the PIN, the daily limit and the transaction count.

##Question 2: Inheritance
Output:
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```
Class Hierarchy:
```
Vehicle
├── Trotro
├── Taxi
├── IntercityBus 
    ├── VipBus
```

Compiler error when Taxi overrides getRegistrationNumber():

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
  overridden method is final
1 error
```

This happens because getRegistrationNumber() is declared final in Vehicle, so subclasses are not allowed to override it.

##Question 3: Polymorphism
Output:
```
S001 | Deji Olatunji | Salaried | GHS 3500.00
S002 | Mary Lemaire | Hourly | GHS 3500.00
S003 | Elise Aljundi | Commission | GHS 2500.00
S004 | Malco | Intern | GHS 1200.00
Total payroll: GHS 10700.00
Bonus (10%): GHS 350.00
Bonus (15%): GHS 525.00
Deji Olatunji is on a fixed amount
Mary Lemaire worked 170.0 hours
Elise Aljundi sold GHS 10000.00
Malco is on a fixed amount
```
Compile-time polymorphism: the two overloaded calculateBonus methods in Payroll. Java chooses which one to call from the arguments when compiling.

Run-time polymorphism: the overridden calculatePay() and getRole() methods. Java chooses the version while the program runs.

Each employee prints the correct role even though the array type is Employee[] because Java looks at the actual object, not the type of the variable, when it calls an overridden method.

##Question 4: Abstraction
Output:
```
SMS to 0244284867: Lectures start at 8am. (GHS 0.05)
SMS to 0209872155: Reminder: Reminder: Reminder: ... (GHS 0.10)
Email to bbassaw@st.ug.edu.gh: Your results are now available... (GHS 0.00)
Push to tok_csd01122: New notice from the faculty. (GHS 0.00)
FAILED: invalid recipient for Email: wrong-address
Total cost: GHS 0.15
SMS to 0244284867 scheduled for 2027-01-04 08:00
SMS to 0209872155 scheduled for 2027-01-04 08:00
Email to bbassaw@st.ug.edu.gh scheduled for 2027-01-04 08:00
```
Compiler error for new notification:
```
java: Notification is abstract; cannot be instantiated
```
Notification is an abstract class because all notifications share fields, a constructor and the send() method. Schedulable is an interface because it only describes an ability that some notifications have (SMS and email), and others (push) do not.