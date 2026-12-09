Taco Time

Introduction
This is our OOP coursework. It is a console app where you can order a taco. Our product is Taco.

Description of the Software
You pick a taco (beef, chicken, al pastor or bean), then a shell (soft corn, hard shell or flour). After that you can add toppings like cheese, guacamole, salsa, sour cream and jalapenos. Every time something changes, the app shows you the new taco and price.

You can undo the last topping if you change your mind. You can't add the same topping twice, and you can't have salsa and jalapenos together (too spicy). At the end you place the order and pay by cash or card, or you cancel it.

If you type something wrong, like letters instead of a number, the app just asks again and doesn't crash.

Class Structure
Taco - abstract base for all tacos
BasicTaco - common code for plain tacos (name, price, shell)
BeefTaco, ChickenTaco, AlPastorTaco, BeanTaco - the taco types
TacoType, ShellType, ToppingType - enums for the menu options
TacoFactory - makes tacos and toppings
ToppingDecorator, Cheese, Guacamole, Salsa, SourCream, Jalapenos - the toppings
Command, AddToppingCommand - adding a topping and undoing it
Order, OrderStatus - the order itself
OrderObserver, ConsoleNotifier - notifications
PaymentMethod, CashPayment, CardPayment - fake payment
OrderApp - the menu
Main - starts the app

OOP Concepts Used
Encapsulation: fields are private, and we use getters to read them.
Inheritance: all four tacos extend BasicTaco, and all toppings extend ToppingDecorator.
Abstraction: Taco and BasicTaco are abstract, and Command, OrderObserver and PaymentMethod are interfaces.
Polymorphism: the order just has one Taco, and it doesn't care if it's a plain taco or one with five toppings, getPrice() still works. Same with cash and card payment.

Design Patterns
Factory (creational): TacoFactory creates the tacos and toppings, so the menu doesn't have to know about every class. If we want a new taco, we only change the factory.

Decorator (structural): each topping wraps the taco and adds its price and name. This way we can put any toppings together without making a class for every combo.

Observer (behavioural): the order tells ConsoleNotifier whenever something changes, and it prints the message. We used it for the notifications.

Command (behavioural): every topping we add is saved as a command, so undo just takes the last one back.

Sample Output
=== Welcome to Taco Time! ===

Please choose your taco:
1. Beef - 28,000 UZS
2. Chicken - 25,000 UZS
3. Al pastor - 30,000 UZS
4. Bean - 20,000 UZS
   Enter your choice (1-4): 1

Please choose your shell (only one shell per taco):
1. Soft corn tortilla (no extra charge)
2. Crispy hard shell (+2,000 UZS)
3. Flour tortilla (+1,000 UZS)
   Enter your choice (1-3): 2
   [Notification] Your order has been updated: Beef taco on a crispy hard shell | Price: 30,000 UZS

Would you like to add a topping?
...
Enter your choice (1-7): 1
[Notification] Your order has been updated: Beef taco on a crispy hard shell, cheese | Price: 33,000 UZS
Enter your choice (1-7): 7

Your total is 33,000 UZS.
1. Place the order
2. Cancel the order
   Enter your choice (1-2): 1

How would you like to pay?
1. Cash
2. Card
   Enter your choice (1-2): 1
   Please enter the amount of cash (UZS): 50000
   Payment received. Your change is 17,000 UZS.
   [Notification] Thank you! Your order has been placed and paid by cash: Beef taco on a crispy hard shell, cheese | Price: 33,000 UZS
   Thank you for visiting Taco Time. Goodbye!

Work Distribution
Sanjar (ID: 00021430, Git: tordev1): made the GitHub repo, the taco classes, TacoFactory, Main and this README.
Fayoziddin (ID: 00021645, Git: Daarin-Arch): the toppings (decorator), undo (command) and the class diagram.
Sultonbek (ID: 00024718, Git: Sultonbek Xayitov): Order, notifications, payments, the menu and the Git log screenshots.

How to Run
1. Open the project in IntelliJ IDEA (Java 11 or newer).
2. Run Main.main().
3. Type the number of an option and press Enter.

Assumptions
Prices are in UZS.
One taco per order.
Payment is fake, no real money or cards.

Conclusion
The app works and uses everything the coursework asked for. The hardest part for us was actually Git at the start (files ended up outside src), but after that it was fine.
