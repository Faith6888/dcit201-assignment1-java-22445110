Student Name - Faith Haruna

Student ID - 22445110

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