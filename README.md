# dcit201-assignment1-java-22460118
 Name: Agyeman Randolph Kwesi
 Student ID: 22460118 
 Repository:  dcit201-assignment1-java-22460118

## Q1: Encapsulation

1. No setBalance(): anyone could change the balance and skip the checks. Only deposit, withdraw and transfer should change it.
2. No getPin(): the PIN is secret. The class checks it but never shares it.
If balance were public: someone could write wallet.balance = 1000000; or make it negative.

## Q2: Inheritance

````
Vehicle
|— Trotro
|— Taxi
|— IntercityBus
  |— VipBus
````

````
Taxi.java:26: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
^
overridden method is final
1 error
````

````
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-4321-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-8765-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
````


## Q3:Polymorphism
1. Compile-time (overloading): the two calculateBonus methods have the same name but different parameters. Java picks one while compiling.
2. Run-time (overriding): subclasses have their own calculatePay() and getRole(). Java picks one while the program runs.
3. Employee[] array: each object keeps its real type (e.g. Intern), so Java runs that type’s method. This is dynamic binding.
````
S001 | Ama Mensah | Salaried | GHS 4000.00
H002 | Kofi Boateng | Hourly | GHS 3500.00
C003 | Esi Owusu | Commission | GHS 2750.00
I004 | Yaw Darko | Intern | GHS 1200.00
Total payroll: GHS 11450.00
Bonus (10%): GHS 400.00
Bonus (15%): GHS 600.00
Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Esi Owusu sold GHS 15000.00
Yaw Darko is on a fixed amount
````


## Q4: Abstraction
1. 
````
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
new Notification("Ama", "Hi");
^
1 error
````

````
SMS to 0241234567: Lectures start on Monday (GHS 0.05)
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
Email to ama@st.ug.edu.gh: Your exam timetable has been r... (GHS 0.00)
Push to tok_abc12345: Assignment due Friday (GHS 0.00)
FAILED: invalid Email recipient wrongemail.com
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
PS
````

2. Why: abstract classes can’t be turned into objects. getChannel, isValidRecipient and getCost have no code yet, so subclasses must provide it.
3. Abstract class = “is a”: every notification is a Notification and shares its fields and send().
4. Interface = “can do”: only SMS and email can be scheduled (Schedulable), not push.
5.  Rule: a class can extend only one class but implement many interfaces.


## In the beginning , i used Claude to explain certain concepts to me, then through my workings , i used it to check errors and how to fix them.