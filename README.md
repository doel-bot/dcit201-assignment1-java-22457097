# DCIT 201 Assignment 1

**Name:** Elizabeth Dogbey

**Student ID:** 22457097

**Repository:** https://github.com/doel-bot/dcit201-assignment1-java-22457097

## How to run
Open a terminal in the question's folder, then run:

- Q1 (q1-encapsulation): `javac *.java` then `java WalletTest`
- Q2 (q2-inheritance): `javac *.java` then `java VehicleTest`
- Q3 (q3-polymorphism): `javac *.java` then `java PayrollTest`
- Q4 (q4-abstraction): `javac *.java` then `java NotificationTest`

## Question 1: Encapsulation
### Output
```
Valid deposit: true
Deposit of 0: false
Kofi deposit: true
Wrong PIN: false
Negative withdrawal: false
Successful withdrawal: true
Transfer to Kofi: true
Transfer to self: false
Transfer to null: false
More than balance: false
Over daily limit: false
Wrong old PIN: false
Bad new PIN: false
PIN change: true
Ama's transactions: 3
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 7500.00
Kofi Boateng (020****543): GHS 400.00

```
### Answer
There is no setBalance() so the balance can only change through methods that check the rules. There is no getPin() so no outside code can read the PIN. If balance were public, any code could set it to any value, even a negative one, without a PIN, limit check or transaction count.

## Question 2: Inheritance
### Output
```
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00
Reg: GT-2345-23 | Capacity: 15 | Route: Madina - Accra
Fare for 20 km: GHS 19.00
Reg: GW-3456-22 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-4567-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GE-5678-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```
### Class hierarchy
```
                     
                         Vehicle   
                     
                            ^
                            | extends
          __________________________________________
            |              |                 |
          Trotro          Taxi        IntercityBus  
    
                                              ^
                                              | extends

                                            VipBus
                                         
```
### Compiler error
```
java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```
The method is declared final in Vehicle, so no subclass is allowed to override it.

## Question 3: Polymorphism
### Output
```
S001 | Ama Owusu | Salaried | GHS 3000.00
H002 | Kofi Asante | Hourly | GHS 3500.00
C003 | Esi Boakye | Commission | GHS 2000.00
I004 | Yaw Darko | Intern | GHS 1200.00
Total payroll: GHS 9700.00
Default bonus: GHS 350.00
15% bonus: GHS 525.00
Ama Owusu is on a fixed amount
Kofi Asante worked 170.0 hours
Esi Boakye sold GHS 10000.0
Yaw Darko is on a fixed amount
```
### Answer
Compile-time polymorphism is the two calculateBonus methods (overloading): Java picks one from the arguments when compiling. Run-time polymorphism is the overriding of calculatePay() and getRole(). Although the array type is Employee[], each element is really a subclass object, and Java runs the method of the actual object while the program runs.

## Question 4: Abstraction
### Output
```
SMS to 0241234567: Class starts at 8am | Cost: GHS 0.05
SMS to 0209876543: Reminder: the DCIT 201 lab dem... | Cost: GHS 0.10
FAILED: invalid recipient 12345
Email to ama@st.ug.edu.gh: Your results are ready | Cost: GHS 0.00
Push to tok_abc12345: New notice on the app | Cost: GHS 0.00
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```
### Compiler error
```
java: Notification is abstract; cannot be instantiated
```
An abstract class is incomplete because some methods have no body, so no object can be created from it directly.

Notification is an abstract class because all notifications share fields and code, such as send(). Schedulable is an interface because it is only an ability that some notifications have, and it shares no fields or code.

## AI use statement
I used two AI tools (Claude and Gemini) to help with this assignment. They broke each question down into simple to understand terms.They helped me understand the requirements of the project, understand error messages and help debug code.