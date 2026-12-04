# កំណត់ត្រាសង្ខេប — Java → Spring → Spring Boot

បានធ្វើបច្ចុប្បន្នភាព៖ 2026-11-30។ គ្របដណ្ដប់ Java OOP, Exception Handling, Generics, Collections និង Modern Java ទាំង៦ផ្នែក។ Collections ចំណុច 6–12 រៀនតាម note និងកូដតាមសំណើអ្នករៀន។
នេះមិនមែនជាការបញ្ជាក់ថាអ្នករៀនបានអនុវត្តដោយខ្លួនឯងគ្រប់ចំណុចទេ។

**របៀបអាន៖** ឧទាហរណ៍ខ្លះជា Class ពេញ ខ្លះជា Method ឬ Statements ដែលត្រូវដាក់ក្នុង Class/main ដែលពាក់ព័ន្ធ។ Class ឈ្មោះដូចគ្នាក្នុងមេរៀនផ្សេងគ្នាជាឧទាហរណ៍ដាច់ដោយឡែក មិនត្រូវ Copy ទាំងអស់ក្នុង File តែមួយទេ។ Collection examples ប្រើ `java.util.List` និង `java.util.ArrayList`; file examples ប្រើ imports ពី `java.io` និង `java.nio.file` តាមកូដ Project។

## 1. Class and Object

**និយមន័យ៖** Class ជាគំរូកំណត់ទិន្នន័យ និងមុខងារ។ Object ជា Instance ជាក់លាក់ដែលបង្កើតពី Class។ OOP ជាការរៀបចំកម្មវិធីតាម Objects និងទំនាក់ទំនងរបស់វា។

**Syntax / ឧទាហរណ៍៖**

```java
class Student {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    public void changeName(String newName) {
        this.name = newName;
    }
}
// ក្នុង main():
// Student dara = new Student("Dara");
```

**ការប្រើប្រាស់៖** តំណាងឱ្យ Student, Product, Customer ឬ Order ក្នុងប្រព័ន្ធ។
**កូដមេរៀន៖** `src/main/java/com/datajpa/learning/fundamentals/classobject/`។

### 1.1. Constructors

**និយមន័យ៖** Constructor រៀបចំ State ដំបូងពេលបង្កើត Object; ឈ្មោះដូច Class និងគ្មាន Return Type។

```java
public Student(String name) {
    this.name = name;
}
```

**ការប្រើប្រាស់៖** កំណត់ឈ្មោះពេល `new Student("Dara")`។ Constructor មិនត្រូវបានទទួលមរតកទេ។

### 1.2. Fields និង State

**និយមន័យ៖** Field ជា Variable ក្នុង Class; State ជាតម្លៃបច្ចុប្បន្នរបស់ Fields របស់ Object។

```java
private String name;
private int score;
```

**ឧទាហរណ៍៖** Object មួយមាន name = Dara និង score = 90; មួយទៀតមាន State ផ្សេង។

### 1.3. Methods និង Behavior

**និយមន័យ៖** Method កំណត់មុខងារ; Behavior ជាសកម្មភាពដែល Object អាចធ្វើ។

```java
public void changeName(String newName) {
    this.name = newName;
}
```

**ការប្រើប្រាស់៖** `dara.changeName("Visal")` ប្ដូរ State របស់ Object នោះ។ `void` មានន័យថាគ្មានតម្លៃ return។

### 1.4. this

**និយមន័យ៖** `this` យោងទៅ Object បច្ចុប្បន្ន។

```java
this.name = name;
```

**ពន្យល់៖** ខាងឆ្វេងជា Field របស់ Object; ខាងស្ដាំជា Parameter ក្នុង Constructor។

### 1.5. References និង Identity

**និយមន័យ៖** Reference ជាតម្លៃយោងទៅ Object; Identity ជាភាពជាវត្ថុដាច់ដោយឡែក ទោះ State ដូចគ្នា។

```java
Student first = new Student("Dara");
Student alias = first;
Student second = new Student("Dara");
System.out.println(first == alias);  // true
System.out.println(first == second); // false
```

**ចំណាំ៖** Variables ពីរអាចយោងទៅ Object តែមួយ។ `==` នៅទីនេះប្រៀបធៀប Reference identity មិនមែនឈ្មោះសិស្ស។

**ចំណុចគន្លឹះ៖** Class មួយបង្កើត Objects ច្រើនបាន; Fields រក្សា State; Methods ផ្ដល់ Behavior; Reference មិនមែនជា Object ខ្លួនឯង។

## 2. Encapsulation

**និយមន័យ៖** ដាក់ទិន្នន័យ និងមុខងារគ្រប់គ្រងវាជាមួយគ្នា ហើយកំណត់ការចូលប្រើ ដើម្បីឱ្យ State គោរពច្បាប់។

```java
class Product {
    private int stockQuantity;

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        if (quantity > stockQuantity) {
            throw new IllegalArgumentException("Not enough stock.");
        }
        stockQuantity -= quantity;
    }
}
```

**ការប្រើប្រាស់៖** ទប់ស្កាត់ការកែស្តុក ឬសមតុល្យដែលខុសច្បាប់។
**កូដមេរៀន៖** `fundamentals/encapsulation/`។ ឧទាហរណ៍ពេញមាន Constructor និង addStock។

### 2.1. private និង Getter

**និយមន័យ៖** `private` កំណត់ការចូលប្រើដោយផ្ទាល់; Getter ផ្ដល់មុខងារអានតម្លៃ។

```java
private int stockQuantity;
public int getStockQuantity() {
    return stockQuantity;
}
```

**ចំណាំ៖** មិនចាំបាច់បង្កើត Setter សម្រាប់គ្រប់ Field។ `setStockQuantity` ដែលមិនពិនិត្យច្បាប់អាចបើកផ្លូវឱ្យ State ខុស។

### 2.2. Validation មុន Mutation

**និយមន័យ៖** Validation ពិនិត្យតម្លៃ/ច្បាប់; Mutation ជាការកែ State។

```java
if (quantity <= 0 || quantity > stockQuantity) {
    throw new IllegalArgumentException("Invalid stock reduction.");
}
stockQuantity -= quantity;
```

**ការប្រើប្រាស់៖** បដិសេធសំណើមុនកាត់ស្តុក។ បើ throw មុន mutation ស្តុកនៅដដែល។

### 2.3. ការពារ Integer Overflow

**និយមន័យ៖** លទ្ធផលលេខគត់ដែលលើសកម្រិត int អាចវិលទៅតម្លៃខុស ដោយមិនបោះ Exception សម្រាប់ `+` ធម្មតា។

```java
if (quantity > Integer.MAX_VALUE - stockQuantity) {
    throw new IllegalArgumentException("Stock exceeds supported limit.");
}
stockQuantity += quantity;
```

**លក្ខខណ្ឌ៖** ប្រើក្រោយពិនិត្យ quantity > 0 និងរក្សា stockQuantity >= 0។ `Integer.MAX_VALUE` = 2,147,483,647។

**ចំណុចគន្លឹះ៖** private ការពារការកែដោយផ្ទាល់; validation ក្នុង Methods ការពារច្បាប់អាជីវកម្ម។

## 3. Inheritance

**និយមន័យ៖** Class កូនទទួល Members ដែលអនុញ្ញាតពី Class មេ តាមទំនាក់ទំនង **is-a**។

```java
class Vehicle {
    private final String model;

    public Vehicle(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void start() {
        System.out.println(model + " starting");
    }
}

class Car extends Vehicle {
    public Car(String model) {
        super(model);
    }
}
```

**ការប្រើប្រាស់៖** Car គឺជា Vehicle; បែងចែកមុខងាររួមដែលសមនឹងប្រភេទកូន។
**កូដមេរៀន៖** `fundamentals/inheritance/`។

### 3.1. Superclass, Subclass និង extends

**និយមន័យ៖** Vehicle ជា Superclass; Car ជា Subclass; extends ប្រកាសការទទួលមរតក។

```java
class Motorcycle extends Vehicle {
    public Motorcycle(String model) {
        super(model);
    }
}
```

**ចំណាំ៖** Class មួយ extend Class មេបានមួយ។ កុំជ្រើស Inheritance គ្រាន់តែដោយ Fields ស្រដៀងគ្នា។

### 3.2. super និង Constructor មេ

**និយមន័យ៖** `super(...)` ហៅ Constructor មេ ដើម្បីរៀបចំផ្នែក State ដែលមេគ្រប់គ្រង។

```java
public Car(String model) {
    super(model);
}
```

**ការប្រើប្រាស់៖** កំណត់ model មុនប្រើ Object កូន។ Constructors មិនត្រូវបានទទួលមរតក។

### 3.3. Inherited Methods និង private Fields

**និយមន័យ៖** កូនអាចប្រើ Methods ដែលបានទទួលមរតក; private Fields របស់មេមិនអាចចូលប្រើដោយផ្ទាល់ពីកូន។

```java
Car car = new Car("Corolla");
car.start();
System.out.println(car.getModel());
```

**ចំណុចគន្លឹះ៖** is-a ខុសពី has-a។ Car ទទួលមុខងារពី Vehicle មិនមែនទទួលមុខងារជាក់លាក់របស់ Motorcycle។

## 4. Polymorphism

**និយមន័យ៖** ប្រើប្រភេទរួមជាមួយ Objects ផ្សេងៗ ហើយ Instance Method ដែលបាន Override ត្រូវបានជ្រើសតាម Object នៅ Runtime។

```java
class Vehicle {
    public String makeSound() {
        return "Generic sound";
    }
}
class Car extends Vehicle {
    @Override
    public String makeSound() {
        return "Beep!";
    }
}
// ក្នុង main():
// Vehicle vehicle = new Car();
// System.out.println(vehicle.makeSound()); // Beep!
```

**ការប្រើប្រាស់៖** ប្រើ operation រួមសម្រាប់ payment/notification implementations ផ្សេងៗ។
**កូដមេរៀន៖** `fundamentals/polymorphism/`។

### 4.1. Overriding និង @Override

**និយមន័យ៖** កូនផ្ដល់ការអនុវត្ត Instance Method ដែលមាន signature ត្រូវគ្នាជាមួយមេ។ Annotation ជួយ Compiler ពិនិត្យ។

```java
@Override
public String makeSound() {
    return "Beep!";
}
```

**ចំណាំ៖** មិនអាចបន្ថយ access visibility។ final methods មិនអាច Override; private methods មិនត្រូវបាន Override; static methods ប្រើ hiding។

### 4.2. Upcasting និង Reference/Object Types

**និយមន័យ៖** Upcasting យោងទៅ Object កូនតាមប្រភេទមេ។ Reference type កំណត់ Method ដែល Compiler អនុញ្ញាតឱ្យហៅ។

```java
Vehicle vehicle = new Car();
String sound = vehicle.makeSound();
```

**ពន្យល់៖** Reference type គឺ Vehicle; Object type គឺ Car។ ការជ្រើស Override ប្រើ Car នៅ Runtime។

### 4.3. instanceof និងមុខងារជាក់លាក់

**និយមន័យ៖** instanceof ពិនិត្យថា Object អាចប្រើជាប្រភេទដែលស្នើបានឬអត់។

```java
// ប្រើ Car ក្នុងមេរៀន Project ដែលមាន openTrunk():
if (vehicle instanceof Car car) {
    car.openTrunk();
}
```

**ចំណាំ៖** null ផ្ដល់ false។ ការហៅ Method រួមដែល Override មិនត្រូវការ instanceof។

### 4.4. Overloading ខុសពី Overriding

**និយមន័យ៖** Overloading មានឈ្មោះ Method ដូចគ្នា តែ Parameters ខុស; Compiler ជ្រើស signature។ Overriding ផ្លាស់ប្ដូរការអនុវត្ត Method មេ។

```java
void print(String text) { }
void print(int number) { }
```

**ចំណុចគន្លឹះ៖** Runtime dispatch អនុវត្តចំពោះ overridable instance methods មិនមែន Fields ឬ static methods។

## 5. Abstraction

**និយមន័យ៖** ផ្ដល់មុខងារចាំបាច់ឱ្យអ្នកហៅប្រើ ដោយមិនតម្រូវឱ្យដឹងព័ត៌មានលម្អិតនៃការអនុវត្ត។

```java
abstract class ShippingService {
    public final long quoteCents(int grams) {
        if (grams <= 0) {
            throw new IllegalArgumentException("Weight must be positive.");
        }
        return calculateFeeCents(grams);
    }

    protected abstract long calculateFeeCents(int grams);
}
class StandardShipping extends ShippingService {
    @Override
    protected long calculateFeeCents(int grams) {
        return 200L + 100L * ((grams + 999L) / 1000);
    }
}
```

**ការប្រើប្រាស់៖** Checkout ស្នើ quote ដោយមិនដឹងរូបមន្ត; 1500g គិតជា 2kg → 400 cents។ តម្លៃសន្មតសម្រាប់មេរៀន។
**កូដមេរៀន៖** `fundamentals/abstraction/` មានការពិនិត្យលទ្ធផល និង Express implementation ផង។

### 5.1. Abstract Class និង Concrete Class

**និយមន័យ៖** Abstract Class មិនអាចបង្កើត Instance ដោយផ្ទាល់។ Concrete Class មាន implementation គ្រប់គ្រាន់ និងអាចបង្កើត Instance។

```java
ShippingService shipping = new StandardShipping();
// new ShippingService(); // Compile error
```

### 5.2. Abstract Method

**និយមន័យ៖** Method គ្មាន Body ដែលទុកឱ្យ Concrete Subclass ផ្ដល់ការអនុវត្ត។

```java
protected abstract long calculateFeeCents(int grams);
```

**ចំណាំ៖** Abstract Class អាចមាន Fields, Constructor និង Methods ដែលមាន Body ផងដែរ។

### 5.3. protected, final និង Workflow រួម

**និយមន័យ៖** protected អនុញ្ញាត same-package និង subclass access តាមច្បាប់ Java។ final Method មិនអាច Override។

```java
public final long quoteCents(int grams) {
    if (grams <= 0) throw new IllegalArgumentException("Invalid weight");
    return calculateFeeCents(grams);
}
```

**ការប្រើប្រាស់៖** កូនផ្ដល់រូបមន្ត ប៉ុន្តែមិនរំលង validation ក្នុង public operation។ រចនានេះជាគំរូ Template Method ដែលនឹងរៀនលម្អិតពេល Design Patterns។

**ចំណុចគន្លឹះ៖** Abstraction ជាគំនិត; abstract class និង interface ជាឧបករណ៍។ ប្រើ Abstract Class ពេលមាន State/workflow រួមដែលសមហេតុផល។

## 6. Interface

**និយមន័យ៖** កិច្ចសន្យាដែលកំណត់មុខងាររួមសម្រាប់ Classes អនុវត្ត។

```java
interface NotificationService {
    void send(String recipient, String message);
}
class EmailNotification implements NotificationService {
    @Override
    public void send(String recipient, String message) {
        System.out.println("EMAIL DEMO: " + message);
    }
}
```

**ការប្រើប្រាស់៖** Email/SMS ផ្ដល់ operation send ដូចគ្នា ប៉ុន្តែរបៀបផ្ញើផ្សេង។ ឧទាហរណ៍មេរៀនគ្រាន់តែ Console មិនផ្ញើពិត។
**កូដមេរៀន៖** `fundamentals/interfaces/`។

### 6.1. implements និង public Methods

**និយមន័យ៖** implements បញ្ជាក់ថា Class គោរពកិច្ចសន្យា។ Method declaration គ្មាន Body ក្នុង Interface ខាងលើជា public abstract។

```java
@Override
public void send(String recipient, String message) {
    System.out.println(message);
}
```

**ចំណាំ៖** Concrete Class ត្រូវមាន implementation; មិនអាចកាត់ public ចេញក្នុង implementation ខាងលើ។ Class អាច implement Interfaces ច្រើន។

### 6.2. Interface Reference

**និយមន័យ៖** Variable ប្រើ Interface type ដើម្បីយោងទៅ implementation ដែលគោរពកិច្ចសន្យា។

```java
NotificationService notifications = new EmailNotification();
notifications.send("student@example.com", "Order confirmed");
```

**ការប្រើប្រាស់៖** ប្ដូរ implementation ដោយកូដអ្នកហៅបន្តប្រើកិច្ចសន្យាដដែល។

### 6.3. Interface ខុសពី Abstract Class

**និយមន័យ៖** Interface គ្មាន Constructor/instance fields; Abstract Class អាចមាន។ Interface អាចមាន default/static/private methods ដែលមាន Body និង constants។

```java
interface NamedChannel {
    default String channelName() {
        return "Notification";
    }
}
```

**ចំណុចគន្លឹះ៖** ជ្រើស Interface សម្រាប់កិច្ចសន្យារួម។ មិនតម្រូវឱ្យ implementations មាន Class មេ ឬ State រួម។

## 7. Composition

**និយមន័យ៖** ផ្សំ Objects ឱ្យធ្វើការជាមួយគ្នា ដោយ Object មួយរក្សា/ប្រើ Object ផ្សេង តាមទំនាក់ទំនង **has-a**។

```java
interface PaymentService {
    boolean pay(String orderId, long cents);
}
class OrderService {
    private final PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = java.util.Objects.requireNonNull(paymentService);
    }

    public boolean placeOrder(String orderId, long cents) {
        if (cents <= 0) throw new IllegalArgumentException("Invalid total");
        return paymentService.pay(orderId, cents);
    }
}
```

**ការប្រើប្រាស់៖** OrderService ប្រើ PaymentService; Order មិនមែនជា Payment។
**កូដមេរៀន៖** `fundamentals/composition/` មានការពិនិត្យ orderId និង simulation approval/decline។

### 7.1. Delegation

**និយមន័យ៖** ប្រគល់ការងារជាក់លាក់ទៅ Object ដែលទទួលខុសត្រូវ។

```java
boolean paid = paymentService.pay(orderId, cents);
```

**ការប្រើប្រាស់៖** OrderService គ្រប់គ្រងលំហូរ; PaymentService គ្រប់គ្រងការទូទាត់។

### 7.2. Constructor Injection

**និយមន័យ៖** ទទួល Dependency ពីខាងក្រៅតាម Constructor។

```java
PaymentService payment = new SimulatedPaymentService(true);
OrderService orders = new OrderService(payment);
```

**ការប្រើប្រាស់៖** ផ្ដល់ implementation ពិត ឬ test fake ដោយមិនកែ OrderService។ នេះជា manual injection មិនត្រូវការ Spring។

### 7.3. Object Composition និង UML Composition

**និយមន័យ៖** Object composition ក្នុងកូដសំដៅការផ្សំ Objects។ UML Composition មាន whole-part ownership/lifecycle តឹងរ៉ឹងជាង។

```java
private final PaymentService paymentService;
```

**ចំណាំ៖** Field នេះមួយឯងមិនបញ្ជាក់ UML ownership ទេ ព្រោះ Dependency អាចបង្កើតពីខាងក្រៅ និងចែករំលែកបាន។

**ចំណុចគន្លឹះ៖** has-a ប្រើ field/delegation; is-a ប្រើ inheritance។ Simulation មិនទូទាត់ប្រាក់ពិត ឬរក្សាទុក Order ទេ។

## 8. Exception Handling

**និយមន័យ៖** ការឆ្លើយតបនឹង Exception ដែលរំខានលំហូរធម្មតា ដោយមិនលាក់ថាប្រតិបត្តិការបានបរាជ័យ។

```java
try {
    product.reduceStock(20);
    System.out.println("SUCCESS");
} catch (InsufficientStockException exception) {
    System.out.println(exception.getMessage());
}
```

**ការប្រើប្រាស់៖** Stock rejection, file errors និងការផ្ដល់លទ្ធផលសមស្របនៅ boundary។
**កូដមេរៀន៖** `advanced/exceptions/propagation/` និង `advanced/exceptions/complete/`។

### 8.1. throw

**និយមន័យ៖** បោះ Exception Object មួយ ហើយឈប់លំហូរធម្មតាត្រង់នោះ។

```java
if (quantity <= 0) {
    throw new IllegalArgumentException("Quantity must be positive.");
}
```

**ចំណាំ៖** បន្ទាត់បន្ទាប់តាមលំហូរធម្មតាត្រូវរំលង; throw មិន rollback State ដោយខ្លួនឯង។

### 8.2. try/catch និង Specific Handling

**និយមន័យ៖** try កំណត់ការងារ; catch ឆ្លើយតប Exception ដែលប្រភេទត្រូវគ្នា។

```java
try {
    orders.placeOrder(quantity);
} catch (InsufficientStockException exception) {
    System.out.println("Not enough stock");
} catch (IllegalArgumentException exception) {
    System.out.println("Invalid input");
}
```

**ចំណាំ៖** បើ catch ប្រភេទមេ/កូន ដាក់កូនមុនមេ។ កូដក្រោយប្លុកបន្តបានបើ handlers បញ្ចប់តាមធម្មតា; មិនត្រឡប់ទៅចំណុច throw ទេ។

### 8.3. Exception Propagation

**និយមន័យ៖** Exception បន្តតាមអ្នកហៅ Methods រហូតមាន handler ដែលត្រូវគ្នា។

```java
void placeOrder(int quantity) {
    product.reduceStock(quantity); // Exception អាចបន្តទៅអ្នកហៅ placeOrder
    System.out.println("Confirmed");
}
```

**លំហូរ៖** Product បោះ → OrderService មិនចាប់ → caller ចាប់; Confirmed ត្រូវរំលង។ បើមិនមាន handler, Thread នោះអាចបញ្ចប់ដោយ uncaught exception។

### 8.4. Checked Exceptions និង throws

**និយមន័យ៖** Compiler តម្រូវឱ្យ catch ឬ declare throws សម្រាប់ Checked Exception ដែលអាចបន្តចេញ។ Exception កើតនៅ Runtime មិនមែន Compile។

```java
int readQuantity(java.nio.file.Path file) throws java.io.IOException {
    String text = java.nio.file.Files.readString(file);
    return Integer.parseInt(text.trim());
}
```

**ការប្រើប្រាស់៖** File I/O ប្រើ IOException។ throws ប្រកាសការបញ្ជូនបន្ត មិនចាប់ ឬបោះ Exception ដោយខ្លួនឯង។

### 8.5. Unchecked Exceptions

**និយមន័យ៖** Compiler មិនបង្ខំ catch/throws; រួមមាន RuntimeException និងកូន ព្រមទាំង Error និងកូន។

```java
int quantity = Integer.parseInt("abc"); // NumberFormatException
```

**ចំណាំ៖** NumberFormatException ជាកូន IllegalArgumentException។ កុំប្រើ Error សម្រាប់ business failures ធម្មតា។

### 8.6. Custom Exceptions

**និយមន័យ៖** បង្កើត Exception type ដែលបង្ហាញបញ្ហាជាក់លាក់ក្នុងប្រព័ន្ធ។

```java
class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(int requested, int available) {
        super("Requested " + requested + ", available " + available);
    }
}
```

**ការប្រើប្រាស់៖** Quantity -5 → IllegalArgumentException; quantity 20 នៅស្តុក 10 → InsufficientStockException។ extends Exception ដោយផ្ទាល់នឹងជា Checked; extends RuntimeException ជា Unchecked។

### 8.7. finally

**និយមន័យ៖** ប្លុកដែលជាទូទៅដំណើរការពេលចាកចេញពី try/catch ដើម្បី cleanup ឬកត់ត្រាការបញ្ចប់។

```java
try {
    imports.importOrder(file);
} finally {
    System.out.println("Attempt finished");
}
```

**ចំណាំ៖** Finished មិនមានន័យថា Success។ កុំ return ក្នុង finally ព្រោះអាចលាក់លទ្ធផល/Exception។ មិនធានាក្នុង process kill ឬ JVM termination។

### 8.8. try-with-resources និង AutoCloseable

**និយមន័យ៖** បិទ resource ដែល implements AutoCloseable ដោយហៅ close() ស្វ័យប្រវត្តិ។

```java
try (java.io.BufferedReader reader = java.nio.file.Files.newBufferedReader(file)) {
    String line = reader.readLine();
    System.out.println(line);
}
```

**ការប្រើប្រាស់៖** Reader ត្រូវបិទទោះ read/parse បរាជ័យ។ IOException នៅតែត្រូវ catch ឬ declare throws។ Resource initialization ដែលបរាជ័យមិនបង្កើត resource សម្រាប់ close ទេ; resources មុនដែលបើកបាននៅតែត្រូវបិទ។

### 8.9. Stack Trace

**និយមន័យ៖** បញ្ជីទីតាំងហៅ Methods ជួយរកកន្លែងបោះ Exception និងផ្លូវដែលនាំទៅបញ្ហា។

```java
exception.printStackTrace(); // teaching / local diagnosis
```

**ការប្រើប្រាស់៖** អានប្រភេទ/message រួច `at ...File.java:line` និង `Caused by`។ Production ប្រើ logger និងកុំបង្ហាញ internal trace ទៅ API users។

### 8.10. Cause និង Exception Wrapping

**និយមន័យ៖** Cause ជាបញ្ហាដើម; wrapping បន្ថែម context ដោយរក្សាបញ្ហាដើមជាប់ Exception ថ្មី។

```java
catch (java.io.IOException cause) {
    throw new OrderImportException("Cannot import order", cause);
}
```

**ចំណាំ៖** Constructor នៃ OrderImportException ត្រូវហៅ `super(message, cause)`។ អានមូលហេតុតាម `exception.getCause()`។

### 8.11. Reverse Close Order និង Suppressed Exceptions

**និយមន័យ៖** Resources បិទបញ្ច្រាសពីការបើក។ បើ body និង close សុទ្ធតែបរាជ័យ body exception នៅជា primary ហើយ close failures ត្រូវបានរក្សាជា suppressed។

```java
for (Throwable extra : exception.getSuppressed()) {
    System.out.println(extra.getMessage());
}
```

**ឧទាហរណ៍លំហូរ៖** open first → open second → body fails → close second → close first។ បើ body ជោគជ័យ តែ close បរាជ័យ close exception ក៏អាចបន្តចេញបាន។

### 8.12. Real-world Handling និង Rollback

**និយមន័យ៖** ចាប់នៅកន្លែងអាចឆ្លើយតប ឬបន្ថែម context; rollback ជាការលុបចោលការកែប្រែតាមយន្តការដាច់ដោយឡែក។

```java
if (quantity > stockQuantity) {
    throw new InsufficientStockException(quantity, stockQuantity);
}
stockQuantity -= quantity;
```

**ចំណុចគន្លឹះ៖** Validation មុន mutation រក្សាស្តុកពេលបដិសេធ។ កុំ catch ហើយលាក់បញ្ហា; កុំ retry input error ដោយគ្មានការកែ input។ Database rollback និង Spring handlers នឹងរៀននៅផ្នែកបន្ទាប់តាមផែនការ។

## 9. Generics

**និយមន័យ៖** ប្រើប្រភេទទិន្នន័យជាប៉ារ៉ាម៉ែត្ររបស់ Class, Interface ឬ Method ដើម្បីប្រើកូដឡើងវិញជាមួយ Type Safety។

```java
class Box<T> {
    private T value;
    public void setValue(T value) { this.value = value; }
    public T getValue() { return value; }
}
```

**ការប្រើប្រាស់៖** Typed collections, API responses, validators និង utility methods។
**កូដមេរៀន៖** `advanced/generics/`។ ផ្ទៀងផ្ទាត់ពី learning៖ `python3 scripts/check-generics.py`។

### 9.1. Type Safety

**និយមន័យ៖** Compiler ជួយបដិសេធការប្រើប្រភេទមិនត្រឹមត្រូវ មុន Runtime។

```java
Box<Integer> box = new Box<>();
box.setValue(10);
// box.setValue("Hello"); // Compile error
```

**ចំណាំ៖** មិនធានាតម្លៃវិជ្ជមាន មិន null ឬ runtime operations ទាំងអស់ជោគជ័យទេ។

### 9.2. Type Parameter និង Type Argument

**និយមន័យ៖** T ក្នុងការប្រកាសជា Type Parameter; Integer ពេលប្រើជា Type Argument។

```java
// declaration: class Box<T> { ... }
Box<Integer> quantity = new Box<>();
```

**ចំណាំ៖** T/E/K/V ជាឈ្មោះនិយម មិនមែន Keywords។

### 9.3. Generic Classes និង Nested Type Arguments

**និយមន័យ៖** Class ប្រកាសប្រភេទអថេរដើម្បីប្រើទិន្នន័យផ្សេងៗក្នុងរចនាសម្ព័ន្ធរួម។

```java
class ApiResponse<T> {
    private final T data;
    public ApiResponse(T data) { this.data = data; }
    public T getData() { return data; }
}
// ApiResponse<List<Product>> response = new ApiResponse<>(products);
```

**ការប្រើប្រាស់៖** Response សម្រាប់ Product មួយ ឬ List<Product> ដោយមិនចាំបាច់ Cast getData()។ Class ពេញក្នុង Project មាន message ផង។

### 9.4. Multiple Type Parameters

**និយមន័យ៖** Generic type មួយប្រកាស Type Parameters ច្រើន ដូចជា Key និង Value។

```java
class Pair<K, V> {
    final K key;
    final V value;
    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
}
// Pair<String, Integer> stock = new Pair<>("Coffee", 10);
```

**ការប្រើប្រាស់៖** ភ្ជាប់ឈ្មោះ/លេខសម្គាល់ជាមួយតម្លៃ; Map<K,V> នឹងរៀនលម្អិតក្នុង Collections។

### 9.5. Generic Interfaces

**និយមន័យ៖** Interface កំណត់កិច្ចសន្យាដែលប្រើ Type Parameter។

```java
interface Validator<T> {
    boolean isValid(T value);
}
class ProductNameValidator implements Validator<String> {
    public boolean isValid(String value) {
        return value != null && !value.isBlank();
    }
}
```

**ការប្រើប្រាស់៖** Validators/Converters ដែលកំណត់ Input Type ច្បាស់។

### 9.6. Generic Methods

**និយមន័យ៖** Method ប្រកាស Type Parameter ផ្ទាល់ខ្លួនមុន Return Type; Class មិនចាំបាច់ជា Generic។

```java
public static <T> T valueOrDefault(T value, T fallback) {
    return value != null ? value : fallback;
}
```

**លទ្ធផល៖** valueOrDefault(null, 0) → 0; ទាំងពីរ null → null។ មិនជំនួស blank String ឬលេខអវិជ្ជមាន។

### 9.7. Diamond និង Type Inference

**និយមន័យ៖** Compiler សន្និដ្ឋាន Type Arguments ពីបរិបទ; Diamond <> ប្រើពេលបង្កើត Object។

```java
Box<String> name = new Box<>();
Integer stock = GenericUtils.valueOrDefault(null, 0);
String fallback = GenericUtils.<String>valueOrDefault(null, "Unknown");
```

**ចំណាំ៖** អាចបញ្ជាក់ Method Type Argument ដោយដៃ។ Arguments ខុស runtime classes អាចត្រូវ inference ជាប្រភេទរួម មិនចាំបាច់មាន Class ដូចគ្នា។

### 9.8. Wrapper Classes និង Autoboxing

**និយមន័យ៖** Wrapper ជា Reference Type សម្រាប់ primitive; Autoboxing បម្លែង primitive ទៅ Wrapper ស្វ័យប្រវត្តិ។

```java
Box<Integer> box = new Box<>();
box.setValue(10); // int -> Integer
// Box<int> invalid; // Compile error
```

**ចំណាំ៖** Type Argument ត្រូវជាប្រភេទ Reference; unbox Integer ដែល null អាចបោះ NullPointerException។

### 9.9. Bounded Type Parameters

**និយមន័យ៖** កំណត់ Upper Bound ដើម្បីឱ្យ T មានមុខងារចាំបាច់។

```java
public static <T extends Number> double toDouble(T value) {
    return value.doubleValue();
}
```

**ការប្រើប្រាស់៖** ទទួល Integer/Double; មិនទទួល String។ Bound មិនបដិសេធ null; double conversion អាចបាត់ precision មិនសមសម្រាប់គណនាប្រាក់ដោយផ្ទាល់។

### 9.10. Interface Bounds និង Comparable

**និយមន័យ៖** Type Parameter ប្រើ extends សូម្បី Bound ជា Interface។ Comparable ផ្ដល់ compareTo សម្រាប់ប្រៀបធៀប។

```java
public static <T extends Comparable<T>> T max(T a, T b) {
    return a.compareTo(b) >= 0 ? a : b;
}
```

**លទ្ធផល៖** max(10, 20) → 20។ compareTo អវិជ្ជមាន/សូន្យ/វិជ្ជមាន បង្ហាញតូចជាង/ស្មើ/ធំជាង។ ឧទាហរណ៍សន្មត non-null។

### 9.11. Multiple Bounds

**និយមន័យ៖** តម្រូវឱ្យ T គោរព Class/Interfaces ច្រើន។ Class Bound បើមាន ត្រូវនៅមុន Interface Bounds។

```java
public static <T extends Number & Comparable<T>> T maxNumber(T a, T b) {
    return a.compareTo(b) >= 0 ? a : b;
}
```

**ការប្រើប្រាស់៖** Numeric utilities ដែលត្រូវការប្រៀបធៀបផង។

### 9.12. Invariance

**និយមន័យ៖** ទោះ S ជាកូន T ក៏ Generic<S> មិនមែនជាកូន Generic<T> ទេ។

```java
List<Integer> quantities = new ArrayList<>();
// List<Number> numbers = quantities; // Compile error
```

**ហេតុផល៖** បើអនុញ្ញាត numbers អាចបន្ថែម Double ចូល List<Integer> ហើយបំផ្លាញ Type Safety។

### 9.13. Unbounded Wildcard <?>

**និយមន័យ៖** ប្រភេទជាក់លាក់មួយដែលមិនស្គាល់ឈ្មោះនៅទីនោះ; មិនមែន Raw Type។

```java
List<?> items = List.of("Coffee");
Object item = items.get(0);
// items.add("Tea"); // Compile error
```

**ការប្រើប្រាស់៖** printItems ដែលមិនត្រូវដឹងប្រភេទ Element។ មិនផ្ទៀងផ្ទាត់ថា Elements ជា String នៅ Runtime។

### 9.14. Upper-bounded Wildcard <? extends T>

**និយមន័យ៖** List នៃ T ឬកូនរបស់ T; អាចអានជា T។

```java
List<? extends Number> source = new ArrayList<Integer>(List.of(10));
Number value = source.get(0);
// source.add(20); // Compile error
```

**ចំណាំ៖** មិនអាច add non-null តាម Reference នេះ; list អាចជា List<Double>។ វាមិនធ្វើឱ្យ List immutable ទេ។

### 9.15. Lower-bounded Wildcard <? super T>

**និយមន័យ៖** List នៃ T ឬប្រភេទមេរបស់ T; អាចបញ្ចូល T និងកូនរបស់ T។

```java
List<? super Integer> destination = new ArrayList<Number>();
destination.add(10);
Object value = destination.get(0);
// destination.add(2.5); // Compile error
```

**ចំណាំ៖** អានធានាបានត្រឹម Object ព្រោះ actual list អាចជា List<Object> ដែលមាន String ពីមុន។

### 9.16. PECS

**និយមន័យ៖** Producer Extends, Consumer Super: ប្រភពផ្ដល់តម្លៃប្រើ extends; គោលដៅទទួលប្រើ super។

```java
public static <T> void copyItems(
        List<? extends T> source, List<? super T> destination) {
    for (T item : source) {
        destination.add(item);
    }
}
```

**ការប្រើប្រាស់៖** List<Integer> → List<Number>។ Method append References មិន deep copy; destination ត្រូវគាំទ្រ add និងប្រើ Lists ដាច់គ្នាសម្រាប់ឧទាហរណ៍នេះ។

### 9.17. Raw Types និង Unchecked Warnings

**និយមន័យ៖** Raw Type លុបការបញ្ជាក់ Type Argument ពេលប្រើ Generic Type។ Unchecked Warning ប្រាប់ថា Compiler មិនអាចធានាសុវត្ថិភាពប្រភេទ។

```java
List raw = new ArrayList();
raw.add("Coffee"); // unchecked warning
```

**ចំណាំ៖** គាំទ្រកូដចាស់; ជៀសវាងក្នុងកូដថ្មី។ កុំប្រើ @SuppressWarnings ដោយមិនយល់មូលហេតុ។

### 9.18. Heap Pollution និង ClassCastException

**និយមន័យ៖** Heap Pollution ធ្វើឱ្យ Parameterized Reference ប៉ះទិន្នន័យខុសប្រភេទ; ClassCastException កើតពេល Runtime cast មិនអាចធ្វើបាន។

```java
List<Integer> quantities = new ArrayList<>();
List raw = quantities;
raw.add("Hello"); // intentionally unsafe
Integer quantity = quantities.get(0); // ClassCastException
```

**ការប្រើប្រាស់៖** ជាឧទាហរណ៍កំហុស មិនមែនរបៀបសរសេរកូដ production។

### 9.19. Type Erasure និងដែនកំណត់

**និយមន័យ៖** Compiler បម្លែង Type Parameters ទៅ Object ឬ leftmost Bound ហើយបន្ថែម casts/bridge methods តាមចាំបាច់។

```java
boolean sameClass = new ArrayList<String>().getClass()
        .equals(new ArrayList<Integer>().getClass()); // true
```

**ឧទាហរណ៍ដែលមិនអនុញ្ញាត៖**

```java
// new T();                  // Compile error
// new T[10];                // Compile error
// value instanceof List<String> // មិនអាចពិនិត្យបែបនេះសម្រាប់ Object ទូទៅ
// void process(List<String> a) { }
// void process(List<Integer> a) { } // erasure signature clash
```

**ចំណាំ៖** new T ក៏គ្មានការធានាថា T មាន constructor សមស្រប។ Metadata ខ្លះនៅសល់សម្រាប់ Reflection; មិនមែនព័ត៌មាន Generics បាត់ទាំងអស់។ Factory/Supplier ជាជម្រើសដែលនឹងរៀននៅពេលក្រោយ។

### 9.20. Generics vs Validation

**និយមន័យ៖** Generics ពិនិត្យប្រភេទ; Validation ពិនិត្យតម្លៃ និងច្បាប់អាជីវកម្ម។

```java
Box<Integer> box = new Box<>();
box.setValue(-10); // ប្រភេទត្រឹមត្រូវ
if (box.getValue() < 0) {
    throw new IllegalArgumentException("Stock must not be negative.");
}
```

**ការប្រើប្រាស់៖** Product constructor បដិសេធស្តុកអវិជ្ជមាន ទោះវាជា Integer ត្រឹមត្រូវតាម Generics។

### 9.21. Unmodifiable Collections

**និយមន័យ៖** Collection ដែលមិនអនុញ្ញាត operations កែប្រែមួយចំនួនតាម API របស់វា។ List.of មិនអនុញ្ញាត add/remove/set។

```java
List<? super Integer> values = List.of(1, 2);
values.add(3); // Compile បាន; Runtime UnsupportedOperationException
```

**ចំណាំ៖** Type correctness មិនធានាថា operation ត្រូវគាំទ្រទេ។ Objects ក្នុង List មិនចាំបាច់ immutable។

**ចំណុចគន្លឹះ៖** ប្រើប្រភេទច្បាស់ ជៀស Raw Types; ប្រើ Bound ពេលត្រូវការមុខងាររួម; ប្រើ PECS តាមទិសទិន្នន័យ; បែងចែក Type Safety ពី Validation និង Mutability។

## 10. Collections

**និយមន័យ៖** Java Collections Framework ជាសំណុំ Interfaces, Classes និងមុខងារសម្រាប់រក្សា ស្វែងរក កែ និងរៀបចំក្រុមទិន្នន័យ។

**ស្ថានភាព៖** ចំណុច 1–5 បានពន្យល់ក្នុងឆាត។ តាមសំណើអ្នករៀន ចំណុច 6–12 បង្ហាញជានិយមន័យខ្លី និងកូដ ដោយមិនទាន់ពិនិត្យការយល់លម្អិត។
**កូដមេរៀន៖** `advanced/collections/CollectionsDemo.java`; workflow ហាងក្នុង `StoreCollectionsDemo.java`។

### 10.1. Collection, Collections និង Map

**និយមន័យ៖** Collection<E> ជា Interface មូលដ្ឋានរបស់ List/Set/Queue។ Collections ជា Utility Class។ Map<K,V> រក្សា Key–Value ហើយមិន extend Collection។

```java
List<String> names = new ArrayList<>();
Map<String, Integer> stocks = new HashMap<>();
Collections.sort(names);
```

**ការប្រើប្រាស់៖** ជ្រើសកិច្ចសន្យាតាមតម្រូវការ ហើយប្រើ implementation សមស្រប។

### 10.2. Array និង ArrayList

**និយមន័យ៖** Array មានទំហំថេរក្រោយបង្កើត; ArrayList គ្រប់គ្រងទំហំដែលអាចប្រែប្រួល។

```java
String[] array = new String[2];
List<String> list = new ArrayList<>(100);
list.add("Coffee");
System.out.println(array.length); // 2
System.out.println(list.size());  // 1, មិនមែន 100
```

**ចំណាំ៖** 100 ជា Initial Capacity មិនមែនចំនួន Elements ឬទំហំអតិបរមា។ Array ទទួល primitives បាន; Generic List ប្រើ Wrappers ដូចជា Integer។

### 10.3. List Operations និង Index

**និយមន័យ៖** List មានលំដាប់តាមទីតាំង អនុញ្ញាតស្ទួន ហើយ Index ចាប់ពី 0។

```java
List<String> items = new ArrayList<>();
items.add("Coffee");
items.add(1, "Tea");
items.set(0, "Milk");
String first = items.get(0); // Milk
items.remove("Tea");
boolean exists = items.contains("Milk");
```

**ចំណាំ៖** add(index) បន្ថែម និងរំកិល Elements; set ជំនួសដោយ size ដដែល។ get/set/remove index ត្រូវ < size; add index អាច == size។ clear លុបទាំងអស់; isEmpty ពិនិត្យភាពទទេ។

### 10.4. remove Index vs Value

**និយមន័យ៖** remove(int) លុបតាមទីតាំង; remove(Object) លុបតម្លៃស្មើគ្នាដំបូង។

```java
List<Integer> values = new ArrayList<>(List.of(10, 20, 30));
values.remove(1);                    // [10, 30]
values.remove(Integer.valueOf(10));  // [30]
```

**ការប្រើប្រាស់៖** ប្រយ័ត្នពេល List<Integer> ព្រោះ literal int ជ្រើស Index overload។

### 10.5. LinkedList

**និយមន័យ៖** រក្សា Elements ក្នុង Nodes ដែលមានតំណមុន/ក្រោយ; អនុវត្តទាំង List និង Deque។

```java
Deque<String> tasks = new LinkedList<>();
tasks.addFirst("Check payment");
tasks.addLast("Pack");
String first = tasks.removeFirst();
```

**ចំណាំ៖** ចុងទាំងពីរ O(1); get(index) O(n) ព្រោះត្រូវដើរតាម Nodes។ បញ្ចូលកណ្ដាលមិនលឿនជានិច្ច ព្រោះត្រូវរកទីតាំងជាមុន។ បើ Iterator នៅទីតាំងស្រាប់ ការបញ្ចូល/លុបត្រង់នោះអាច O(1)។ ជាទូទៅ Queue/Stack ពិចារណា ArrayDeque មុន។

### 10.6. Set និង HashSet

**និយមន័យ៖** Set មិនរក្សា Elements ស្ទួន។ HashSet ប្រើ hashCode/equals ហើយមិនធានាលំដាប់។

```java
Set<String> codes = new HashSet<>();
codes.add("A");                  // true
codes.add("B");                  // true
boolean added = codes.add("A");  // false; size = 2
```

**ចំណាំ៖** ស្ទួនមិនលុបតម្លៃចាស់។ contains/remove ពិនិត្យតាមសមភាព។ Set គ្មាន get(index)។ In-memory dedup មិនជំនួស Database Unique Constraint។

### 10.7. LinkedHashSet

**និយមន័យ៖** មិនរក្សាស្ទួន ហើយរក្សាលំដាប់បញ្ចូលដំបូង។

```java
Set<String> codes = new LinkedHashSet<>(List.of("C", "A", "C", "B"));
System.out.println(codes); // [C, A, B]
```

**ការប្រើប្រាស់៖** លុបកូដស្ទួនក្នុង input ដោយរក្សាលំដាប់ដើម។ add ធម្មតាលើតម្លៃដែលមានរួចមិនផ្លាស់ទីវា។

### 10.8. TreeSet និង NavigableSet

**និយមន័យ៖** TreeSet រៀប Elements តាម Comparable ឬ Comparator; compare == 0 ចាត់ទុកថាស្ទួន។

```java
NavigableSet<Integer> values = new TreeSet<>(List.of(30, 10, 20));
System.out.println(values);   // [10, 20, 30]
Integer lower = values.lower(20);     // 10
Integer floor = values.floor(20);     // 20
Integer ceiling = values.ceiling(25); // 30
Integer higher = values.higher(20);   // 30
```

**ចំណាំ៖** first/last បោះ NoSuchElementException ពេលទទេ; navigation methods return null បើរកមិនឃើញ។ Natural ordering មិនទទួល null។ Comparator គួរស្រប equals។

### 10.9. Map និង HashMap

**និយមន័យ៖** Map រក្សាគូ Key–Value; Key មិនស្ទួន តែ Values អាចស្ទួន។ HashMap ប្រើ Hashing មិនធានាលំដាប់។

```java
Map<String, Integer> stocks = new HashMap<>();
stocks.put("A", 10);
Integer old = stocks.put("A", 30); // old = 10
Integer current = stocks.get("A"); // 30; size = 1
```

**ចំណាំ៖** put រក្សាថ្មី Return ចាស់។ get ទទួល Key មិនមែន Index; missing return null។ containsKey បែងចែក missing ពី existing-null mapping។ getOrDefault មិនជំនួស existing null។ containsValue ជាទូទៅ O(n)។

### 10.10. LinkedHashMap និង Access Order

**និយមន័យ៖** តាមធម្មតារក្សាលំដាប់បញ្ចូល Keys; អាចបើកលំដាប់ចូលប្រើបាន។

```java
Map<String, Integer> access = new LinkedHashMap<>(16, 0.75f, true);
access.put("A", 10);
access.put("B", 20);
access.get("A"); // លំដាប់ B, A
```

**ចំណាំ៖** Constructor ធម្មតាជា insertion order; put Key ចាស់មិនផ្លាស់ទី។ លុបហើយបញ្ចូលវិញទៅចុង។ Access order ជាគ្រឹះ LRU ប៉ុន្តែមិនមាន auto-eviction ក្នុង code នេះ។

### 10.11. TreeMap និង NavigableMap

**និយមន័យ៖** រៀបតាម Keys មិនមែន Values។ compare == 0 ចាត់ទុកថាជា Key ដូចគ្នា។

```java
NavigableMap<Integer, String> schedule = new TreeMap<>();
schedule.put(100, "A");
schedule.put(300, "C");
Integer next = schedule.ceilingKey(250); // 300
```

**ការប្រើប្រាស់៖** ស្វែងរកមុន/ក្រោយតម្លៃមួយ។ មាន firstKey, lastKey, lowerKey, floorKey, ceilingKey, higherKey។ បើការងារច្រើនមានពេលដូចគ្នា ប្រើ List ជា Value ដើម្បីមិនជំនួសការងារចាស់។

### 10.12. Map Updates និង Entry Iteration

**និយមន័យ៖** putIfAbsent បញ្ចូលបើគ្មាន non-null mapping; computeIfAbsent គណនាតម្លៃបើ absent/null; merge បញ្ចូល ឬផ្សំជាមួយតម្លៃចាស់។

```java
stocks.putIfAbsent("A", 10);
stocks.computeIfAbsent("B", key -> 0);
stocks.merge("B", 5, Integer::sum);
for (Map.Entry<String, Integer> entry : stocks.entrySet()) {
    System.out.println(entry.getKey() + " -> " + entry.getValue());
}
```

**ចំណាំ៖** `key -> 0` ជា Lambda; `Integer::sum` ជា Method Reference។ នៅទីនេះប្រើជារូបមន្តខ្លីសម្រាប់គណនាតម្លៃ; នឹងរៀនលម្អិតក្នុង Modern Java។ Default Map operations មិនធានា atomicity ពេលមាន Threads ច្រើនទេ។

### 10.13. Queue និង FIFO

**និយមន័យ៖** FIFO ដំណើរការ Element ដែលចូលមុនមុន។ Queue interface ក៏មាន implementation អាទិភាពដែលមិនមែន FIFO ដែរ។

```java
Queue<String> queue = new ArrayDeque<>();
queue.offer("Order A");
queue.offer("Order B");
String head = queue.peek(); // A; មិនលុប
String next = queue.poll(); // A; លុប
```

**Methods៖** offer/poll/peek ផ្ដល់ special result false/null ក្នុងករណីដែលកិច្ចសន្យាកំណត់; add/remove/element ប្រើ Exception សម្រាប់ capacity/full ឬ empty តាម operation។ poll/peek លើ empty return null; remove/element លើ empty បោះ NoSuchElementException។ ArrayDeque មិនមាន fixed capacity ក្នុង Constructor; offer ជាទូទៅ true។

### 10.14. Deque, ArrayDeque និង Stack

**និយមន័យ៖** Deque អនុញ្ញាតបន្ថែម/យកចេញចុងទាំងពីរ។ ArrayDeque ជា implementation សម្រាប់ FIFO ឬ LIFO ដោយមិនទទួល null។

```java
Deque<String> history = new ArrayDeque<>();
history.push("Edit name");
history.push("Edit price");
String undo = history.pop(); // Edit price
history.offerLast("Task");
String tail = history.pollLast();
```

**ការប្រើប្រាស់៖** Undo history ឬ task queue ក្នុង memory។ push/pop ជា LIFO; offerLast/pollFirst ជា FIFO។ pop លើទទេបោះ Exception; pollFirst/pollLast return null។ ជាទូទៅប្រើ Deque ជំនួស legacy Stack។

### 10.15. PriorityQueue

**និយមន័យ៖** យក Element តូចបំផុតតាម Natural Ordering/Comparator មុន មិនតាមលំដាប់បញ្ចូល។

```java
Queue<Integer> priorities = new PriorityQueue<>();
priorities.offer(3);
priorities.offer(1);
priorities.offer(2);
while (!priorities.isEmpty()) {
    System.out.println(priorities.poll()); // 1, 2, 3
}
```

**ចំណាំ៖** for-each/toString មិនធានា sorted order។ Priority ties មិនធានា FIFO; ShippingTask ក្នុង Project បន្ថែម sequence ដើម្បីបំបែក ties។ កុំកែ priority field ខណៈ Object នៅក្នុង queue។ មិនអនុញ្ញាត null។

### 10.16. for-each និង Iterator

**និយមន័យ៖** for-each សម្រាប់អានងាយ; Iterator តាមដានការដើរតាម Elements និងអាចលុប current element បើ implementation គាំទ្រ។

```java
Iterator<String> iterator = codes.iterator();
while (iterator.hasNext()) {
    if (iterator.next().equals("INVALID")) {
        iterator.remove();
    }
}
```

**ចំណាំ៖** ហៅ next មុន remove; remove បានមួយដងក្នុងមួយ next។ កុំធ្វើ codes.remove ក្នុង for-each របស់ collection ធម្មតា។

### 10.17. ListIterator និង removeIf

**និយមន័យ៖** ListIterator អាចដើរទៅមុខ/ក្រោយ និង set/add/remove តាមទីតាំង។ removeIf លុប Elements ដែល Predicate ផ្ដល់ true។

```java
ListIterator<String> edits = codes.listIterator();
while (edits.hasNext()) {
    if (edits.next().equals("A")) edits.set("UPDATED-A");
}
products.removeIf(product -> product.getStock() == 0);
```

**ការប្រើប្រាស់៖** សម្អាតបញ្ជីផលិតផលអស់ស្តុក។ Lambda ក្នុង removeIf មានន័យថា «ពិនិត្យផលិតផលនីមួយៗ»។ ការលុបអាចបរាជ័យបើ collection មិនគាំទ្រ mutation។

### 10.18. ConcurrentModificationException

**និយមន័យ៖** Fail-fast iterator អាចរកឃើញការកែ structure ក្រៅ iterator ក្នុងពេល iteration។ អាចកើតសូម្បី Thread មួយ។

```java
Iterator<String> iterator = codes.iterator();
codes.add("NEW");
iterator.next(); // ArrayList ក្នុង Demo បោះ ConcurrentModificationException
```

**ចំណាំ៖** Fail-fast ជា best effort មិនមែនការធានា Thread Safety; កុំប្រើវាជា flow-control ឬ catch ហើយបន្ត iteration ខូច។

### 10.19. Comparable និង Comparator

**និយមន័យ៖** Comparable កំណត់ Natural Ordering ក្នុង Class; Comparator ជាច្បាប់ប្រៀបធៀបពីខាងក្រៅ។

```java
Comparator<Product> byPriceThenCode = Comparator.comparingLong(Product::getPriceCents)
        .thenComparing(Product::getKey);
products.sort(byPriceThenCode);
products.sort(byPriceThenCode.reversed());
```

**ការប្រើប្រាស់៖** រៀបតម្លៃ រួចបំបែក ties តាម Code។ reversed ខាងលើបញ្ច្រាសទាំង comparator chain។ List.sort/Collections.sort មាន stability សម្រាប់ elements ដែល compare ស្មើ។ ប្រើ Integer.compare/Long.compare ជំនួសការដកលេខដែលអាច overflow។

### 10.20. equals/hashCode និង Stable Keys

**និយមន័យ៖** equals កំណត់សមភាព; equal objects ត្រូវមាន hashCode ដូចគ្នា។ Hash ដូចគ្នាមិនធានាថា Objects ស្មើ។

```java
Set<ProductKey> keys = new HashSet<>();
keys.add(new ProductKey("A"));
keys.add(new ProductKey("A"));
System.out.println(keys.size()); // 1
```

**ចំណាំ៖** ProductKey ក្នុង Project ប្រើ final code សម្រាប់ equals/hashCode/compareTo ទាំងអស់។ កុំកែ field ដែលចូលរួមក្នុង equality/hash ពេល Object ជា HashMap key ឬ HashSet element ព្រោះ lookup អាចរកមិនឃើញ។ TreeSet/TreeMap ប្រើ compare == 0; Comparator តាមតម្លៃតែមួយអាចបាត់ផលិតផលដែលតម្លៃដូចគ្នា។ Product ក្នុង Demo មិន override equals; ប្រើ ProductKey សម្រាប់ identity set។

### 10.21. Copies, Views និង Unmodifiable Collections

**និយមន័យ៖** Copy មានរចនាសម្ព័ន្ធដាច់ពីដើម; backed view ចែករំលែករចនាសម្ព័ន្ធ/ទិន្នន័យ; unmodifiable មិនអនុញ្ញាតកែតាម reference នោះ។

```java
List<Product> mutableCopy = new ArrayList<>(original);
List<Product> snapshot = List.copyOf(original);
List<Product> liveView = Collections.unmodifiableList(original);
List<Product> range = original.subList(0, 1);
```

**ចំណាំ៖** Copy ទាំងនេះជា shallow: Product objects នៅតែចែករំលែក។ List.copyOf មិនប្ដូរតាម structure ដើម; unmodifiableList ជា live view។ subList កែឃើញក្នុងដើម; structural changes ក្រៅ view អាចធ្វើឱ្យការប្រើ view លែងកំណត់ច្បាស់។ Arrays.asList(array) ជា fixed-size backed view ដែល set បាន តែ add/remove មិនបាន។ Map.keySet/values/entrySet ក៏ជា views; លុបតាម view អាចលុប mapping ដើម។

### 10.22. null Policies

**និយមន័យ៖** Collection implementation នីមួយៗមានច្បាប់ null ខុសគ្នា។

```java
List<String> nullable = new ArrayList<>();
nullable.add(null); // បាន
// List.of("A", null); // NullPointerException
// List.copyOf(nullable); // NullPointerException
```

**ចំណាំ៖** ArrayList/LinkedList ទទួល null; HashSet/LinkedHashSet ទទួល null មួយ; HashMap/LinkedHashMap ទទួល null key មួយ និង null values។ Natural-order TreeSet/TreeMap មិនទទួល null element/key (TreeMap អាចមាន null values)។ Comparator ដែលគាំទ្រ null អាចផ្លាស់ប្ដូរច្បាប់ក្នុង Tree structures។ ArrayDeque/PriorityQueue មិនទទួល null; ConcurrentHashMap មិនទទួល null key/value; factory List.of/Set.of/Map.of មិនទទួល null។ កុំ unbox missing Integer ពី Map ដោយគ្មានការពិនិត្យ។

### 10.23. Performance និងការជ្រើសរើស

**និយមន័យ៖** Big-O ពិពណ៌នាកំណើនការងារតាមទំហំ input មិនមែនពេលវេលាពិតជាវិនាទី។

| តម្រូវការ | ជម្រើសទូទៅ | ចំណាយសំខាន់ |
|---|---|---|
| អានតាម Index | ArrayList | get O(1), add ចុង amortized O(1), កែ structure កណ្ដាល O(n) |
| បន្ថែម/លុបចុងទាំងពីរ | ArrayDeque | ជាទូទៅ amortized O(1) |
| ពិនិត្យ unique/membership | HashSet | expected O(1) ពេល hashing ល្អ |
| Unique តាម insertion order | LinkedHashSet | expected O(1), Memory បន្ថែម |
| Lookup តាម Key | HashMap | expected O(1) ពេល hashing ល្អ |
| Map តាម insertion/access order | LinkedHashMap | expected O(1), Memory បន្ថែម |
| Sorted/range lookup | TreeSet/TreeMap | add/get/contains/remove O(log n) តាម API |
| យកអាទិភាពមុន | PriorityQueue | offer/poll O(log n), peek O(1) |

**Syntax / ឧទាហរណ៍៖**

```java
Map<ProductKey, Product> lookup = new HashMap<>();
List<Product> display = new ArrayList<>();
Queue<String> pending = new ArrayDeque<>();
```

**ចំណាំ៖** កុំវាស់ល្បឿនតាម Demo តូច។ គិត access pattern, Memory, ordering និង thread ownership មុនជ្រើស។

### 10.24. Thread Safety ជាមូលដ្ឋាន

**និយមន័យ៖** Collections ធម្មតាមិនធានាសុវត្ថិភាពសម្រាប់ការកែពី Threads ច្រើន។ Concurrent implementation ឬ locking ត្រូវជ្រើសតាម operation។

```java
Map<String, Integer> counts = new ConcurrentHashMap<>();
counts.merge("P001", 1, Integer::sum); // Atomic update សម្រាប់ Key នេះ
```

**ចំណាំ៖** get រួច put ដាច់ពីគ្នាមិនក្លាយជា atomic workflow ទេ។ ConcurrentHashMap មិនធ្វើឱ្យ Product objects ឬ multi-key business transactions thread-safe។ synchronizedList ធ្វើ synchronized individual methods; ពេល iterate ត្រូវ lock wrapper ដដែល។ Concurrency នឹងរៀនលម្អិតនៅដំណាក់កាល JVM/Threads។

### 10.25. Project Workflow និងដែនកំណត់

**និយមន័យ៖** ផ្សំ Collections នីមួយៗតាមទំនួលខុសត្រូវរបស់វា ជំនួសការប្រើ structure មួយសម្រាប់គ្រប់ការងារ។

```java
Product coffee = catalog.find(new ProductKey("P001"));
coffee.reserve(2);
Queue<String> tasks = new ArrayDeque<>();
tasks.offer("Pack 2 Coffee"); // បន្ថែមក្រោយ reservation ជោគជ័យ
```

**លំហូរ៖** Catalog Map ស្វែងរក/បដិសេធ Code ស្ទួន → List រក្សាការជ្រើសទំនិញ → LinkedHashSet បង្ហាញ Codes មិនស្ទួន → filter/sort copy → reserve stock → FIFO task។
**ចំណាំ៖** List cart codes ស្ទួនអាចមានន័យថាជ្រើសផលិតផលច្រើនដង មិនត្រូវលុបស្ទួនដើម្បីគណនាចំនួនទិញដោយគ្មានច្បាប់។ Demo មិនមាន database, payment, durable queue, transaction ឬ thread-safe inventory។

**ចំណុចគន្លឹះ៖** List រក្សាលំដាប់/ស្ទួន; Set រក្សា uniqueness; Map lookup តាម Key; Queue/Deque គ្រប់គ្រងការយកការងារ។ រក្សា keys ឱ្យ stable, លុបដោយ iterator/removeIf, បែងចែក copies ពី views និង unmodifiable ពី deep immutability។

## 11. Lambda Expressions

**និយមន័យ៖** Lambda ជាការអនុវត្តខ្លីសម្រាប់ Functional Interface ដែលផ្ដល់ទៅ Method/Variable ជា Logic។
**កូដ៖** `modern/LambdaDemo.java`។

### 11.1. Parameters និង Body

**និយមន័យ៖** `->` បំបែក Parameters ពី Body; អាចគ្មាន មួយ ឬច្រើន Parameters។

```java
Supplier<String> greeting = () -> "Hello";
Predicate<Integer> positive = n -> n > 0;
BinaryOperator<Integer> sum = (a, b) -> a + b;
```

**ចំណាំ៖** Parameter មួយ inferred type អាចមិនដាក់ parentheses; បើសរសេរប្រភេទ ត្រូវដាក់ `(Integer n)`។

### 11.2. Expression vs Block និង Target Type

**និយមន័យ៖** Expression Body ផ្ដល់តម្លៃដោយផ្ទាល់; Block ដែលត្រូវផ្ដល់តម្លៃត្រូវមាន return តាមផ្លូវដែលបញ្ចប់ធម្មតា។

```java
Predicate<Integer> positive = n -> { return n > 0; };
Consumer<String> print = text -> System.out.println(text);
// var f = n -> n; // Compile error: គ្មាន target type
```

**ចំណាំ៖** Predicate Return boolean មិនមែន Integer។ Consumer Return void។

### 11.3. Variable Capture និង Effectively Final

**និយមន័យ៖** Lambda ប្រើ Local Variable ខាងក្រៅដែលជា final ឬមិនត្រូវបាន reassign ក្រោយ initialize។

```java
int minimum = 5;
Predicate<Integer> enough = stock -> stock >= minimum;
// minimum = 10; // ធ្វើឱ្យ capture ខាងលើ Compile មិនបាន
```

**ចំណាំ៖** Final Reference មិនមានន័យថា Object Immutable។ ការកែ List ដែល Capture ជា Side Effect និងមិន Thread-safe ដោយស្វ័យប្រវត្តិ។

### 11.4. Lambda ជាមួយ Collections

**និយមន័យ៖** Lambda ផ្ដល់ Logic; Collection Method សម្រេចថា Logic នោះប្រើធ្វើអ្វី។

```java
names.forEach(name -> System.out.println(name));
names.removeIf(name -> name.isBlank());
codes.replaceAll(code -> code.trim().toUpperCase(Locale.ROOT));
prices.sort((a, b) -> Integer.compare(a, b));
```

**ចំណុចគន្លឹះ៖** removeIf true → លុប; filter true → រក្សាក្នុងលទ្ធផល។ កុំកែ structure ដើមក្នុង forEach។ Logic វែងគួរដកទៅ Method មានឈ្មោះច្បាស់។

## 12. Functional Interfaces និង Method References

**និយមន័យ៖** Interface ដែលមាន Abstract Method មួយតាមច្បាប់ Java; Lambda ឬ Method Reference ផ្ដល់ការអនុវត្ត។
**កូដ៖** `modern/FunctionalInterfacesDemo.java`។

### 12.1. Custom Functional Interface

**និយមន័យ៖** កិច្ចសន្យាផ្ទាល់ខ្លួន; Annotation ជួយ Compiler ពិនិត្យ តែមិនចាំបាច់សម្រាប់ Lambda។

```java
@FunctionalInterface
interface DiscountPolicy { long apply(long cents); }
DiscountPolicy policy = amount -> amount;
```

**ចំណាំ៖** default/static methods មាន Body មិនរាប់ជា Abstract Methods; public Object method signatures ក៏មិនរាប់តាមច្បាប់នេះ។

### 12.2. Predicate និង Short-circuit

**និយមន័យ៖** ទទួល T → boolean តាម test; ផ្សំដោយ and/or/negate។

```java
Predicate<String> notNull = value -> value != null;
Predicate<String> valid = notNull.and(value -> !value.isBlank());
boolean accepted = valid.test(null); // false
```

**ចំណាំ៖** and ទី១ false រំលងទី២; or ទី១ true រំលងទី២។ negate បញ្ច្រាស boolean។ Predicate មិនបោះ validation error ដោយស្វ័យប្រវត្តិ។

### 12.3. Function និង Composition

**និយមន័យ៖** Function<T,R> ទទួល T → R តាម apply។

```java
Function<String, String> trim = String::trim;
Function<String, Integer> length = String::length;
int a = trim.andThen(length).apply(" Tea "); // 3
int b = length.compose(trim).apply(" Tea "); // 3
Function<String, String> same = Function.identity();
```

**ចំណាំ៖** andThen: current → next; compose: before → current។ ប្រើ Product → DTO ឬ Stream.map។

### 12.4. Consumer

**និយមន័យ៖** ទទួល T → void តាម accept សម្រាប់សកម្មភាព។

```java
Consumer<String> log = System.out::println;
log.andThen(value -> System.out.println("Audit: " + value)).accept("Created");
```

**ចំណាំ៖** Input ដដែលទៅទាំងពីរ; ទី១បោះ Exception → ទី២មិនដំណើរការ។

### 12.5. Supplier

**និយមន័យ៖** គ្មាន Input → T តាម get; អាច defer ការគណនាទៅពេលត្រូវការ។

```java
Supplier<List<String>> create = ArrayList::new;
List<String> names = create.get();
```

**ចំណាំ៖** មិនធានា fresh Object ឬ Cache; មិន Async។ Body ដំណើរការពេល get ត្រូវហៅ។

### 12.6. UnaryOperator និង BinaryOperator

**និយមន័យ៖** UnaryOperator<T>: T → T; BinaryOperator<T>: T,T → T តាម apply។

```java
UnaryOperator<String> normalize = s -> s.trim().toUpperCase(Locale.ROOT);
BinaryOperator<Integer> sum = Math::addExact;
int quantity = sum.apply(10, 5); // 15
```

**ការប្រើប្រាស់៖** replaceAll, Map.merge និង Stream.reduce។ addExact បោះ Exception ពេល overflow។

### 12.7. Bi-Interfaces និង Primitive Variants

**និយមន័យ៖** BiPredicate/BiFunction/BiConsumer ទទួល Parameters ពីរ; Primitive variants កាត់បន្ថយ boxing។

```java
BiPredicate<Integer, Integer> enough = (stock, requested) -> requested > 0 && stock >= requested;
BiFunction<String, Integer, String> label = (code, stock) -> code + ":" + stock;
BiConsumer<String, Integer> display = (code, stock) -> System.out.println(label.apply(code, stock));
IntPredicate positive = n -> n > 0;
ToIntFunction<String> length = String::length;
```

### 12.8. Method References ទាំង៤

**និយមន័យ៖** យោង Method/Constructor ដែលមានស្រាប់ ដោយ signature ត្រូវនឹង Functional Interface។

```java
Function<String, Integer> parse = Integer::parseInt; // static
Consumer<String> print = System.out::println;       // existing object
Function<String, Integer> length = String::length;  // input becomes receiver
Supplier<List<String>> create = ArrayList::new;     // constructor
String text = "Coffee";
Supplier<Integer> bound = text::length;             // existing text; no input
```

**ចំណាំ៖** មិនដាក់ `()` ក្រោយ Method Reference។ String::length ទទួល String; text::length ប្រើ text ដែលមានស្រាប់។

### 12.9. Exceptions, Null និង Side Effects

**និយមន័យ៖** Functional Interface កំណត់កិច្ចសន្យា មិនធានា Null Safety, Pure Function ឬ Thread Safety។

```java
@FunctionalInterface
interface CheckedLoader<T> { T load() throws java.io.IOException; }
```

**ចំណាំ៖** Function.apply មិន declare checked IOException; Lambda ត្រូវដោះស្រាយ ឬប្រើ custom checked contract។ កុំ catch ហើយលាក់កំហុស។
**ចំណុចគន្លឹះ៖** ជ្រើសតាម Input/Output; ប្រើ composition ឱ្យច្បាស់; Method Reference ជា syntax ខ្លី មិនមែនការអនុវត្តមានសុវត្ថិភាពបន្ថែម។

## 13. Stream API

**និយមន័យ៖** Pipeline ដំណើរការលើ Elements ពី Source មិនមែនជាកន្លែងផ្ទុកទិន្នន័យ។
**កូដ៖** `modern/StreamDemo.java`។

### 13.1. Source, Intermediate និង Terminal

**និយមន័យ៖** Source ផ្ដល់ Elements; Intermediate Return Stream; Terminal យកលទ្ធផល និងជំរុញការងារដែលចាំបាច់។

```java
List<Integer> result = List.of(0, 5, 10).stream()
        .filter(n -> n > 0).map(n -> n * 2).toList(); // [10, 20]
```

**Sources៖** collection.stream(), Stream.of(), Stream.empty(), Arrays.stream(array)។

### 13.2. filter និង map

**និយមន័យ៖** filter ប្រើ Predicate រក្សា true; map ប្រើ Function បម្លែង Element មួយទៅលទ្ធផលមួយ។

```java
List<String> names = products.stream().filter(p -> p.stock() > 0)
        .map(ProductSummary::name).toList();
```

**ចំណាំ៖** Pipeline នេះមិនកែបញ្ជីដើម។

### 13.3. flatMap

**និយមន័យ៖** បម្លែង Element ទៅ Stream ហើយបញ្ចូល Streams ខាងក្នុងជាលំដាប់តែមួយ។

```java
List<String> all = List.of(List.of("Coffee", "Tea"), List.of("Milk"))
        .stream().flatMap(List::stream).toList();
```

**ចំណាំ៖** map(List::stream) Return Stream<Stream<String>>; flatMap Return Stream<String>។

### 13.4. distinct, sorted, skip និង limit

**និយមន័យ៖** ដកស្ទួន រៀបលំដាប់ រំលង និងកំណត់ចំនួន។ លំដាប់ Operations ប៉ះពាល់លទ្ធផល។

```java
List<String> top = products.stream().filter(p -> p.stock() > 0)
        .sorted(Comparator.comparingLong(ProductSummary::priceCents).thenComparing(ProductSummary::code))
        .limit(2).map(ProductSummary::name).toList(); // Tea, Milk
```

**ចំណាំ៖** distinct អាស្រ័យលើ equality។ Sorting អាច buffer Elements; DB filtering/pagination គួរធ្វើនៅ DB ពេលសមស្រប។

### 13.5. Matching, Counting និង Finding

**និយមន័យ៖** anyMatch/allMatch/noneMatch ពិនិត្យលក្ខខណ្ឌ; findFirst/findAny/min/max Return Optional; count Return long។

```java
boolean any = products.stream().anyMatch(p -> p.stock() == 0);
Optional<ProductSummary> first = products.stream().findFirst();
long count = products.stream().count();
```

**ចំណាំ៖** Empty stream: any=false, all=true, none=true។ findFirst គោរព encounter order បើមាន; findAny មិនធានាទី១។

### 13.6. Collectors និង Mutability

**និយមន័យ៖** collect ប្រមូលតាម Collector; អាចកំណត់ Container ឬបង្កើតអត្ថបទ។

```java
List<String> mutable = products.stream().map(ProductSummary::name)
        .collect(Collectors.toCollection(ArrayList::new));
String joined = products.stream().map(ProductSummary::name).collect(Collectors.joining(", "));
```

**ចំណាំ៖** Stream.toList មិនអនុញ្ញាត mutation។ Collectors.toList មិនធានា implementation/mutability។ toSet មិនធានាលំដាប់; toCollection(LinkedHashSet::new) រក្សាលំដាប់ជួប។

### 13.7. toMap, groupingBy និង partitioningBy

**និយមន័យ៖** toMap បង្កើត lookup; groupingBy បែងចែកតាម Key; partitioningBy បែងជា true/false។

```java
Map<String, ProductSummary> lookup = products.stream()
        .collect(Collectors.toMap(ProductSummary::code, Function.identity()));
Map<String, Long> counts = products.stream().collect(
        Collectors.groupingBy(ProductSummary::category, Collectors.counting()));
Map<Boolean, List<ProductSummary>> groups = products.stream()
        .collect(Collectors.partitioningBy(p -> p.stock() > 0));
```

**ចំណាំ៖** toMap ទម្រង់ពីរ parameters បោះ IllegalStateException ពេល Key ស្ទួន; merge function ត្រូវមានច្បាប់អាជីវកម្មច្បាស់។

### 13.8. Primitive Streams, Statistics និង reduce

**និយមន័យ៖** Int/Long/DoubleStream សម្រាប់លេខ; reduce ផ្សំ Elements តាម identity និង operator។

```java
long stock = products.stream().mapToLong(ProductSummary::stock).sum();
IntSummaryStatistics stats = products.stream().mapToInt(ProductSummary::stock).summaryStatistics();
int total = Stream.of(10, 20, 30).reduce(0, Integer::sum); // 60
```

**ចំណាំ៖** Identity និង associative operator ត្រូវត្រឹមត្រូវ។ កុំ reduce ដោយកែ List រួម; ប្រើ collect។ sum អាច overflow ប្រភេទនោះ; statistics count=0 ត្រូវប្រុងប្រយ័ត្ន min/max។

### 13.9. Laziness និង Single Use

**និយមន័យ៖** Intermediate Operations មិន traverse ភ្លាម; Stream មួយប្រើបញ្ចប់បានម្ដង។

```java
Stream<Integer> pipeline = Stream.of(1, 2, 3).filter(n -> n > 1);
List<Integer> values = pipeline.toList();
// pipeline.count(); // IllegalStateException
```

**ចំណាំ៖** Optimization អាចរំលង intermediate calls ខ្លះ; peek មិនត្រូវដាក់ការងារអាជីវកម្មសំខាន់។ កុំសន្មតថា count តែង traverse។

### 13.10. Side Effects, Resource Streams និង Parallel

**និយមន័យ៖** កុំកែ Source កំពុង traverse; file stream ត្រូវ close; parallel មិនលឿនជានិច្ច។

```java
try (Stream<String> lines = Files.lines(path)) {
    long nonblank = lines.filter(s -> !s.isBlank()).count();
}
int sum = IntStream.rangeClosed(1, 100).parallel().sum();
```

**ចំណាំ៖** Parallel ត្រូវ stateless/non-interfering operations និង reduction ត្រឹមត្រូវ។ forEach មិនធានាលំដាប់; forEachOrdered គោរពលំដាប់បើមាន។ មិនប្រើជំនួសការរចនា DB/API background jobs។
**ចំណុចគន្លឹះ៖** filter ជ្រើស, map បម្លែង, flatMap រាបជាន់, terminal យកលទ្ធផល; ជ្រើស Loop បើអានច្បាស់ជាង។

## 14. Optional

**និយមន័យ៖** Optional<T> មានតម្លៃ non-null មួយ ឬគ្មានតម្លៃ ដើម្បីបង្ហាញ absence នៅក្នុង Return Type។
**កូដ៖** `modern/OptionalDemo.java`, `ProductCatalog.java`។

### 14.1. of, ofNullable និង empty

**និយមន័យ៖** of ទាមទារ non-null; ofNullable បម្លែង null ទៅ empty; empty បង្កើត absence។

```java
Optional<String> present = Optional.of("Dara");
Optional<String> missing = Optional.ofNullable(null);
Optional<String> empty = Optional.empty();
// Optional.of(null); // NullPointerException
```

### 14.2. ifPresent, Checks និង get

**និយមន័យ៖** ifPresent ធ្វើសកម្មភាពពេលមានតម្លៃ; ifPresentOrElse មាន action ទាំងពីរករណី។

```java
name.ifPresentOrElse(System.out::println, () -> System.out.println("Missing"));
boolean hasValue = name.isPresent();
boolean absent = name.isEmpty();
```

**ចំណាំ៖** get លើ Empty បោះ NoSuchElementException; កុំហៅដោយសន្មតថាមាន។

### 14.3. orElse និង orElseGet

**និយមន័យ៖** orElse ទទួលតម្លៃបម្រុងដែល argument ត្រូវវាយតម្លៃជាមុន; orElseGet ទទួល Supplier ហៅតែ Empty។

```java
String first = name.orElse(loadDefault());
String second = name.orElseGet(() -> loadDefault());
```

**ចំណាំ៖** បើ name មាន Dara, first នៅតែ Dara ប៉ុន្តែ loadDefault ត្រូវបានហៅ; second មិនហៅ fallback។

### 14.4. orElseThrow

**និយមន័យ៖** យកតម្លៃបើមាន; បើ Empty បោះ Exception។

```java
ProductSummary product = catalog.findByCode("P001")
        .orElseThrow(() -> new ProductNotFoundException("P001"));
```

**ចំណាំ៖** ក្នុង Project, Exception នេះនៅ OptionalDemo.ProductNotFoundException។ ទម្រង់គ្មាន Argument បោះ NoSuchElementException។

### 14.5. map, filter និង flatMap

**និយមន័យ៖** បម្លែង/ពិនិត្យតែពេលមានតម្លៃ; flatMap កុំឱ្យ Optional ជាន់គ្នាពេល mapper Return Optional។

```java
String result = Optional.of("   ").map(String::trim)
        .filter(s -> !s.isEmpty()).orElse("Unknown");
Optional<String> flat = Optional.of(" A ").flatMap(s -> Optional.of(s.trim()));
```

**ចំណាំ៖** map mapper Return null → Empty; flatMap mapper Return null → Exception។ Empty String, 0, false នៅតែជាតម្លៃ present។ Exceptions ពី mapper មិនត្រូវ catch ស្វ័យប្រវត្តិ។

### 14.6. or, stream និង Primitive Optionals

**និយមន័យ៖** or ផ្ដល់ Optional fallback; stream បម្លែងទៅ 0/1 Element; primitive optionals សម្រាប់លេខ។

```java
Optional<ProductSummary> found = cacheLookup.or(() -> databaseLookup());
List<String> names = results.stream().flatMap(Optional::stream).toList();
OptionalDouble average = IntStream.empty().average(); // Empty មិនមែន 0
```

**ចំណុចគន្លឹះ៖** ជាទូទៅប្រើ Optional សម្រាប់ Return Type; កុំ Return null ពី Optional Method; កុំលាក់ DB failure ជា Empty; កុំប្រើ Optional ជា lock ឬប្រៀបធៀប identity ដោយ ==។

## 15. Date/Time API

**និយមន័យ៖** java.time ផ្ដល់ប្រភេទពេលវេលាដែលមានអត្ថន័យខុសៗគ្នា និងស្នូលជា Immutable។
**កូដ៖** `modern/DateTimeDemo.java`, `ExpiryService.java`។

### 15.1. LocalDate និង LocalTime

**និយមន័យ៖** LocalDate រក្សាឆ្នាំ/ខែ/ថ្ងៃ; LocalTime រក្សាម៉ោងក្នុងថ្ងៃ គ្មាន Zone។

```java
LocalDate date = LocalDate.of(2026, 11, 28);
LocalDate delivery = date.plusDays(3); // 2026-12-01; date ដើមនៅដដែល
LocalTime opening = LocalTime.of(8, 30);
```

**ការប្រើប្រាស់៖** ថ្ងៃកំណើត/ថ្ងៃដឹក និងម៉ោងបើកហាង។ LocalTime បូកឆ្លងអធ្រាត្រមិនរក្សាចំនួនថ្ងៃ។

### 15.2. LocalDateTime និង Instant

**និយមន័យ៖** LocalDateTime មាន Date និង Time តែគ្មាន Zone/Offset; Instant ជាចំណុចពេលវេលាលើ Timeline។

```java
LocalDateTime appointment = LocalDateTime.of(2026, 12, 1, 9, 30);
Instant createdAt = Instant.parse("2026-11-28T03:00:00Z");
```

**ចំណាំ៖** LocalDateTime មិនមែន UTC ស្វ័យប្រវត្តិ; ប្រើ Instant សម្រាប់ event timestamp ដែលជាក់លាក់។

### 15.3. ZoneId, ZonedDateTime និង OffsetDateTime

**និយមន័យ៖** ZoneId មានច្បាប់តំបន់; Offset ជាចំនួនខុសពី UTC; ZonedDateTime មានតំបន់ និងកាលបរិច្ឆេទម៉ោង។

```java
ZonedDateTime local = createdAt.atZone(ZoneId.of("Asia/Phnom_Penh")); // 10:00 +07
ZonedDateTime utc = local.withZoneSameInstant(ZoneOffset.UTC);
Instant same = OffsetDateTime.parse("2026-11-28T10:00:00+07:00").toInstant();
```

**ចំណាំ៖** isEqual ប្រៀបធៀប Instant; equals របស់ ZonedDateTime ពិនិត្យ local time/offset/zone ផង។

### 15.4. DST Gap និង Overlap

**និយមន័យ៖** Gap គឺម៉ោង Local មិនមាន; Overlap គឺ Local Time មួយមាន Offsets ពីរ។

```java
ZoneId zone = ZoneId.of("America/New_York");
LocalDateTime local = LocalDateTime.of(2026, 11, 1, 1, 30);
ZonedDateTime earlier = local.atZone(zone);
ZonedDateTime later = earlier.withLaterOffsetAtOverlap();
```

**ចំណាំ៖** atZone មាន default resolution សម្រាប់ gap/overlap; appointments សំខាន់ត្រូវគោលការណ៍ច្បាស់។ Code/Tests ប្រើ zone rules របស់ JDK។

### 15.5. Formatting និង Strict Parsing

**និយមន័យ៖** format បម្លែងទៅ text; parse បម្លែង text ទៅ Date/Time។

```java
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
        .withResolverStyle(ResolverStyle.STRICT);
LocalDate parsed = LocalDate.parse("28/11/2026", formatter);
```

**ចំណាំ៖** 31/02 ត្រូវបដិសេធ។ MM=ខែ, mm=នាទី, HH=24h, hh=12h, YYYY=week-based year មិនដូច uuuu។ Formatter Immutable/Thread-safe។

### 15.6. Duration, Period និង ChronoUnit

**និយមន័យ៖** Duration ជាវិនាទី/nanoseconds; Period ជាឆ្នាំ/ខែ/ថ្ងៃ; ChronoUnit អាចរាប់ unit រវាងពេលពីរ។

```java
Duration timeout = Duration.ofMinutes(15);
Period interval = Period.between(startDate, endDate);
long days = ChronoUnit.DAYS.between(startDate, endDate);
```

**ចំណាំ៖** Period.getDays ជាផ្នែកថ្ងៃ មិនមែនសរុបថ្ងៃ។ DST អាចធ្វើឱ្យ +1 calendar day ខុសពី +24h។

### 15.7. Expiry Boundary និង Clock

**និយមន័យ៖** Clock ជាប្រភពម៉ោងដែលអាចផ្ដល់ពីខាងក្រៅ ដើម្បីសាកល្បងដោយមិនពឹងម៉ោងម៉ាស៊ីន។

```java
Clock fixed = Clock.fixed(Instant.parse("2026-11-28T03:00:00Z"), ZoneOffset.UTC);
boolean expired = !Instant.now(fixed).isBefore(expiresAt);
```

**ចំណាំ៖** isAfter មួយមុខមិនរួមករណីស្មើ។ Clock.fixed មិនប្ដូរម៉ោងម៉ាស៊ីន; គ្រាន់តែផ្ដល់ពេលថេរដល់អ្នកប្រើ Clock នោះ។
**ចំណុចគន្លឹះ៖** ជ្រើសប្រភេទតាមអត្ថន័យ; ចាប់លទ្ធផល plus/minus; កុំសន្មតថា DateTime/DB Column រក្សា Zone ឱ្យស្វ័យប្រវត្តិ។

## 16. Records

**និយមន័យ៖** Class ពិសេសសម្រាប់ data carriers; Java ផ្ដល់ fields, accessors, canonical constructor, equals/hashCode/toString តាម Components។
**កូដ៖** `modern/ProductSummary.java`, `OrderSummary.java`, `ApiResponse.java`, `RecordsDemo.java`។

### 16.1. Declaration និង Accessors

**និយមន័យ៖** Components ប្រកាសក្នុង record header; Fields private final និង accessor ឈ្មោះដូច Component។

```java
record Summary(String code, String name) { }
Summary product = new Summary("P001", "Coffee");
String name = product.name(); // មិនមែន getName()
```

### 16.2. Generated Equality និង toString

**និយមន័យ៖** Default equals គិត Record Type និង Components ទាំងអស់; hashCode គោរព equality; toString បង្ហាញ Components។

```java
Summary first = new Summary("P001", "Coffee");
Summary second = new Summary("P001", "Coffee");
boolean identity = first == second; // false
boolean equal = first.equals(second); // true
```

**ចំណាំ៖** កុំ Log Record មាន Secret/Password។ Array Components មិន deep compare មាតិកាដោយស្វ័យប្រវត្តិ។

### 16.3. Compact Constructor

**និយមន័យ៖** ផ្ដល់ validation/normalization មុន Java assigns fields ពី Parameters។

```java
record Summary(String code) {
    Summary {
        if (code == null || code.isBlank()) throw new IllegalArgumentException("Code required");
        code = code.trim();
    }
}
```

**ចំណាំ៖** មិន assign this.code ក្នុង Compact Body; គ្មាន validation ដោយស្វ័យប្រវត្តិពី Record ទេ។

### 16.4. Methods និង Additional Constructors

**និយមន័យ៖** Record អាចមាន Methods/Static Members; Constructor បន្ថែមត្រូវ delegate ទៅ Constructor ផ្សេងរបស់ Record។

```java
record Summary(String code, long cents) {
    Summary(String code) { this(code, 0); }
    String label() { return code + ":" + cents; }
}
```

**ចំណាំ៖** Record final មិនអាចមាន subclass ឬ extends Class ផ្សេង; អាច implements Interface; គ្មាន instance fields បន្ថែមក្រៅ Components។

### 16.5. Shallow Immutability និង Defensive Copy

**និយមន័យ៖** final Reference មិនធ្វើឱ្យ Object ខាងក្នុង Immutable; Defensive Copy ការពារចំណងជាមួយ structure ដើម។

```java
record Order(List<String> codes) {
    Order { codes = List.copyOf(codes); }
}
```

**ចំណាំ៖** Copy មិនចម្លង Constructor; វា snapshot List structure និងបដិសេធ null list/elements។ Mutable Product ខាងក្នុងនៅតែអាចកែបាន បើ Element មិន immutable។

### 16.6. Generic Records និងការប្រើប្រាស់

**និយមន័យ៖** Record អាចប្រកាស Type Parameter សម្រាប់ response/DTO/projection។

```java
record Response<T>(String message, T data) { }
Response<List<ProductSummary>> response = new Response<>("Success", products);
```

**ចំណាំ៖** Generic T មិនត្រូវ deep freeze ស្វ័យប្រវត្តិ។ Record មិនសមជំនួសគ្រប់ mutable entity/service ឬ standard JPA entity។
**ចំណុចគន្លឹះ៖** ជ្រើស Record ពេលអត្ថន័យជា data carrier; validate ក្នុង Constructor; copy mutable components; ពិចារណាថា equality ទាំង Components សមអាជីវកម្មឬអត់។

## 17. JVM និង Memory: Stack/Heap និង Garbage Collection

**និយមន័យ៖** សិក្សារបៀបដំណើរការ Bytecode, Method Frames, References និងការគ្រប់គ្រងអាយុកាល Objects។
**កូដ៖** `runtime/memory/ReferenceDemo.java`, `CacheDemo.java`។ ផ្នែកនេះដាច់ពី Threads/Concurrency ដែលមិនទាន់អនុវត្ត។

### 17.1. JVM, JRE និង JDK

**និយមន័យ៖** JVM ដំណើរការ Bytecode; JRE ជាគំនិត Runtime មាន JVM/Libraries; JDK បន្ថែមឧបករណ៍អភិវឌ្ឍ។

```sh
javac Hello.java
java Hello
```

**ចំណាំ៖** JDK សម័យថ្មីមិនចាំបាច់ចែកចាយ JRE ដាច់ដោយឡែក។ Source .java → javac → .class → JVM។

### 17.2. Class Loading, Linking និង Initialization

**និយមន័យ៖** JVM Load Class, Link (រួមមាន verification/preparation/resolution) និង Initialize តាមច្បាប់ពេលត្រូវការ។

```java
class Settings {
    static final java.util.List<String> VALUES = new java.util.ArrayList<>();
}
```

**ចំណាំ៖** Static initialization ខាងលើបង្កើត List នៅពេល Class ត្រូវ Initialize។ Symbol resolution អាចពន្យារទៅពេលប្រើ។

### 17.3. Interpreter និង JIT

**និយមន័យ៖** Interpreter ប្រតិបត្តិ Bytecode; JIT អាច Compile កូដទៅ Machine Code នៅ Runtime ដើម្បី Optimize។

```sh
javap -c -classpath target/memory-lesson com.datajpa.learning.runtime.memory.ReferenceDemo
```

**ចំណាំ៖** javap បង្ហាញ Bytecode មិនមែន JIT Machine Code។ មិនមែន Method ទាំងអស់ត្រូវ JIT ភ្លាមៗ។

### 17.4. Stack និង Frames

**និយមន័យ៖** Java Thread មាន Stack សម្រាប់ Method Calls; Frame មាន local values/references, operand stack និងព័ត៌មានពាក់ព័ន្ធ។

```java
static int add(int a, int b) {
    int result = a + b;
    return result;
}
```

**ការប្រើប្រាស់៖** add() មាន invocation frame ដែលបញ្ចប់ពេលត្រឡប់; ជួយយល់ Stack Trace និង Recursion។

### 17.5. Heap និង Object References

**និយមន័យ៖** Objects/Arrays ជាទូទៅស្ថិតក្នុង Heap តាមគំរូ JVM; Local Variable អាចផ្ទុក Reference ទៅ Object។

```java
Product first = new Product("Coffee");
Product second = first;
```

**ចំណាំ៖** ចម្លង Reference មិនចម្លង Object។ Primitive Fields ក៏ជាផ្នែកនៃ Object មិនមែន primitives ទាំងអស់នៅ Stack។ JIT អាច Optimize Allocation ដូច្នេះគំរូមិនធានាទីតាំងរូបវន្តគ្រប់ករណី។

### 17.6. Pass-by-Value

**និយមន័យ៖** Java ចម្លងតម្លៃ Argument; សម្រាប់ Object គឺចម្លង Reference។

```java
static void rename(Product product) { product.setName("Tea"); }
static void replace(Product product) { product = new Product("Milk"); }
```

**លទ្ធផល៖** rename កែ shared Object; replace កែតែ Parameter Reference មិនប្ដូរ Variable អ្នកហៅ។ Primitive Parameter ក៏ជាតម្លៃចម្លងដែរ។

### 17.7. Static State និង Cache Retention

**និយមន័យ៖** Static Field ជាប់នឹង Class ដែល Load; Collection ដែលវាយោងទៅអាចរក្សា Objects លើសអាយុ Method ដើម។

```java
static final List<Product> CACHE = new ArrayList<>();
// ក្នុង Method:
// CACHE.add(product);
// CACHE.clear();
```

**ចំណាំ៖** final មិនធ្វើឱ្យ List Immutable ឬមាន Size Limit។ clear ដក entries មិនលុប List Object ឬធានា GC ភ្លាមៗ។

### 17.8. GC និង Reachability

**និយមន័យ៖** GC អាចប្រមូល Objects ដែលលែង reachable តាម References រក្សាឱ្យរស់ពី GC Roots ដូចជា live frames/runtime structures។

```java
Product first = new Product("Coffee");
Product second = first;
first = null;
System.out.println(second.getName()); // នៅតែប្រើបាន
```

**ចំណាំ៖** null មួយ Reference មិនលុប Object។ បើគ្មានផ្លូវ reachable ទៀត Object អាចត្រូវ GC ប៉ុន្តែមិនធានាពេល។ Cycles ដែលទាំងអស់ unreachable ក៏អាចប្រមូលបាន។ កុំ test អាស្រ័យលើ GC timing ឬ System.gc()។

### 17.9. Memory Leak

**និយមន័យ៖** Objects លែងចាំបាច់តាមអាជីវកម្ម តែនៅ reachable ហើយរក្សា Memory យូរជាងត្រូវការ។

```java
// CACHE.add(product); // បើរក្សាឥតឈប់ ដោយគ្មាន eviction/expiration អាចបង្កបញ្ហា
```

**ការប្រើប្រាស់៖** កំណត់ cache size/lifetime; ដក listeners និង state ដែលលែងប្រើ។ GC មិនអាចសន្និដ្ឋានច្បាប់អាជីវកម្មថា Objects នោះមិនចាំបាច់។

### 17.10. Resource Cleanup ខុសពី GC

**និយមន័យ៖** GC គ្រប់គ្រង Object Memory; close បញ្ចប់ការប្រើធនធានតាម API ដូច File/Connection។

```java
try (BufferedReader reader = Files.newBufferedReader(path)) {
    System.out.println(reader.readLine());
}
```

**ចំណាំ៖** កុំរង់ចាំ GC ឬប្រើ finalize() សម្រាប់ cleanup; finalization ជាយន្តការចាស់ deprecated for removal។

### 17.11. StackOverflowError និង OutOfMemoryError

**និយមន័យ៖** StackOverflowError ពាក់ព័ន្ធ stack មិនគ្រប់; OutOfMemoryError ពាក់ព័ន្ធ JVM មិនអាចបំពេញការស្នើ Memory ប្រភេទមួយ។

```java
// កុំ Run សម្រាប់ test ធម្មតា:
// static void repeat() { repeat(); } // unbounded recursion អាច StackOverflowError
```

**ចំណាំ៖** OOM មិនមែនតែ Heap; អាច metadata/native/thread resources។ Demo មិនបង្ខំ errors ទាំងនេះ។ រកមូលហេតុ ជំនួស catch Error ហើយសន្មតថាអាចបន្តសុវត្ថិភាព។

### 17.12. JVM Options និង GC Logs

**និយមន័យ៖** -Xms initial Heap, -Xmx maximum Heap; HotSpot -Xlog:gc សម្រាប់ GC events។

```sh
java -Xms16m -Xmx64m -Xlog:gc -cp target/memory-lesson com.datajpa.learning.runtime.memory.CacheDemo
```

**ចំណាំ៖** ជា Syntax ឧទាហរណ៍ មិនមែន production sizing។ Total Process Memory អាចធំជាង Heap។ Demo តូចអាចមិនមាន collection event។

### 17.13. Diagnostics

**និយមន័យ៖** ឧបករណ៍ JDK ជួយមើល Process, Heap និង Thread Frames ដើម្បីស៊ើបមូលហេតុមុនកែ settings។

```sh
jcmd -l
jcmd <pid> GC.heap_info
jcmd <pid> Thread.print
```

**ចំណាំ៖** <pid> ជា placeholder ត្រូវជំនួសលេខ Process ដែលអ្នកគ្រប់គ្រង។ Heap dumps/JFR ជាជម្រើសបន្ថែម; dumps អាចមានទិន្នន័យក្នុង Memory និងចំណាយធនធាន។ មិនបាន attach ទៅ Process អ្នកប្រើក្នុងមេរៀននេះទេ។

**ចំណុចគន្លឹះ៖** Java pass-by-value; References ច្រើនអាចទៅ Object តែមួយ; Method បញ្ចប់មិនធានា Object បាត់; Reachability និង GC timing ខុសគ្នា; បិទ resources ដាច់ពី GC។

## 18. Threads មូលដ្ឋាន និង Lifecycle

**និយមន័យ៖** Thread ជាលំហូរប្រតិបត្តិក្នុង Process។ Threads ក្នុង JVM ចែករំលែក Heap ប៉ុន្តែមាន Stack ផ្ទាល់ខ្លួន។
**កូដ៖** `runtime/threads/StartJoinDemo.java`, `InterruptDemo.java`, `WorkerFailureDemo.java`។ Run ដាច់ពីគ្នាដើម្បីអានងាយ។

### 18.1. Concurrency និង Parallelism

**និយមន័យ៖** Concurrency ជាការងារច្រើនរីកចម្រើនក្នុងពេលត្រួតគ្នា; Parallelism ជាការប្រតិបត្តិព្រមគ្នា។

```java
Thread worker = new Thread(() -> System.out.println("Worker"));
worker.start();
System.out.println("Main"); // លំដាប់ Main/Worker មិនធានា
```

**ចំណាំ៖** Threads ច្រើនមិនធានាថាកំពុងប្រតិបត្តិព្រមគ្នា ឬលឿនជាងមុន។

### 18.2. Runnable និង Thread

**និយមន័យ៖** Runnable កំណត់ការងារ run() ដែល Return void; Thread ផ្ដល់លំហូរប្រតិបត្តិ។

```java
Runnable task = () -> System.out.println(Thread.currentThread().getName());
Thread worker = new Thread(task, "report-worker");
```

### 18.3. run vs start

**និយមន័យ៖** run ជាការហៅ Method លើ Thread អ្នកហៅ; start ចាប់ផ្ដើម Thread ថ្មី។

```java
worker.run();   // task runs on current caller
worker.start(); // task runs on worker
```

**ចំណាំ៖** Thread Object មួយ start បានម្ដង; លើកទី២បោះ IllegalThreadStateException។

### 18.4. join និង Completion

**និយមន័យ៖** join រង់ចាំ Thread គោលដៅបញ្ចប់; successful join ទៅ Thread ដែលបញ្ចប់ផ្ដល់ visibility តាម Happens-before។

```java
worker.start();
worker.join();
System.out.println("Worker terminated");
```

**ចំណាំ៖** join Return មិនបញ្ជាក់ថា Task ជោគជ័យទេ; Worker អាចបញ្ចប់ដោយ Exception។ join អាចបោះ InterruptedException បើអ្នករង់ចាំត្រូវ interrupt។

### 18.5. sleep

**និយមន័យ៖** ផ្អាក Thread បច្ចុប្បន្នតាមរយៈពេលស្នើ; ភ្ញាក់មកប្រតិបត្តិអាចយឺតជាង។

```java
Thread.sleep(500);
```

**ចំណាំ៖** មិនប្រើសម្រាប់ទាយថាការងារផ្សេងបានចប់។ មិន release Monitor Locks ដែលកំពុងកាន់។

### 18.6. Lifecycle States

**និយមន័យ៖** NEW មិនទាន់ start; RUNNABLE អាច Schedule/កំពុង Run; BLOCKED រង់ចាំ Monitor; WAITING រង់ចាំគ្មាន Timeout; TIMED_WAITING មាន Timeout; TERMINATED បានបញ្ចប់។

```java
Thread.State snapshot = worker.getState();
```

**ចំណាំ៖** Snapshot អាចប្ដូរភ្លាម; មិនប្រើ polling state ជំនួស synchronization។

### 18.7. Cooperative Interruption

**និយមន័យ៖** interrupt ជាសំណើ មិនមែនសម្លាប់ Thread ភ្លាមៗ; Task ត្រូវពិនិត្យ status ឬឆ្លើយតប Exception។

```java
worker.interrupt();
// ក្នុង Task ដែលរត់ជាបន្តបន្ទាប់:
// while (!Thread.currentThread().isInterrupted()) { ... }
```

**ចំណាំ៖** កុំប្រើ Thread.stop; បើ task មិនសហការវាអាចបន្ត។ interrupt មិនធានាថា I/O គ្រប់ API ត្រូវបញ្ឈប់ដូចគ្នា។

### 18.8. InterruptedException និង Cleanup

**និយមន័យ៖** sleep/wait/join អាចបោះ InterruptedException ហើយ Clear Interrupt Status; គួរ Propagate ឬ restore ហើយបញ្ចប់តាមកិច្ចសន្យា។

```java
try {
    Thread.sleep(1000);
} catch (InterruptedException exception) {
    Thread.currentThread().interrupt();
    // ចាកចេញពី Task កុំបន្តដោយមិនគិត
} finally {
    // សម្អាតធនធាន
}
```

**ចំណាំ៖** ក្នុង InterruptDemo, CountDownLatch គ្រាន់តែជួយ coordination ដើម្បីកុំទាយលំដាប់ដោយ sleep; នឹងរៀនលម្អិតក្រោយ។

### 18.9. Daemon Threads

**និយមន័យ៖** Daemon មិនរក្សា JVM ឱ្យរស់ដោយខ្លួនឯងទេ។

```java
worker.setDaemon(true); // មុន start
worker.start();
```

**ចំណាំ៖** កុំទុកការងារ Save Order សំខាន់ឱ្យ daemon ហើយសន្មតថានឹងចប់ពេល JVM shutdown។ Demo join daemon ដើម្បីមើល output បានច្បាស់។

### 18.10. Worker Exceptions

**និយមន័យ៖** Exception ក្នុង Worker មិនលោតទៅ catch នៅ Main ដោយស្វ័យប្រវត្តិ; គ្រប់គ្រងក្នុង task ឬតាម failure-reporting mechanism។

```java
worker.setUncaughtExceptionHandler((thread, error) -> {
    System.err.println(thread.getName() + ": " + error.getMessage());
});
worker.start();
```

**ចំណាំ៖** Handler រាយការណ៍បរាជ័យ មិនកែទៅជាជោគជ័យ។ WorkerFailureDemo រក្សាបញ្ហាក្នុង AtomicReference ជាជំនួយ Thread-safe; Atomics/Future នឹងរៀនលម្អិតពេលក្រោយ។

**ចំណុចគន្លឹះ៖** run មិនចាប់ផ្ដើម Thread ថ្មី; join រង់ចាំបញ្ចប់; interrupt ជាកិច្ចសហការ; Worker failure មិនត្រូវ Main catch ដោយផ្ទាល់។ ការចែករំលែក Mutable State ត្រូវការការពារ ដែលជាផ្នែកបន្ទាប់។

## 19. Shared State និង Thread Safety

**និយមន័យ៖** រក្សាភាពត្រឹមត្រូវពេល Threads ច្រើនចូលប្រើ Mutable State ដូចគ្នា។
**កូដ៖** `runtime/safety/`។ Run Demo នីមួយៗ ឬ `python3 scripts/check-thread-safety.py` ពី learning។

### 19.1. Race Condition និង Lost Update

**និយមន័យ៖** លទ្ធផលត្រឹមត្រូវអាស្រ័យលើ interleaving; lost update កើតពេលការកែថ្មីត្រូវការសរសេរផ្សេងគ្របពីលើ។

```java
count++; // Read -> add -> write; មិន Atomic
```

**ឧទាហរណ៍៖** Threads ពីរអាន 0 ហើយសរសេរ 1 ដូចគ្នា → លទ្ធផល 1 មិនមែន 2។ CounterDemo ប្រើ latch ដើម្បីបង្ហាញ interleaving នេះដោយចេតនា។

### 19.2. synchronized Method

**និយមន័យ៖** Instance synchronized method ប្រើ Monitor របស់ this ដើម្បីការពារ Critical Section។

```java
public synchronized boolean reserve(int quantity) {
    if (quantity <= 0) throw new IllegalArgumentException("Invalid quantity");
    if (quantity > stock) return false;
    stock -= quantity;
    return true;
}
```

**ចំណាំ៖** Check និង Update ត្រូវនៅជាមួយគ្នា។ Getter ពាក់ព័ន្ធប្រើ Lock ដដែល; object ផ្សេងមាន Lock ផ្សេង។

### 19.3. synchronized Block និង Lock Identity

**និយមន័យ៖** Block ការពារតាម Object ជាក់លាក់មួយ។ Lock Objects ផ្សេងគ្នាមិន exclude គ្នា។

```java
private final Object lock = new Object();
// ក្នុង Method:
// synchronized (lock) { count++; }
```

**ចំណាំ៖** កុំបង្កើត new Object ជា lock រាល់ការហៅបើការពារ State ដូចគ្នា។ ដោះ Lock ស្វ័យប្រវត្តិពេល Exception ប៉ុន្តែមិន rollback State។

### 19.4. Atomicity, Visibility និង Happens-before

**និយមន័យ៖** Atomicity ធ្វើ operation ជាឯកតា; Visibility ធានាអ្នកអានឃើញការកែតាម Memory Model។ Happens-before ជាច្បាប់ ordering/visibility មិនមែនលំដាប់ Console។

```java
// Thread A: synchronized (lock) { value = 10; }
// Thread B: synchronized (lock) { System.out.println(value); }
```

**ចំណាំ៖** Unlock មុន និង Lock ដដែលបន្ទាប់មាន visibility relationship; វាមិនកំណត់ថា Thread ណានឹងបាន Lock មុន។

### 19.5. volatile

**និយមន័យ៖** ផ្ដល់ Visibility/Ordering សម្រាប់ Field; មិនធ្វើ compound operation ឱ្យ Atomic។

```java
private volatile boolean running = true;
// Worker: while (running) { ... }
// Controller: running = false;
```

**ចំណាំ៖** volatile int count++ នៅតែមិន Atomic។ Flag មិន wake blocked Thread; ការងារកំពុង sleep ប្រើ interruption តាមកិច្ចសន្យា។

### 19.6. AtomicInteger

**និយមន័យ៖** ផ្ដល់ Atomic Operations លើ int មួយ ដូចជា increment និង conditional update។

```java
AtomicInteger count = new AtomicInteger();
int fresh = count.incrementAndGet();
int old = count.getAndIncrement();
int total = count.addAndGet(5);
```

**ចំណាំ៖** get() ពិនិត្យ < limit រួច incrementAndGet ដាច់ពីគ្នាមិន Atomic ជា workflow ទេ។ AtomicMapDemo បង្ហាញករណីនេះ។

### 19.7. compareAndSet

**និយមន័យ៖** កែតម្លៃថ្មីតែបើតម្លៃបច្ចុប្បន្នស្មើ expected; Return true បើបានកែ។

```java
AtomicInteger stock = new AtomicInteger(10);
boolean changed = stock.compareAndSet(10, 7); // true
boolean stale = stock.compareAndSet(10, 5);   // false
```

**ចំណាំ៖** CAS loop ជាជម្រើសសម្រាប់ single-value updates; ច្បាប់ពាក់ព័ន្ធ Fields ច្រើនអាចងាយយល់ដោយ Lock រួម។

### 19.8. ConcurrentHashMap និង Per-key Update

**និយមន័យ៖** Thread-safe collection Methods មិនធានា multi-call business operation ទាំងមូល។ compute អនុវត្ត remapping atomically សម្រាប់ Key នោះ។

```java
stocks.compute("P001", (code, current) -> {
    if (current == null || current <= 0) throw new IllegalArgumentException("Not enough stock");
    return current - 1;
});
```

**ចំណាំ៖** កុំធ្វើ slow API calls ឬ recursive map updates ក្នុង function។ មិនមែនជា transaction រវាង Keys ឬ DB។

### 19.9. Deadlock និង Lock Ordering

**និយមន័យ៖** Threads រង់ចាំ Locks ដែលគ្នាកាន់ហើយបន្តមិនបាន។ លំដាប់កាន់ Locks ដូចគ្នាជួយជៀស opposing cycle។

```java
synchronized (first) {
    synchronized (second) {
        // រាល់ operation ដែលត្រូវការទាំងពីរគោរពលំដាប់នេះ
    }
}
```

**ចំណាំ៖** កុំ join Worker ខណៈកាន់ Lock ដែល Worker ត្រូវការ; ជៀស I/O យូរខណៈកាន់ Lock។ LockOrderDemo មិនបង្កើត deadlock ដោយចេតនា។

### 19.10. Scope និងការជ្រើសរើស

**និយមន័យ៖** ជ្រើសការពារតាម State/Invariant ដែលត្រូវរក្សា មិនមែនតាមការដាក់ synchronized គ្រប់ Method។

```java
// Local value មិនចែករំលែក: thread confinement
// Immutable data: អានចែករំលែកដោយគ្មាន mutation
// Flag: volatile; counter: AtomicInteger; compound invariant: same shared lock
```

**ចំណាំ៖** synchronized ក្នុង JVM A មិនការពារ JVM B ទេ។ Stock ក្នុង DB ចែករំលែកច្រើន Servers ត្រូវ database concurrency/transactions។ InventoryDemo ប្រើ Objects ដាច់ពីគ្នាត្រឹមបង្ហាញ Lock Scope មិនមែន test ពិតរបស់ Servers។

**ចំណុចគន្លឹះ៖** Lock ដដែល និង Critical Section គ្រប់គ្រាន់; volatile មិនជំនួស atomic update; thread-safe Methods មិនធានា workflow; process-local Locks មិនមែន distributed/database Locks។

## 20. ExecutorService, Callable និង Future

**និយមន័យ៖** ExecutorService គ្រប់គ្រង Tasks; Callable ផ្ដល់លទ្ធផល; Future តំណាងឱ្យលទ្ធផល/បរាជ័យ/ការស្នើ Cancel។
**កូដ៖** `runtime/executors/` មាន ResultsDemo, TimeoutCancelDemo, BulkTasksDemo, ShutdownDemo។

### 20.1. Thread Pool និង Task

**និយមន័យ៖** Pool ប្រើ Workers ប្រតិបត្តិ Tasks ដែលទទួលបាន; Tasks លើសអាចរង់ចាំក្នុង Queue។

```java
ExecutorService executor = Executors.newFixedThreadPool(2);
Runnable action = () -> System.out.println("Running");
Callable<String> report = () -> "Report ready";
```

**ចំណាំ៖** Runnable.run Return void មិន declare checked Exception; Callable.call Return T និងអាចបោះ Exception។ Fixed pool Queue គ្មានដែនកំណត់ដែលអ្នកបានកំណត់ ដូច្នេះត្រូវប្រុងប្រយ័ត្ន Memory Growth។

### 20.2. execute និង submit

**និយមន័យ៖** execute ផ្ញើ Runnable គ្មាន Future; submit ផ្ញើ Task ហើយ Return Future។

```java
executor.execute(action);
Future<String> future = executor.submit(report);
Future<?> done = executor.submit(action);
```

**ចំណាំ៖** done.get Return null ពេលជោគជ័យសម្រាប់ overload នេះ។ កុំបោះចោល Future បើត្រូវដឹង failure។

### 20.3. get និង Worker Failure

**និយមន័យ៖** get រង់ចាំលទ្ធផល; Task បរាជ័យត្រូវបានបញ្ជូនជា ExecutionException ដែលរក្សា Cause ដើម។

```java
try {
    String result = future.get();
} catch (ExecutionException exception) {
    Throwable cause = exception.getCause();
} catch (InterruptedException exception) {
    Thread.currentThread().interrupt();
}
```

**ចំណាំ៖** submit មិនមែន Method យក Cause; getCause ទើបត្រឹមត្រូវ។ InterruptedException ខាងលើកើតលើអ្នករង់ចាំ មិន Cancel Worker ស្វ័យប្រវត្តិ។

### 20.4. Timeout និង Cancellation

**និយមន័យ៖** Timeout បញ្ឈប់ការរង់ចាំរបស់ get នោះ; cancel ស្នើបញ្ឈប់ Task តាមកិច្ចសន្យា Future។

```java
try {
    String result = future.get(2, TimeUnit.SECONDS);
} catch (TimeoutException exception) {
    future.cancel(true);
}
```

**ចំណាំ៖** snippet ត្រូវដោះស្រាយ InterruptedException/ExecutionException ផង។ cancel true Return មិនធានា Worker ឈប់រួច។ Future ដែល Cancel get បោះ CancellationException; Side Effects មិន rollback។

### 20.5. isDone និង isCancelled

**និយមន័យ៖** isDone ពិតពេល success/failure/cancel; isCancelled ពិតពេល Future ត្រូវបាន Cancel។

```java
boolean finished = future.isDone();
boolean cancelled = future.isCancelled();
```

**ចំណាំ៖** Done មិនមែន Success; get/ការគ្រប់គ្រងលទ្ធផលបញ្ជាក់ការបរាជ័យ។

### 20.6. Shutdown និង Lifecycle

**និយមន័យ៖** shutdown ឈប់ Tasks ថ្មី ទុកដែលទទួលរួចបន្ត; awaitTermination រង់ចាំ; shutdownNow ព្យាយាម Interrupt និង Return Tasks មិនទាន់ចាប់ផ្ដើម។

```java
executor.shutdown();
if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
    executor.shutdownNow();
}
```

**ចំណាំ៖** ត្រូវដោះស្រាយ InterruptedException។ shutdownNow មិនធានាឈប់ និងមិន Cancel Futures របស់ queued wrappers ដែលបានដកចេញស្វ័យប្រវត្តិ។

### 20.7. Java 21 try-with-resources

**និយមន័យ៖** ExecutorService AutoCloseable អាចគ្រប់គ្រង Lifecycle ក្នុង scope; close បិទហើយរង់ចាំបញ្ចប់។

```java
try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
    Future<String> result = executor.submit(() -> "Ready");
    System.out.println(result.get());
}
```

**ចំណាំ៖** close អាច Block យូរបើ Task មិនឈប់។ កុំ close shared/framework executor ក្នុង Method ដែលមិនមែនជាម្ចាស់ Lifecycle។

### 20.8. invokeAll និង invokeAny

**និយមន័យ៖** invokeAll រង់ចាំទាំងអស់ ហើយ Return Futures តាម input order; invokeAny Return លទ្ធផលជោគជ័យមួយ។

```java
List<Future<String>> all = executor.invokeAll(List.of(firstTask, secondTask));
String one = executor.invokeAny(List.of(firstTask, secondTask));
```

**ចំណាំ៖** invokeAll failure ត្រូវ get លើ Future នីមួយៗ; timed overload Cancel unfinished tasks។ invokeAny មិនយក failure ដំបូងជាលទ្ធផលទេ ហើយ Cancel Tasks ដែលមិនចាំបាច់តាមកិច្ចសន្យា។

### 20.9. Bounded Queue និង Rejection

**និយមន័យ៖** Queue មាន Capacity Limit ជួយកំណត់ការងាររង់ចាំ; rejection policy កំណត់ពេល Executor មិនទទួល Task។

```java
ThreadPoolExecutor executor = new ThreadPoolExecutor(
        1, 1, 0, TimeUnit.MILLISECONDS,
        new ArrayBlockingQueue<>(1), new ThreadPoolExecutor.AbortPolicy());
```

**ចំណាំ៖** pool ពេញ ឬ shutdown អាច RejectedExecutionException។ គោលការណ៍ queue/backpressure ត្រូវជ្រើសតាម resources មិនមែន copy លេខក្នុង Demo ទៅ production។

### 20.10. Project Practices

**និយមន័យ៖** គ្រប់គ្រង deadline, failure និង ownership របស់ Task ឱ្យច្បាស់។

```java
Future<String> first = executor.submit(firstTask);
Future<String> second = executor.submit(secondTask);
// Submit both before waiting when tasks are independent.
String a = first.get();
String b = second.get();
```

**ចំណាំ៖** កុំរង់ចាំ child tasks ក្នុង saturated pool ដូចគ្នា; Executor មិនធ្វើឱ្យ shared state thread-safe; in-memory queue មិន durable; retries លើ side effects ត្រូវ idempotency។

**ចំណុចគន្លឹះ៖** Callable Return result; Future.get Report failure តាម ExecutionException/getCause; Timeout មិន Cancel; Done មិន Success; Shutdown មិន forced kill។

## 21. CompletableFuture

**និយមន័យ៖** ភ្ជាប់ការងារ និងលទ្ធផល asynchronous ជា stages។

### 21.1. Creation និង Executor

**និយមន័យ៖** supplyAsync Return value; runAsync Return Void។ ផ្ដល់ executor ដើម្បីគ្រប់គ្រង scheduling។

```java
CompletableFuture<String> f = CompletableFuture.supplyAsync(() -> "Ready", pool);
```

### 21.2. Transformation និង Composition

**និយមន័យ៖** thenApply បម្លែង value; thenCompose ភ្ជាប់ function Return stage; thenCombine ផ្សំលទ្ធផលឯករាជ្យពីរ។

```java
product.thenCombine(fee, (name, cents) -> name + cents);
product.thenCompose(name -> loadDetail(name));
```

**ចំណាំ៖** thenAccept ប្រើ value; thenRun គ្មាន input។ Non-Async មិនធានា Thread ជាក់លាក់។

### 21.3. Completion និង Failure

**និយមន័យ៖** exceptionally recover; handle បម្លែង success/failure; whenComplete សង្កេត។

```java
future.exceptionally(error -> "Fallback");
future.whenComplete((value, error) -> report(value, error));
```

**ចំណាំ៖** join Block និងបោះ CompletionException; get អាច InterruptedException/ExecutionException។ allOf រង់ចាំទាំងអស់; anyOf អាចបញ្ចប់ដោយ failure មុនគេ មិនដូច invokeAny។

### 21.4. Timeout និង Cancellation

**និយមន័យ៖** orTimeout បញ្ចប់ exceptional; completeOnTimeout ផ្ដល់ fallback។ Methods ទាំងពីរប៉ះពាល់ Future ដដែល។

```java
future.orTimeout(2, TimeUnit.SECONDS);
future.cancel(true);
```

**ចំណាំ៖** មិនធានាបញ្ឈប់ការងារពិត ឬ rollback; CompletableFuture.cancel មិនប្រើ flag ដើម្បី interrupt task ដូចការសន្មតពី Executor Future ទេ។ completedFuture/failedFuture សម្រាប់លទ្ធផលរួចហើយ; complete/completeExceptionally សម្រាប់ manual completion។

**កូដ៖** runtime/futures; README ពន្យល់លំហូរ និងដែនកំណត់។

## 22. Virtual Threads និងសង្ខេបដំណាក់កាលទី៤

**និយមន័យ៖** Thread ដែល JVM គ្រប់គ្រង សមសម្រាប់ Tasks ច្រើនរង់ចាំ I/O; មិនបង្កើន CPU ឬធនធានខាងក្រៅស្វ័យប្រវត្តិ។

### 22.1. Creation និង Lifecycle

```java
Thread task = Thread.startVirtualThread(() -> System.out.println("Work"));
task.join();
```

**ចំណាំ៖** ofVirtual().name(...).unstarted(...) អាចកំណត់មុន start។ Virtual Threads ជា daemon ដូច្នេះត្រូវរង់ចាំ/គ្រប់គ្រង lifecycle។

### 22.2. Per-task Executor

```java
try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
    Future<String> task = executor.submit(() -> "Ready");
    System.out.println(task.get());
}
```

**និយមន័យ៖** Thread ថ្មីសម្រាប់ Task មួយ មិនមែន Fixed Pool។ Shared State នៅតែត្រូវការការពារ។

### 22.3. Resource Limits

```java
permits.acquire();
try { useResource(); }
finally { permits.release(); }
```

**និយមន័យ៖** Semaphore កំណត់អ្នកចូលប្រើធនធាន; release តែក្រោយ acquire ជោគជ័យ។ វាមិនកំណត់ចំនួន Tasks ដែលបាន submit ទាំងមូលទេ។

### 22.4. Cancellation និង Pinning

```java
task.cancel(true); // Executor Future: request interruption, task must cooperate
```

**ចំណាំ៖** Pinning ពេល blocking ក្នុង synchronized អាចកើតក្នុង Java 21; runtime ថ្មីអាចខុស។ --release 21 មិនប្ដូរ runtime behavior។ កុំកាន់ lock ខណៈ slow I/O ដោយមិនគិត។

### 22.5. Stage 4 Review

**ចំណុចគន្លឹះ៖** Memory/GC, Threads, Shared State, Executor/Future, CompletableFuture និង Virtual Threads មានកូដរួច។ Future សម្រាប់ result; CompletableFuture សម្រាប់ composition; virtual threads សម្រាប់ waiting concurrency; shared locks/atomics សម្រាប់ invariants។ គ្មានមួយណាជំនួស DB transactions ឬ durable job system។

**កូដ៖** runtime/virtualthreads; README មានតារាងជ្រើសរើស និងកំហុសត្រូវរំលឹក។ ការអនុវត្តដោយអ្នករៀនមិនទាន់បញ្ជាក់ថាបញ្ចប់។

## 23. Dependency, Coupling/Cohesion និង Constructor Injection

**និយមន័យ៖** រៀបចំការងារ និងការពឹងគ្នារបស់ Classes ដើម្បីងាយកែ និងសាកល្បងក្នុង Spring Boot។

### 23.1. Dependency

**និយមន័យ៖** សមាសភាគដែល Class មួយត្រូវការប្រើដើម្បីធ្វើការ។

```java
private final NotificationService notifications;
```

**ឧទាហរណ៍៖** NotificationService ជា Dependency របស់ OrderService។

### 23.2. Coupling និង Cohesion

**និយមន័យ៖** Coupling ជាកម្រិតពឹងគ្នា; Cohesion ជាកម្រិតដែលការងារក្នុង Class ទាក់ទងគ្នា។

```java
notifications.send(recipient, "Order " + orderId + " confirmed");
```

**ចំណាំ៖** Service រៀបចំសារ; provider ផ្ញើ។ កុំដាក់ HTTP/SQL/email details ទាំងអស់ក្នុង Controller។ High cohesion មិនមែន Method មួយក្នុង Class មួយទេ។

### 23.3. Constructor Injection

**និយមន័យ៖** ផ្ដល់ Dependency ពីខាងក្រៅតាម Constructor ជំនួសបង្កើត provider ជាប់ខាងក្នុង។

```java
public OrderService(NotificationService notifications) {
    this.notifications = Objects.requireNonNull(notifications);
}
```

**ការប្រើប្រាស់៖** final field, dependencies ច្បាស់ និងងាយផ្ដល់ Fake។ មិនត្រូវការ Spring ដើម្បីធ្វើ DI។

### 23.4. Contract និង Test Fake

**និយមន័យ៖** Interface កំណត់កិច្ចសន្យា; injection ឱ្យអ្នកខាងក្រៅជ្រើស implementation។

```java
OrderService orders = new OrderService(new ConsoleNotification());
// ក្នុង Test: new OrderService(fakeNotification)
```

**ចំណាំ៖** Interface មួយមុខមិនធ្វើឱ្យងាយផ្ដល់ Fake បើ Service នៅតែ new provider ខាងក្នុង។ Concrete-class injection ក៏ប្រើបាន; មិនត្រូវការ Interface សម្រាប់គ្រប់ Service។

### 23.5. Spring Boot Responsibilities

**និយមន័យ៖** Controller គ្រប់គ្រង HTTP; Service គ្រប់គ្រង business workflow; Repository ចូលប្រើទិន្នន័យ។

```java
// Controller -> Service -> Repository
// Composition root ឬ Spring container ជាអ្នកភ្ជាប់ dependencies
```

**ចំណុចគន្លឹះ៖** បែងចែកទំនួលខុសត្រូវមានន័យ; កុំបង្កើត layers ទទេ។ DI មិនធានា thread safety/immutability។ Circular dependencies ឬ Constructor ធំពេកអាចជាសញ្ញាត្រូវពិនិត្យការរចនាឡើងវិញ។
**កូដ៖** design/dependencies; DependencyChecks ប្រើ Fake ដើម្បីពិនិត្យ Message ដោយគ្មានការផ្ញើ Email ពិត។

## 24. SOLID សម្រាប់ Spring Boot

**និយមន័យ៖** គោលការណ៍រចនា ៥ សម្រាប់ភាពងាយកែ សាកល្បង និងថែទាំ; មិនមែនបញ្ជីបង្កើត Classes ឱ្យច្រើន។

### 24.1. SRP — Single Responsibility

**និយមន័យ៖** Class មានទំនួលខុសត្រូវស៊ីសង្វាក់គ្នា និងហេតុផលផ្លាស់ប្ដូរមួយប្រភេទសំខាន់។

```java
// CheckoutService: quote workflow
// InMemoryProducts: data access
// ShippingPolicy: shipping calculation
```

**ចំណាំ៖** មិនមែន Class មួយ Method មួយ; Controller មិនគួរលាយ HTTP/SQL/Email details ទាំងអស់។

### 24.2. OCP — Open/Closed

**និយមន័យ៖** ពង្រីក Behavior តាមចំណុចប្រែប្រួល ដោយកាត់បន្ថយការកែ Logic មានស្ថិរភាព។

```java
CheckoutService standard = new CheckoutService(reader, new StandardShipping());
CheckoutService express = new CheckoutService(reader, new ExpressShipping());
```

**ចំណាំ៖** Checkout logic ដដែល; wiring អាចកែ។ មិនមែនកូដចាស់ហាមកែ ឬទាយគ្រប់ variation អនាគត។

### 24.3. LSP — Liskov Substitution

**និយមន័យ៖** Implementations ត្រូវអាចជំនួសគ្នាដោយគោរព behavior contract មិនមែន signature តែប៉ុណ្ណោះ។

```java
Optional<Product> findByCode(String code);
// Missing product -> Optional.empty(), never null
```

**ចំណាំ៖** Return null បំពានកិច្ចសន្យាខាងលើ ហើយធ្វើឱ្យ caller បរាជ័យ។ Fake ក្នុង Test ត្រូវគោរពកិច្ចសន្យាដូច implementation ពិត។

### 24.4. ISP — Interface Segregation

**និយមន័យ៖** អ្នកប្រើកិច្ចសន្យាមិនគួរពឹងលើមុខងារដែលមិនត្រូវការ។

```java
interface ProductReader { Optional<Product> findByCode(String code); }
interface ProductWriter { void save(Product product); }
```

**ចំណាំ៖** Checkout ទទួល Reader ប៉ុណ្ណោះ; មិនបង្ខំបំបែកគ្រប់ Interface ទៅ Method មួយ។

### 24.5. DIP — Dependency Inversion

**និយមន័យ៖** Business Logic និង external details ពឹងលើ Abstractions ដែលមានអត្ថន័យ។

```java
CheckoutService(ProductReader products, ShippingPolicy shipping) { ... }
```

**ចំណាំ៖** DIP ជាគោលការណ៍ទិសដៅ dependencies; DI ជាវិធីផ្ដល់ dependencies។ Constructor Injection មួយមុខមិនធានា DIP ទេ។

**ចំណុចគន្លឹះ៖** ផ្ដោត SRP/DIP; ពង្រីកតាមបញ្ហាពិត; កុំ interfaces/layers ទទេ ឬការរចនាធំពេក។
**កូដ៖** design/solid; SolidChecks ពិនិត្យ reader/policy contracts និង quote workflow។

## 25. Practical Design Patterns

**និយមន័យ៖** គំរូរចនាសម្រាប់បញ្ហាដែលកើតញឹកញាប់ មិនមែន Library ឬកាតព្វកិច្ចប្រើគ្រប់ Feature។

### 25.1. Strategy

**និយមន័យ៖** ប្ដូររបៀបអនុវត្តតាមកិច្ចសន្យារួម។

```java
ShippingPolicy policy = new ExpressShipping();
long fee = policy.feeCents(500);
```

**ការប្រើប្រាស់៖** Payment, Shipping, Discount។ កូដថ្មី reuse Strategies ក្នុង design/solid។

### 25.2. Factory/Resolver

**និយមន័យ៖** ប្រមូលការបង្កើត ឬជ្រើស Object នៅទីតាំងច្បាស់។ Resolver នេះជ្រើស Objects ដែលបានបង្កើតរួច។

```java
ShippingPolicy policy = resolver.resolve(ShippingResolver.Type.EXPRESS);
```

**ចំណាំ៖** Resolver ជ្រើស; Strategy គណនា។ Spring អាចបង្កើត Beans ប៉ុន្តែ Enum-key map ត្រូវ Configuration របស់យើង។ មិនមែន Abstract Factory/Factory Method ពេញលេញ។

### 25.3. Builder

**និយមន័យ៖** ប្រមូល Parameters ជាជំហាន រួច build បង្កើត Object។

```java
ReportOptions options = ReportOptions.builder().title("Sales").maxRows(50).build();
```

**ចំណាំ៖** Constructor រក្សា Validation ដើម្បីការពារទាំង Builder និងការបង្កើតផ្ទាល់។ Builder Return this សម្រាប់ chaining; មិនចែករំលែក mutable Builder រវាង Requests។

### 25.4. Patterns ដែលគ្រាន់តែស្គាល់

**និយមន័យ៖** Adapter បម្លែង API; Decorator រុំបន្ថែម Behavior; Observer ចែក Events; Singleton គ្រប់គ្រង Instance តាម scope រចនា។

```java
// Spring singleton scope: per container and bean definition, not globally one JVM instance.
```

**ចំណុចគន្លឹះ៖** ប្រើតាមតម្រូវការពិត; មិនត្រូវមាន Builder ឬ Strategy សម្រាប់គ្រប់ Class។
**កូដ៖** design/patterns; PatternsChecks ផ្ទៀងផ្ទាត់កិច្ចសន្យា និង Validation ទាំងពីរផ្លូវ។

## 26. Maven សម្រាប់ Spring Boot

**និយមន័យ៖** គ្រប់គ្រង Dependencies និង Build តាម pom.xml។ មេរៀនពិត៖ docs/MAVEN_LESSON.md។

### 26.1. Coordinates និង Dependencies

**និយមន័យ៖** groupId/artifactId/version សម្គាល់ Artifact; dependencies បន្ថែម Libraries; transitive dependencies មកតាម Libraries ផ្សេង។

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

### 26.2. Scopes, Parent និង BOM

**និយមន័យ៖** compile លំនាំដើម; runtime សម្រាប់ Run; test សម្រាប់ Tests; provided អាស្រ័យ Runtime/Packaging context។ Parent ផ្ដល់ Configuration; BOM គ្រប់គ្រង Versions; Starter ប្រមូល Dependencies សម្រាប់ Feature។

```xml
<scope>test</scope>
```

**ចំណាំ៖** dependencyManagement មិនបន្ថែម Library ដោយខ្លួនឯង។ Packaging Plugin អាចប៉ះពាល់ការដាក់ Dependencies ក្នុង Artifact។

### 26.3. Wrapper និង Lifecycle

**និយមន័យ៖** Wrapper កំណត់ Maven Version មិនមែន JDK។ verify រួម compile/test/package មុនវាតាម Plugin Configuration។

```sh
./mvnw --version
./mvnw -Pmaven-lesson verify
```

**ចំណាំ៖** clean Lifecycle ដាច់ដោយឡែក; install ទៅ Local Artifact Repo; deploy ទៅ Remote Artifact Repo មិនចាប់ផ្ដើម Server។

### 26.4. Plugins, Profiles និង Diagnostics

**និយមន័យ៖** Plugin ធ្វើការងារ Build; Profile ជ្រើស Configuration; effective-pom បង្ហាញ Model ដែល Maven ប្រើ។

```sh
./mvnw dependency:tree
./mvnw help:effective-pom
```

**ចំណាំ៖** MavenLessonTest ជា JUnit Test ដែល Surefire ស្គាល់; standalone Checks.main មិន Run ស្វ័យប្រវត្តិ។ Profile មេរៀនធ្វើ isolated test/package មិនជំនួស DB integration test។

**លទ្ធផល៖** Lesson verify ជោគជ័យ; Default contextLoads បរាជ័យពេល DB/JPA initialize។ មិនបញ្ជាក់ថា Server Run បានដោយសារតែ JAR Build បានទេ។

## ផ្នែកបន្ទាប់ក្នុងផែនការ — មិនទាន់បានរៀនពេញលេញ

equals/hashCode លម្អិត និង Immutability (អ្នករៀនបានស្នើរំលងបណ្ដោះអាសន្ន)។ បន្ទាប់ពី JVM/Memory៖ Threads/Concurrency → Design/Tools → Web/Database → Spring Core → Spring Boot → Backend API → JPA/Hibernate → Security/Testing → Deployment/Operations។

មេរៀនថ្មីនីមួយៗនឹងបន្ថែមនិយមន័យ Syntax ឧទាហរណ៍ ការប្រើប្រាស់ និងចំណុចគន្លឹះ តាមទម្រង់លេខធំ/លេខរងដូចឯកសារនេះ។
