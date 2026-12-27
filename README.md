Student Name - Faith Haruna

Student ID - 22445110

The link for the repository:
https://github.com/Faith6888/dcit201-assignment1-java-22445110

**The output for Question 1(Encapsulation)**
```
Valid deposit of 8000: true
Invalid deposit of -100: false
A withdrawal made with a wrong pin: false
Withdraw 1000: true
Transfer 600 to John: true
The second person withdraws 900 (this is more than the available balance):false
The first person withdraws 4000(past the given daily limit): false
Change PIN: true
Caught : Phone number must be 10 digits starting with 0
Faith (024****511): GHS 6400.00
John (023****111): GHS 600.00
```

**The output for Question 2 - Inheritance**
```
Registration: GR-1234-56| Capacity: 5Route: Spintex - Accra Mall
The fare for 20km is GHS 26.00
Registration: GT-5678-90| Capacity: 4A/C: Yes
The fare for 20km is GHS 54.00
Registration: AS-2468-10| Capacity: 60Company: STC
The fare for 20km is GHS 50.00
Registration: GW-6932-89| Capacity: 15Company: VIP LTWifi: Yes
The fare for 20km is GHS 90.00
```

**The output for Question 3 - Polymorphism**
```
0000 | Faith | Salaried | GHS4000.00
0001 | John | Hourly | GHS2250.00
0002 | Valerie | Commission | GHS3500.00
0003 | Isaiah | Intern | GHS1200.00
Total payroll: GHS 10950.00
Bonus (10%): GHS 225.00
Bonus (15%): GHS 337.50
Faith is on a fixed amount.
John worked 150.0 hours.
Valerie sold GHS 30000.00.
Isaiah is on a fixed amount.
```

**The output for Question 4 - Abstraction**
```
SMS to 0241234567: Your quiz will be  on Friday. | Cost: GHS 0.05
SMS to 0559876543: Lectures resume on Monday. Lec... | Cost: GHS 0.10
Failed: Invalid Recipient 12345 (SMS)
Email to student@st.ug.edu.gh: Your results have been release... | Cost: GHS 0.00
Push to tok_abc12345: Class has moved to JQB 09. | Cost: GHS 0.00
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0559876543 scheduled for 2027-01-11 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

**How to run each question**
1. Open the terminal window using the shortcut Ctrl + `.
2. For question 1 of the assignment
``` 
cd q1-encapsulation
javac (ls *.java).Name
java WalletTest
```
3. For question 2 of the assignment
```
cd ..\q2-inheritance
javac (ls *.java).Name
java VehicleTest
```
4. For question 3 of the assignment
```
cd ..\q3-polymorphism
javac (ls *.java).Name
java PayrollTest
```
5. For question 4 of the assignment
```
cd ..\q4-abstraction
javac (ls *.java).Name
java NotificationTest
```


Question 1 (ENCAPSULATION):

**1. Why there is no setBalance()**
There is no setter for the balance because if there were one, any code outside the class could easily change their account balance say from an original 500 to 50000 without having actually deposited any money to warrant the change.

**2. Why there is no getPin()**
The PIN is supposed to be the private information of the owner and not accessible to any external code. There is therefore no getter to access such private information from outside the MoMoWallet class.

**3. What could go wrong if balance were public?**
That would mean that any code outside of the MoMoWallet class would be able to access a user's balance and be able to easily change it. It could even be set to an invalid negative value and none of the wallet's checks would run.

Question 2 (INHERITANCE):

**1. The class hierarchy**

```
Vehicle
|_______Trotro
|_______Taxi
|_______IntercityBus
    |_______VipBus
```

**2. The compilation error when overriding getRegistrationNumber() in class Taxi**
The first part of the error - 
```
Error: Cannot override the final method from Vehicle
```

The error after compiling -  
```
.\Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber(){
                  ^
  overridden method is final
1 error
```
This error occurs because we cannot override a method that has been declared final. Once a method is made final, as the name suggests it is indeed final and therefore no subclass can override it.

Question 3 (POLYMORPHISM):

**1. Compile time polymorphism**
This is shown through overloading in the method calculateBonus(). There are two methods with the same name but different number of parameters passed to it. Java decides which one to use at compile time based on the arguments passed.

**2. Run time polymorphism**
This is shown through method overriding. The classes CommissionEmployee and HourlyEmployee override calculatePay() and getRole() while the Intern class overrides only getRole().

**3. Why each employee prints the right role**

Although the array type is Employee[] each element keeps its real type, such as HourlyEmployee or Intern. When the program runs, Java calls the getRole() method belonging to the actual object, not the array type, so each employee prints the correct role. This is called dynamic method binding.

Question 4 (ABSTRACTION):

**1. The compile error from new Notification()**

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```
This occurs because the class Notification is abstract and abstract classes cannot be instantiated.

**2. Why Notification is an Abstract class and Schedulable is an interface**
Notification is an abstract class because all notifications share fields and code but each type has its own channel, recepient check and cost (each would extend and complete something from the abstract class). Schedulable is an interface because it only describes an ability. SMS and email can be scheduled but push notifications cannot, so only those two classes implement it.

**DISCLOSURES**
1. I made use of AI in order to understand how to create the repositroy for the assignment.
2. I made use of AI when I was unable to understand a line of code or needed further clarification.
3. I made use of AI to explain error messages where they were new to me and hard to interpret.
