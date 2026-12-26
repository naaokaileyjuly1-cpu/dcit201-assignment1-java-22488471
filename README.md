Name: Okantey Naa Okailey
Student ID: 22488471
Repository:dcit201-assignment1-java-22488471
How to Run
Q1-Encapsulation
cd path/to/momowallet
javac *.java
java WalletTest
Q2-Inheritance
cd path/to/transport
javac *.java
java VehicleTest

Q3-Polymorphism
cd path/to/payroll
javac *.java
java PayrollTest

Q4-Abstraction
cd path/to/notifications
javac *.java
java NotificationTest

OUTPUT
Q1-Encapsulation
Valid deposit (6000): true
Invalid deposit (-50): false
Invalid deposit (0): false
Withdraw wrong PIN: false
Withdraw valid (500): true
Transfer Naa -> Kofi (1200): true
Withdraw > balance: false
Withdraw breaks daily limit (3400): false
Change PIN (valid): true
Change PIN (bad new PIN): false
Caught invalid phone: Phone number must be 10 digits starting with 0.

--- Final Wallets ---
Naa Okailey (024****567): GHS 4300.00 | Txns: 3
Kofi Mensah (020****543): GHS 1200.00 | Txns: 1

  Q2-Inheritance
  Reg: GW-9473-24 | Capacity: 15 | Type: Trotro | Route: Circle - Madina | 20km Fare: GHS 21.00
Reg: GR-3322-25 | Capacity: 4 | Type: Taxi | A/C: Yes | 20km Fare: GHS 48.00
Reg: AS-3310-23 | Capacity: 45 | Type: Intercity Bus | Company: STC | 20km Fare: GHS 90.00
Reg: GT-9004-26 | Capacity: 32 | Type: Intercity Bus | Company: OA Travel | VIP Wi-Fi: Yes | 20km Fare: GHS 180.00

Q3-Polymorphism
--- Staff Payroll ---
EMP-001 - Naa Okailey (Salaried): GHS 4500.00
EMP-002 - Kofi Mensah (Hourly): GHS 6387.50
EMP-003 - Ama Serwaa (Commission): GHS 900.00
EMP-004 - Kwesi Boateng (Intern): GHS 1200.00

Total Payroll: GHS 12987.50
Bonus (default 10%) for Naa Okailey: GHS 450.00
Bonus (15%) for Naa Okailey: GHS 675.00

--- Descriptions ---
Naa Okailey is on a fixed amount (GHS 4500.00).
Kofi Mensah worked 175.0 hours this period.
Ama Serwaa sold GHS 18000.00 this period.
Kwesi Boateng is on a fixed amount (GHS 1200.00).

Q4-Abstraction
--- Sending Notifications ---
[SMS] To 0241234567 | "Lecture moved to Room B2." | Cost: GHS 0.05
[SMS] To 0209876543 | "Dear students, please note tha..." | Cost: GHS 0.10
[Email] To student@ug.edu.gh | "Lab manual uploaded." | Cost: GHS 0.00
[Push] To tok_98a7bc65d4e3 | "New quiz available." | Cost: GHS 0.00
[SMS] FAILED: Invalid recipient '12345'
Total Cost (valid notifications): GHS 0.15

--- Scheduling Valid Schedulable Notifications ---
[SMS] Scheduled for 2026-12-28 08:30 -> 0241234567
[SMS] Scheduled for 2026-12-28 08:30 -> 0209876543
[Email] Scheduled for 2026-12-28 08:30 -> student@ug.edu.gh

e) Q1-No setBalance(): so that nobody can change the money without the class checking it.
No getPin(): so that nobody can see the secret PIN.
If balance were public, anyone could change it to any amount, even a negative one, and skip all the rules.

Q2- Class Hierarchy
Vehicle(Parent class to Trotro,Taxi and IntercityBus)
├─ Trotro
├─ Taxi
└─ IntercityBus(Parent class to VipBus)
    └─VipBus

  Q3- a) Compile time Polymorphism 
  Payroll.calculateBonus(e) and Payroll.calculateBonus(e, percent) are overloaded methods.
  Java chooses which one to run while compiling, based on the arguments you pass
       b) Runtime Ploymorphism
getRole() is overridden in HourlyEmployee, CommissionEmployee, and Intern.
calculatePay() is overridden in HourlyEmployee and CommissionEmployee.
toString() is overridden from Object.
c) Why every employee prints the right role.
  getRole() is overridden in HourlyEmployee, CommissionEmployee, and Intern.
calculatePay() is overridden in HourlyEmployee and CommissionEmployee.
toString() is overridden from Object.

Q4- a)[{
	"resource": "/c:/Users/Okanteys/OneDrive/Documents/dcit201-assignment1-java-22488471/q4-abstraction/NotificationTest.java",
	"owner": "java",
	"code": "16777373",
	"severity": 8,
	"message": "Cannot instantiate the type Notification",
	"source": "Java",
	"startLineNumber": 32,
	"startColumn": 26,
	"endLineNumber": 32,
	"endColumn": 38,
	"modelVersionId": 19,
	"origin": "extHost1"
}]
This is because, Notification declares abstract methods (getChannel(), isValidRecipient(), and getCost()) with no method bodies.
Hence, java not allowing you to create a standalone object for Notification.

b) Why Notification is an abstract class and Schedulable is an interface
Notification is abstract because its subclasses  share state and constructors and Schedulable is an interface because it provides an optional behaviour
across unrelated sources.

I used Claude.ai to construct the the workflow of this assignment and to explain how to go about some of the tasks in this assignment.
