// David Ackom Hayford | 22483130 | https://github.com/dey-maker/dcit201-assignment-java-22483130
=== Q1: MoMoWallet Test ===
Valid deposit (6000): true
Invalid deposit (-50): false
Withdraw wrong PIN: false
Valid withdraw (1500): true
Transfer to Kwame (500): true
Withdraw > balance (4500): false
Withdraw > daily limit (3500): false
Change PIN (wrong old): false
Change PIN (valid): true
Withdraw with new PIN (200): true
Caught invalid phone: Phone number must be 10 digits starting with 0.

Final Wallet States:
Ama Mensah (024****567): GHS 3800.00 | Transactions: 4
Kwame Boateng (055****543): GHS 500.00 | Transactions: 1

=== Q2: Transport Fares Test (20 km Trip) ===
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GE-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 55.00

Reg: GT-3456-24 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00

=== Q3: Staff Payroll Test ===
STF-001 | Abena Osei (Salaried) | Pay: GHS 4500.00
STF-002 | Kofi Mensah (Hourly) | Pay: GHS 4375.00
STF-003 | Yaw Boateng (Commission) | Pay: GHS 4400.00
STF-004 | Esi Appiah (Intern) | Pay: GHS 1200.00

Total Payroll: GHS 14475.00

Default 10% Bonus for Abena Osei: GHS 450.00
Custom 15% Bonus for Abena Osei: GHS 675.00

Staff Descriptions:
- Abena Osei is on a fixed amount.
- Kofi Mensah worked 170.0 hours.
- Yaw Boateng made GHS 30000.00 in sales.
- Esi Appiah is on a fixed amount.

Question 4
=== SENDING ALL NOTIFICATIONS ===
[SMS] To: 0241234567 | Message: "Reminder: DCIT 201 lab starts ..." | Cost: GHS 0.05
[SMS] To: 0559876543 | Message: "Dear Student, please remember ..." | Cost: GHS 0.10
[Email] To: kwame.mensah@st.ug.edu.gh | Message: "Your interim assessment grades..." | Cost: GHS 0.00
[Push] To: tok_98a7bc654321 | Message: "New announcement posted on Sak..." | Cost: GHS 0.00
[SMS] FAILED: Invalid recipient (12345)
Total Cost of Valid Notifications: GHS 0.15

=== SCHEDULING VALID SCHEDULABLE NOTIFICATIONS ===
[SMS] Scheduled for 0241234567 at 2026-12-30 08:00
[SMS] Scheduled for 0559876543 at 2026-12-30 08:00
[Email] Scheduled for kwame.mensah@st.ug.edu.gh at 2026-12-30 08:00

Question 1
Readme Answers
No setbalance(): Allowing external code to set the balance directly would bypass all business rules such as checking for negative amounts, requiring a valid PIN for withdrawals, enforcing the (DAILY_LIMIT) of GHS 5000.00, and incrementing transactionCount.
No getPin(): A PIN is sensitive security data. Exposing it via a getter would allow any outside class to read the user's PIN and authorize fraudulent withdrawls or transfers.PIN verification should only happen internally inside the class.
Any external code could directly assign invalid or fraudulent values (e.g wallet.balance= 100000000.0 or wallet,balance =-500.0) without depositing real funds, without PIN authentication, and without recording any transaction history or respecting daily withdrawl limits.

Question 2
Class Hierarchy Diagram
             Vehicle
         _______|______   
        |       |      |
        Trotro  Taxi  IntercityBus
                        |
                        VipBus

    Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
  Explanation
  In Vehicle, getRegistrationNumber() is declared with the final keyword (public final String getRegistrationNumber()). In java, marking a method final prevents any subclass from overriding or modifying its behavior. This guarantess that a vehicle's registration number cannot be altetred by child classes

  Question 3
  Compile-Time vs. Run-Time Polymorphism:**
  Compile-time Polymorphism (Method Overloading):Shown in Payroll with the two overloaded calculateBonus methods: ` calculateBonus(Employee e) and calculateBonus(Employee e, double percent). The compiler decides which version to call based on the number and types of arguments passed.
  Run-Time Polymorphism (Method Overriding & Dynamic Dispatch):Shown when subclasses (HourlyEmployee, CommissionEmployee, Intern) override calculatePay() and getRole(). When Payroll.totalPayroll(Employee[] staff)loops through the Employee[] array and calls e.calculatePay(), or when Employee.toString() calls getRole() and calculatePay(), the JVM determines the actual object type at runtime and executes the subclass's overridden method.
Why each employee prints the correct role despite the Employee[] array type:
  Even though the reference type of each element in the array is Employee, each slot points to a concrete subclass object (HourlyEmployee, CommissionEmployee, Intern, or Employee) in memory. Because toString() calls getRole() rather than hardcoding a string, Java uses dynamic method dispatch at runtime to invoke the overridden getRole() method belonging to the actual object's class.



 Question 4: Abstraction
Compiler Error when calling new Notification(...) in main:
text
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Test message");
                         ^
1 error


Explanation:
  Notification is declared abstract and contains abstract methods (getChannel(), isValidRecipient(), getCost()) that have no implementation body. Because the blueprint is incomplete, Java forbids creating an instance of Notification directly; only concrete subclasses that implement all abstract methods can be instantiated.
Why Notification is an abstract class while Schedulable is an interface ?
  Notification (Abstract Class): Represents a core is-a identity shared by every notification type. It holds common state (private final String recipient and message) and shared concrete logic (send()), which interfaces cannot store as instance fields.
  Schedulable (Interface): Represents an optional **"can-do" capability** (schedule(String dateTime)). While SMS and email notifications can be scheduled for later delivery, push notifications are immediate and not schedulable. Making Schedulable an interface allows SmsNotification and EmailNotification to adopt scheduling without forcing PushNotification to inherit a method it does not support.

  AI usage
  I used an AI assistant (Google Gemini) to  explain the submission requirements as well as the errors I encountered during the coding of the project

