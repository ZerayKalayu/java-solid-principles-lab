# Java SOLID Principles Lab

A plain Java 21, Maven-based study project that teaches the five SOLID principles through small, runnable scenarios. Each principle has two scenarios, and every scenario ships in two versions: a `BAD` version that intentionally violates the principle and a `GOOD` version that refactors the design. The goal is to learn SOLID from real code you can compile, run, and modify, not from abstract definitions alone.

## Table of Contents

- [What SOLID Is](#what-solid-is)
- [How to Use This Repo](#how-to-use-this-repo)
- [Project Structure](#project-structure)
- [SRP - Single Responsibility Principle](#srp---single-responsibility-principle)
  - [Scenario: Checkout](#srp-scenario-checkout)
  - [Scenario: Payroll](#srp-scenario-payroll)
- [OCP - Open/Closed Principle](#ocp---openclosed-principle)
  - [Scenario: Discount](#ocp-scenario-discount)
  - [Scenario: Export](#ocp-scenario-export)
- [LSP - Liskov Substitution Principle](#lsp---liskov-substitution-principle)
  - [Scenario: Payment](#lsp-scenario-payment)
  - [Scenario: Storage](#lsp-scenario-storage)
- [ISP - Interface Segregation Principle](#isp---interface-segregation-principle)
  - [Scenario: Gateway](#isp-scenario-gateway)
  - [Scenario: Printer](#isp-scenario-printer)
- [DIP - Dependency Inversion Principle](#dip---dependency-inversion-principle)
  - [Scenario: Order](#dip-scenario-order)
  - [Scenario: Registration](#dip-scenario-registration)
- [How the Principles Work Together](#how-the-principles-work-together)
- [Cheat Sheet](#cheat-sheet)
- [Cross-Reference Table](#cross-reference-table)
- [Study Plan](#study-plan)
- [Notes and Limitations](#notes-and-limitations)
- [References](#references)

## What SOLID Is

SOLID is a set of five object-oriented design principles popularized by Robert C. Martin. They are not rules to apply everywhere; they are pressure tests that help you decide whether a design will be easy or painful to change.

| Principle | One-line definition | Question it answers |
|---|---|---|
| **S** - Single Responsibility Principle | A class should have one reason to change. | "Why would this class need to be edited?" |
| **O** - Open/Closed Principle | Software entities should be open for extension but closed for modification. | "Can I add behavior without editing stable code?" |
| **L** - Liskov Substitution Principle | Subtypes must be usable through the base type without breaking expectations. | "Can I safely replace this type with its subtype?" |
| **I** - Interface Segregation Principle | Clients should not be forced to depend on methods they do not use. | "Is this interface forcing dummy implementations?" |
| **D** - Dependency Inversion Principle | High-level policy should depend on abstractions, not concrete details. | "Can I swap infrastructure without rewriting business logic?" |

## How to Use This Repo

### Requirements

- Java 21
- Maven 3.9+ (the project was verified with Maven 3.9.12)
- PowerShell examples below assume Windows; the Java commands work the same on other platforms with path separators adjusted.

### Build

```powershell
mvn -q -DskipTests compile
```

### Run everything

The root entry point is `com.yarez.solid.Main`. It currently prints a welcome message. Each scenario has its own `Main` class, which is the primary way to run and compare the BAD and GOOD behavior.

```powershell
java -cp target/classes com.yarez.solid.Main
```

### Run a single scenario

Run any scenario by its fully qualified `Main` class name. For example, the BAD SRP checkout scenario:

```powershell
java -cp target/classes com.yarez.solid.BAD.SRP.checkout.Main
```

Run its GOOD counterpart:

```powershell
java -cp target/classes com.yarez.solid.GOOD.SRP.checkout.Main
```

### How to read the bad/good layout

- `src/main/java/com/yarez/solid/BAD/<principle>/<scenario>/` contains the violating design.
- `src/main/java/com/yarez/solid/GOOD/<principle>/<scenario>/` contains the refactored design.
- Each scenario package has its own `Main.java`.
- BAD classes that violate a principle include a Javadoc comment beginning with `VIOLATES ...`, describing the smell and the pain.

### Suggested study order

1. Read the BAD scenario class and its `VIOLATES` comment.
2. Run the BAD `Main` and observe the behavior.
3. Read the GOOD version and compare the structure.
4. Run the GOOD `Main` and confirm the observable behavior.
5. Try one of the exercises in [Study Plan](#study-plan).

A good progression through the principles is SRP -> OCP -> LSP -> ISP -> DIP, because each principle builds on the previous design pressure.

## Project Structure

```text
java-solid-principles-lab/
├── .gitignore
├── LICENSE
├── pom.xml
├── README.md
└── src/main/java/com/yarez/solid/
    ├── Main.java                          # Root entry point (welcome message)
    ├── BAD/
    │   ├── SRP/
    │   │   ├── checkout/                  # One class does validation, pricing, DB, email, invoice
    │   │   └── payroll/                   # Employee entity calculates, saves, and reports
    │   ├── OCP/
    │   │   ├── discount/                  # if/else chain for customer types
    │   │   └── export/                    # switch for export formats
    │   ├── LSP/
    │   │   ├── payment/                   # GiftCardPayment breaks refund contract
    │   │   └── storage/                   # ReadOnlyStorage breaks write contract
    │   ├── ISP/
    │   │   ├── gateway/                   # Fat payment gateway interface
    │   │   └── printer/                   # Fat machine interface
    │   └── DIP/
    │       ├── order/                     # OrderService new's Stripe and SMTP
    │       └── registration/              # UserRegistration new's repo, hasher, clock
    └── GOOD/
        ├── SRP/
        │   ├── checkout/                  # Validator, pricing, repository, notifier, invoice, orchestrator
        │   └── payroll/                   # Employee record + calculator + repository + report
        ├── OCP/
        │   ├── discount/                  # DiscountPolicy implementations + calculator registry
        │   └── export/                    # Exporter implementations + export service registry
        ├── LSP/
        │   ├── payment/                   # Payable/Refundable split + RefundService
        │   └── storage/                   # ReadableStorage/WritableStorage split
        ├── ISP/
        │   ├── gateway/                   # Small capability interfaces per gateway feature
        │   └── printer/                   # Printer/DocumentScanner/FaxSender split
        └── DIP/
            ├── order/                     # PaymentPort/NotificationPort + adapters
            └── registration/              # Repository/hasher/clock injected abstractions
```

## SRP - Single Responsibility Principle

**Definition in plain words:** A class should have one reason to change. SRP is not "a class should do only one thing" in a tiny mechanical sense; it means a class should own one business responsibility, so one kind of change does not ripple through unrelated code.

**Typical symptom:** You open a class to change pricing and realize it also contains SQL, email text, report formatting, or validation. A small change in one concern risks breaking another.

### SRP Scenario: Checkout

**Scenario:** An order checkout flow validates input, calculates a discounted total, saves the order, sends confirmation, and prints an invoice.

#### BAD

File: `src/main/java/com/yarez/solid/BAD/SRP/checkout/OrderService.java`

```java
/**
 * VIOLATES SRP: validation, pricing, persistence, email and invoicing all live in one class.
 * Pain: a new tax rule, a new email wording and a DB schema change all edit this same file,
 * so unrelated changes collide and every change risks breaking the other responsibilities.
 */
public class OrderService {

    public void placeOrder(String email, List<OrderItem> items) {
        // 1. validation
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order has no items");
        }

        // 2. pricing
        double total = 0;
        for (OrderItem i : items) {
            total += i.quantity() * i.unitPrice();
        }
        if (total > 100) {
            total = total * 0.90;
        }

        // 3. persistence
        System.out.printf("[DB] Saved order for %s, total %.2f%n", email, total);

        // 4. notification
        System.out.printf("[EMAIL] To %s: your order total is %.2f%n", email, total);

        // 5. invoice
        System.out.printf("[INVOICE] %s | items=%d | total=%.2f%n", email, items.size(), total);
    }
}
```

**What violates SRP:** `OrderService` owns five reasons to change: validation rules, pricing rules, persistence format, email wording, and invoice format.

**What hurts when requirements change:** A tax rule change touches the same method as an email template change. Tests around pricing can break because someone edited the invoice line. Code review becomes risky because unrelated concerns share one file.

#### GOOD

Files: `src/main/java/com/yarez/solid/GOOD/SRP/checkout/`

```java
/** Reason to change: validation rules. */
public class OrderValidator {
    public void validate(String email, List<OrderItem> items) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order has no items");
        }
    }
}
```

```java
/** Reason to change: pricing and discount rules. */
public class PricingService {
    public double total(List<OrderItem> items) {
        double total = 0;
        for (OrderItem i : items) {
            total += i.quantity() * i.unitPrice();
        }
        return total > 100 ? total * 0.90 : total;
    }
}
```

```java
/** Only orchestrates the steps; each step is owned by its own class. */
public class OrderService {
    private final OrderValidator validator;
    private final PricingService pricing;
    private final OrderRepository repository;
    private final OrderNotifier notifier;
    private final InvoiceGenerator invoices;

    public OrderService(OrderValidator validator, PricingService pricing, OrderRepository repository,
                        OrderNotifier notifier, InvoiceGenerator invoices) {
        this.validator = validator;
        this.pricing = pricing;
        this.repository = repository;
        this.notifier = notifier;
        this.invoices = invoices;
    }

    public void placeOrder(String email, List<OrderItem> items) {
        validator.validate(email, items);
        Order order = new Order(email, items, pricing.total(items));
        repository.save(order);
        notifier.confirm(order);
        invoices.print(order);
    }
}
```

**What changed structurally:** Validation, pricing, persistence, notification, and invoice generation moved into focused classes. `OrderService` became an orchestrator that coordinates collaborators. The `Order` record carries the computed result between steps.

**Why the pain disappears:** A pricing change stays in `PricingService`. An email wording change stays in `OrderNotifier`. The orchestration flow is still visible in one place, but responsibilities are no longer tangled inside one method.

#### Before/After

| Concern | BAD | GOOD |
|---|---|---|
| Validation | `OrderService.placeOrder` | `OrderValidator` |
| Pricing | `OrderService.placeOrder` | `PricingService` |
| Persistence | `OrderService.placeOrder` | `OrderRepository` |
| Notification | `OrderService.placeOrder` | `OrderNotifier` |
| Invoice | `OrderService.placeOrder` | `InvoiceGenerator` |
| New tax rule | Edit `OrderService` | Edit `PricingService` |
| New email channel | Edit `OrderService` | Edit/replace `OrderNotifier` |

#### Real console output

BAD (`com.yarez.solid.BAD.SRP.checkout.Main`):

```text
[DB] Saved order for alice@example.com, total 117.00
[EMAIL] To alice@example.com: your order total is 117.00
[INVOICE] alice@example.com | items=2 | total=117.00
```

GOOD (`com.yarez.solid.GOOD.SRP.checkout.Main`):

```text
[DB] Saved order for alice@example.com, total 117.00
[EMAIL] To alice@example.com: your order total is 117.00
[INVOICE] alice@example.com | items=2 | total=117.00
```

The observable behavior is the same. SRP improves the change structure, not the output.

#### Mermaid diagram (GOOD)

```mermaid
classDiagram
    class OrderService {
        +placeOrder(email, items)
    }
    class OrderValidator {
        +validate(email, items)
    }
    class PricingService {
        +total(items) double
    }
    class OrderRepository {
        +save(order)
    }
    class OrderNotifier {
        +confirm(order)
    }
    class InvoiceGenerator {
        +print(order)
    }
    class Order {
        +customerEmail String
        +items List~OrderItem~
        +total double
    }

    OrderService --> OrderValidator
    OrderService --> PricingService
    OrderService --> OrderRepository
    OrderService --> OrderNotifier
    OrderService --> InvoiceGenerator
    OrderService --> Order
```

### SRP Scenario: Payroll

**Scenario:** An employee's pay is calculated with overtime, saved, and printed as a payslip.

#### BAD

File: `src/main/java/com/yarez/solid/BAD/SRP/payroll/Employee.java`

```java
/**
 * VIOLATES SRP: the Employee entity calculates pay, talks to the database and renders reports.
 * Pain: overtime policy, DB schema and payslip layout each force an edit to Employee.
 */
public class Employee {
    private final String name;
    private final double hourlyRate;
    private final double hoursWorked;

    public Employee(String name, double hourlyRate, double hoursWorked) {
        this.name = name;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double calculatePay() {
        double regular = Math.min(hoursWorked, 160);
        double overtime = Math.max(0, hoursWorked - 160);
        return regular * hourlyRate + overtime * hourlyRate * 1.5;
    }

    public void saveToDb() {
        System.out.printf("[DB] Saved employee %s%n", name);
    }

    public void exportReport() {
        System.out.printf("[PAYSLIP] %s | hours=%.1f | pay=%.2f%n", name, hoursWorked, calculatePay());
    }
}
```

**What violates SRP:** The domain entity is also a payroll calculator, repository, and report renderer.

**What hurts when requirements change:** A payslip format change forces you to edit `Employee`. A new overtime rule forces you to edit `Employee`. Persistence changes also force you to edit `Employee`. The class becomes a magnet for unrelated edits.

#### GOOD

Files: `src/main/java/com/yarez/solid/GOOD/SRP/payroll/`

```java
/** Pure data: no behaviour that depends on pay rules, storage or reporting. */
public record Employee(String name, double hourlyRate, double hoursWorked) {}
```

```java
/** Reason to change: pay and overtime rules. */
public class PayCalculator {
    public double calculate(Employee e) {
        double regular = Math.min(e.hoursWorked(), 160);
        double overtime = Math.max(0, e.hoursWorked() - 160);
        return regular * e.hourlyRate() + overtime * e.hourlyRate() * 1.5;
    }
}
```

```java
/** Reason to change: payslip layout. */
public class PayslipReport {
    public void print(Employee e, double pay) {
        System.out.printf("[PAYSLIP] %s | hours=%.1f | pay=%.2f%n", e.name(), e.hoursWorked(), pay);
    }
}
```

**What changed structurally:** `Employee` became a plain data record. Pay calculation, persistence, and report formatting moved to dedicated classes.

**Why the pain disappears:** Each class has one reason to change. You can test pay rules without a database or report format, and you can change the payslip layout without touching overtime logic.

#### Before/After

| Concern | BAD | GOOD |
|---|---|---|
| Employee data | `Employee` fields | `Employee` record |
| Overtime/pay rules | `Employee.calculatePay` | `PayCalculator` |
| Persistence | `Employee.saveToDb` | `EmployeeRepository` |
| Payslip layout | `Employee.exportReport` | `PayslipReport` |
| Change overtime rule | Edit `Employee` | Edit `PayCalculator` |

#### Real console output

BAD (`com.yarez.solid.BAD.SRP.payroll.Main`):

```text
[DB] Saved employee Selam
[PAYSLIP] Selam | hours=170.0 | pay=3500.00
```

GOOD (`com.yarez.solid.GOOD.SRP.payroll.Main`):

```text
[DB] Saved employee Selam
[PAYSLIP] Selam | hours=170.0 | pay=3500.00
```

#### Mermaid diagram (GOOD)

```mermaid
classDiagram
    class Employee {
        +name String
        +hourlyRate double
        +hoursWorked double
    }
    class PayCalculator {
        +calculate(e) double
    }
    class EmployeeRepository {
        +save(e)
    }
    class PayslipReport {
        +print(e, pay)
    }

    PayCalculator --> Employee
    EmployeeRepository --> Employee
    PayslipReport --> Employee
```

### SRP Trade-offs

- **Cost:** More classes and more wiring. For a tiny script, splitting every concern can feel heavier than the problem.
- **When not to apply:** Do not extract classes before there is a real reason to change. If a class is small, stable, and has one clear owner, extra abstractions add navigation cost without reducing risk.
- **In this code:** The GOOD checkout design has six classes instead of one. That is worthwhile because validation, pricing, persistence, notification, and invoicing are realistic independent change axes.

### SRP Common Mistakes and Interview Questions

1. **Is SRP "one method per class"?** No. A class can have several methods if they serve the same responsibility and change for the same reason.
2. **How do I find a responsibility?** Ask "who would request this change?" Pricing, persistence, reporting, and validation usually have different change owners.
3. **Does SRP mean I must create interfaces for everything?** No. SRP can be satisfied with plain classes. Interfaces become useful when you also need substitution or inversion.
4. **Why does the GOOD SRP code look like more work?** Because it makes change cheaper later. The upfront cost is a few small classes; the payoff is lower regression risk.
5. **What is a smell that SRP is missing?** A class with imports or methods spanning UI, database, business rules, and formatting is a strong signal.

## OCP - Open/Closed Principle

**Definition in plain words:** You should be able to add new behavior by extending the system, not by editing existing, stable logic.

**Typical symptom:** Every new feature means adding another `if`, `else if`, or `switch` case in the same method. The class grows, and old behavior is at risk every time.

### OCP Scenario: Discount

**Scenario:** The system calculates a final price based on customer type: regular, VIP, or student.

#### BAD

File: `src/main/java/com/yarez/solid/BAD/OCP/discount/DiscountCalculator.java`

```java
/**
 * VIOLATES OCP: every new customer type (SENIOR, EMPLOYEE, ...) means editing this method.
 * Pain: existing, tested code is modified on each requirement, so regressions creep in.
 */
public class DiscountCalculator {

    public double finalPrice(String customerType, double total) {
        if ("VIP".equals(customerType)) {
            return total * 0.80;
        } else if ("STUDENT".equals(customerType)) {
            return total * 0.90;
        } else {
            return total;
        }
    }
}
```

**What violates OCP:** Adding `SENIOR` or `EMPLOYEE` requires editing `finalPrice`.

**What hurts when requirements change:** The same method accumulates every discount rule. A bug fix or new rule can accidentally affect existing customer types.

#### GOOD

Files: `src/main/java/com/yarez/solid/GOOD/OCP/discount/`

```java
public interface DiscountPolicy {
    String customerType();
    double apply(double total);
}
```

```java
/** Closed for modification: new discounts never touch this class. */
public class DiscountCalculator {
    private final Map<String, DiscountPolicy> policies = new HashMap<>();

    public DiscountCalculator(List<DiscountPolicy> policyList) {
        for (DiscountPolicy p : policyList) {
            policies.put(p.customerType(), p);
        }
    }

    public double finalPrice(String customerType, double total) {
        DiscountPolicy policy = policies.get(customerType);
        return policy == null ? total : policy.apply(total);
    }
}
```

```java
// To add SENIOR: write SeniorDiscount implements DiscountPolicy, then add ONE line here.
DiscountCalculator calculator = new DiscountCalculator(List.of(
        new RegularDiscount(), new VipDiscount(), new StudentDiscount()));
```

**What changed structurally:** Each discount rule is a class implementing `DiscountPolicy`. `DiscountCalculator` selects a policy by key and delegates. New behavior is added by creating a new class and registering it at the composition root.

**Why the pain disappears:** Existing policy classes remain untouched when a new discount type is added. The calculator's branching logic is replaced by lookup and delegation.

#### Before/After

| Change | BAD | GOOD |
|---|---|---|
| Add `SENIOR` discount | Edit `DiscountCalculator.finalPrice` | Add `SeniorDiscount` class; register it in `Main` |
| Fix VIP rule | Edit shared `if/else` method | Edit `VipDiscount` only |
| Risk to existing types | High, same method | Low, isolated class |

#### Real console output

BAD (`com.yarez.solid.BAD.OCP.discount.Main`):

```text
REGULAR -> 200.00
VIP -> 160.00
STUDENT -> 180.00
```

GOOD (`com.yarez.solid.GOOD.OCP.discount.Main`):

```text
REGULAR -> 200.00
VIP -> 160.00
STUDENT -> 180.00
```

#### Mermaid diagram (GOOD)

```mermaid
classDiagram
    class DiscountPolicy {
        <<interface>>
        +customerType() String
        +apply(total) double
    }
    class DiscountCalculator {
        -policies Map~String, DiscountPolicy~
        +finalPrice(customerType, total) double
    }
    class RegularDiscount
    class VipDiscount
    class StudentDiscount

    DiscountPolicy <|.. RegularDiscount
    DiscountPolicy <|.. VipDiscount
    DiscountPolicy <|.. StudentDiscount
    DiscountCalculator --> DiscountPolicy
```

### OCP Scenario: Export

**Scenario:** A report exporter formats rows as CSV, JSON, or TXT.

#### BAD

File: `src/main/java/com/yarez/solid/BAD/OCP/export/ReportExporter.java`

```java
/**
 * VIOLATES OCP: supporting XML or PDF means adding another case to this switch.
 * Pain: the class grows forever and every format change risks the others.
 */
public class ReportExporter {

    public String export(String format, List<String> rows) {
        return switch (format) {
            case "CSV" -> String.join(",", rows);
            case "JSON" -> rows.stream().map(r -> "\"" + r + "\"").collect(Collectors.joining(",", "[", "]"));
            case "TXT" -> String.join(" | ", rows);
            default -> throw new IllegalArgumentException("Unsupported format: " + format);
        };
    }
}
```

**What violates OCP:** Every new format requires modifying the switch.

**What hurts when requirements change:** XML, PDF, or Markdown support means editing the same class. Formatting logic for different outputs accumulates in one place.

#### GOOD

Files: `src/main/java/com/yarez/solid/GOOD/OCP/export/`

```java
public interface Exporter {
    String format();
    String export(List<String> rows);
}
```

```java
/** Closed for modification: new formats are new Exporter classes, registered at the composition root. */
public class ExportService {
    private final Map<String, Exporter> exporters = new HashMap<>();

    public ExportService(List<Exporter> exporterList) {
        for (Exporter e : exporterList) {
            exporters.put(e.format(), e);
        }
    }

    public String export(String format, List<String> rows) {
        Exporter exporter = exporters.get(format);
        if (exporter == null) {
            throw new IllegalArgumentException("Unsupported format: " + format);
        }
        return exporter.export(rows);
    }
}
```

**What changed structurally:** Each format implements `Exporter`. `ExportService` delegates to the registered exporter. `Main` acts as the composition root.

**Why the pain disappears:** Adding XML means creating `XmlExporter` and registering it. Existing CSV/JSON/TXT classes are untouched.

#### Before/After

| Change | BAD | GOOD |
|---|---|---|
| Add XML export | Edit `ReportExporter` switch | Add `XmlExporter`; register it in `Main` |
| Change JSON formatting | Edit shared switch | Edit `JsonExporter` only |
| Unsupported format | `default` in same class | Lookup failure in `ExportService` |

#### Real console output

BAD (`com.yarez.solid.BAD.OCP.export.Main`):

```text
[CSV] Alice,Bob,Carol
[JSON] ["Alice","Bob","Carol"]
[TXT] Alice | Bob | Carol
```

GOOD (`com.yarez.solid.GOOD.OCP.export.Main`):

```text
[CSV] Alice,Bob,Carol
[JSON] ["Alice","Bob","Carol"]
[TXT] Alice | Bob | Carol
```

#### Mermaid diagram (GOOD)

```mermaid
classDiagram
    class Exporter {
        <<interface>>
        +format() String
        +export(rows) String
    }
    class ExportService {
        -exporters Map~String, Exporter~
        +export(format, rows) String
    }
    class CsvExporter
    class JsonExporter
    class TxtExporter

    Exporter <|.. CsvExporter
    Exporter <|.. JsonExporter
    Exporter <|.. TxtExporter
    ExportService --> Exporter
```

### OCP Trade-offs

- **Cost:** You introduce interfaces and registration/wiring. For a stable set of two cases that will never grow, a switch can be simpler.
- **When not to apply:** Do not create an abstraction for a variation that is speculative. OCP is most useful at known extension points: payment methods, export formats, discount policies, notification channels.
- **In this code:** The composition root still changes when you register a new policy/exporter. That is an acceptable, explicit wiring change; the key win is that existing business rules remain closed.

### OCP Common Mistakes and Interview Questions

1. **Does OCP mean never edit code?** No. You edit code to fix bugs or to wire new implementations. The goal is to avoid modifying stable behavior-rich classes for every extension.
2. **Is a `switch` always bad?** No. A switch is fine when the cases are closed and unlikely to grow. It becomes a smell when new requirements repeatedly add cases.
3. **Where does the new class get registered?** In a composition root or configuration point. In this repo, `Main` plays that role.
4. **How is OCP related to DIP?** OCP often uses abstractions so new implementations can be plugged in. Those abstractions are also the seam that DIP depends on.
5. **What is over-abstraction here?** Creating a policy interface for a rule that is truly fixed and local can add indirection without reducing change risk.

## LSP - Liskov Substitution Principle

**Definition in plain words:** If code works with a base type, it must also work with any subtype without surprises. A subtype can extend behavior, but it must not weaken the contract promised by the base type.

**Typical symptom:** A subtype throws `UnsupportedOperationException`, ignores input, or changes meaning in a way that makes callers add `instanceof` checks or try/catch guards.

### LSP Scenario: Payment

**Scenario:** Payments can be charged, and some payments can be refunded. Gift cards can be charged but not refunded.

#### BAD

Files: `src/main/java/com/yarez/solid/BAD/LSP/payment/`

```java
public abstract class Payment {
    public abstract void pay(double amount);
    public abstract void refund(double amount);
}
```

```java
/**
 * VIOLATES LSP: a GiftCardPayment cannot stand in for a Payment because refund() throws.
 * Pain: any code that calls payment.refund(...) on a Payment can crash at runtime.
 */
public class GiftCardPayment extends Payment {
    @Override public void pay(double amount) { System.out.printf("Gift card paid %.2f%n", amount); }
    @Override public void refund(double amount) {
        throw new UnsupportedOperationException("Gift cards cannot be refunded");
    }
}
```

```java
for (Payment p : payments) {
    p.pay(50.0);
    try {
        p.refund(50.0);
    } catch (UnsupportedOperationException e) {
        System.out.println("CRASH: " + e.getMessage());
    }
}
```

**What violates LSP:** `Payment` promises `refund()`, but `GiftCardPayment` cannot honor that promise. A caller holding a `Payment` cannot safely substitute a gift card.

**What hurts when requirements change:** Every caller must defensively handle unsupported refunds, or inspect concrete types. The base abstraction becomes untrustworthy.

#### GOOD

Files: `src/main/java/com/yarez/solid/GOOD/LSP/payment/`

```java
public interface Payable {
    void pay(double amount);
}

/** Only types that really support refunds promise it. */
public interface Refundable extends Payable {
    void refund(double amount);
}
```

```java
public class GiftCardPayment implements Payable {
    @Override public void pay(double amount) { System.out.printf("Gift card paid %.2f%n", amount); }
}
```

```java
/** Accepts only Refundable, so passing a gift card is a compile-time error, not a runtime crash. */
public class RefundService {
    public void refund(Refundable payment, double amount) {
        payment.refund(amount);
    }
}
```

**What changed structurally:** The capability to refund is separated from the capability to pay. `GiftCardPayment` implements only `Payable`. `RefundService` accepts only `Refundable`.

**Why the pain disappears:** Invalid refund attempts move from runtime to compile time. The type system now expresses the real contract.

#### Before/After

| Case | BAD | GOOD |
|---|---|---|
| Gift card pays | Works | Works (`Payable`) |
| Gift card refund | Compiles, then crashes | Does not compile against `RefundService` / `Refundable` |
| Caller safety | Needs try/catch or type checks | Enforced by type system |

#### Real console output

BAD (`com.yarez.solid.BAD.LSP.payment.Main`):

```text
Card paid 50.00
Card refunded 50.00
Gift card paid 50.00
CRASH: Gift cards cannot be refunded
```

GOOD (`com.yarez.solid.GOOD.LSP.payment.Main`):

```text
Card paid 50.00
Gift card paid 50.00
Card refunded 50.00
```

**Why the BAD CRASH appears:** The BAD design lets `Main` call `refund()` on every `Payment`. `GiftCardPayment` inherits that method but cannot fulfill it, so it throws `UnsupportedOperationException` at runtime. `Main` catches it and prints `CRASH: ...`.

**Why GOOD cannot produce that CRASH:** `GiftCardPayment` is not `Refundable`. The line `refunds.refund(gift, 50.0);` is commented in `Main` because it would not compile. The invalid state is rejected before the program runs.

#### Mermaid diagram (BAD)

```mermaid
classDiagram
    class Payment {
        <<abstract>>
        +pay(amount)
        +refund(amount)
    }
    class CardPayment
    class GiftCardPayment {
        +refund(amount) throws
    }
    Payment <|-- CardPayment
    Payment <|-- GiftCardPayment
```

#### Mermaid diagram (GOOD)

```mermaid
classDiagram
    class Payable {
        <<interface>>
        +pay(amount)
    }
    class Refundable {
        <<interface>>
        +refund(amount)
    }
    class CardPayment
    class GiftCardPayment
    class RefundService {
        +refund(payment, amount)
    }

    Payable <|-- Refundable
    Refundable <|.. CardPayment
    Payable <|.. GiftCardPayment
    RefundService --> Refundable
```

### LSP Scenario: Storage

**Scenario:** A backup routine writes a marker to any storage it receives. Some storage implementations are read-only.

#### BAD

Files: `src/main/java/com/yarez/solid/BAD/LSP/storage/`

```java
public class Storage {
    protected final Map<String, String> data = new HashMap<>();

    public String read(String key) { return data.get(key); }
    public void write(String key, String value) { data.put(key, value); }
}
```

```java
/**
 * VIOLATES LSP: strengthens the contract by refusing writes.
 * Pain: code written against Storage (e.g. a backup routine) crashes when given this subtype.
 */
public class ReadOnlyStorage extends Storage {
    public ReadOnlyStorage(Map<String, String> initial) {
        data.putAll(initial);
    }

    @Override
    public void write(String key, String value) {
        throw new UnsupportedOperationException("Storage is read-only");
    }
}
```

**What violates LSP:** `Storage` implies that `write` is valid. `ReadOnlyStorage` strengthens the precondition/restricts the contract by rejecting writes.

**What hurts when requirements change:** Any code that accepts `Storage` and writes to it may crash when a read-only implementation is introduced.

#### GOOD

Files: `src/main/java/com/yarez/solid/GOOD/LSP/storage/`

```java
public interface ReadableStorage {
    String read(String key);
}

public interface WritableStorage extends ReadableStorage {
    void write(String key, String value);
}
```

```java
public class ReadOnlyStorage implements ReadableStorage {
    private final Map<String, String> data;

    public ReadOnlyStorage(Map<String, String> initial) {
        this.data = Map.copyOf(initial);
    }

    @Override public String read(String key) { return data.get(key); }
}
```

```java
private static void saveMarker(WritableStorage storage) {
    storage.write("backup-marker", "done");
    System.out.println("Wrote marker to " + storage.getClass().getSimpleName());
}
```

**What changed structurally:** Read and write capabilities are modeled as separate interfaces. Read-only storage implements only `ReadableStorage`.

**Why the pain disappears:** A method that needs writes asks for `WritableStorage`. Read-only instances cannot be passed there.

#### Before/After

| Case | BAD | GOOD |
|---|---|---|
| Write to writable storage | Works | Works (`WritableStorage`) |
| Write to read-only storage | Compiles, then crashes | Does not compile in write-only API |
| Caller contract | Ambiguous | Explicit by type |

#### Real console output

BAD (`com.yarez.solid.BAD.LSP.storage.Main`):

```text
Wrote marker to Storage
CRASH in ReadOnlyStorage: Storage is read-only
```

GOOD (`com.yarez.solid.GOOD.LSP.storage.Main`):

```text
Wrote marker to InMemoryStorage
marker=done
config=v1
```

**Why the BAD CRASH appears:** `Main` treats both objects as `Storage` and calls `write`. `ReadOnlyStorage` overrides `write` to throw. The crash is a contract violation at runtime.

**Why GOOD cannot produce that CRASH:** `saveMarker` requires `WritableStorage`. Passing `ReadOnlyStorage` is commented out because it does not compile. The compiler prevents the bad substitution.

#### Mermaid diagram (GOOD)

```mermaid
classDiagram
    class ReadableStorage {
        <<interface>>
        +read(key) String
    }
    class WritableStorage {
        <<interface>>
        +write(key, value)
    }
    class InMemoryStorage
    class ReadOnlyStorage

    ReadableStorage <|-- WritableStorage
    WritableStorage <|.. InMemoryStorage
    ReadableStorage <|.. ReadOnlyStorage
```

### LSP Trade-offs

- **Cost:** You may end up with more interfaces and smaller types. That is good when contracts differ, but noisy when the split is artificial.
- **When not to apply:** Do not split interfaces mechanically. Only separate capabilities when a real subtype cannot honestly fulfill the base contract.
- **In this code:** The split is justified because refunds and writes are not universal capabilities. The type model now matches reality.

### LSP Common Mistakes and Interview Questions

1. **Is throwing `UnsupportedOperationException` always an LSP violation?** Not always, but in a subtype that claims a base contract, it is a strong smell. It means callers cannot rely on the base type.
2. **Can LSP be fixed by adding `if (payment instanceof GiftCardPayment)`?** That avoids the crash but makes the design worse. Callers become coupled to concrete types and the abstraction loses value.
3. **Is LSP only about inheritance?** No. It applies to interface implementations too. Any substitutable type must honor the contract.
4. **Why is compile-time prevention better here?** Because the invalid call is removed before deployment. Runtime guards are easy to forget.
5. **What's the difference between LSP and ISP?** LSP is about honoring a contract when substituting types. ISP is about not forcing clients to depend on oversized contracts. They often appear together.

## ISP - Interface Segregation Principle

**Definition in plain words:** Do not force a client to depend on methods it does not use. Prefer small, role-focused interfaces over fat "do everything" interfaces.

**Typical symptom:** Implementations contain empty methods, `false` returns, or `UnsupportedOperationException` because the interface is larger than the capability they actually have.

### ISP Scenario: Gateway

**Scenario:** Payment gateways can charge, but not all gateways support refund, card tokenization, 3DS verification, or report generation.

#### BAD

Files: `src/main/java/com/yarez/solid/BAD/ISP/gateway/`

```java
/**
 * VIOLATES ISP: one fat interface forces every gateway to implement features it may not have.
 * Pain: BankTransferGateway must stub methods with exceptions, and callers cannot tell what is safe to call.
 */
public interface PaymentGateway {
    void charge(double amount);
    void refund(double amount);
    String saveCard(String cardNumber);
    boolean verify3DS(String token);
    String generateReport();
}
```

```java
public class BankTransferGateway implements PaymentGateway {
    @Override public void charge(double amount) { System.out.printf("[Bank] Transferred %.2f%n", amount); }
    @Override public void refund(double amount) { throw new UnsupportedOperationException("Bank transfer: no refund"); }
    @Override public String saveCard(String cardNumber) { throw new UnsupportedOperationException("Bank transfer: no cards"); }
    @Override public boolean verify3DS(String token) { throw new UnsupportedOperationException("Bank transfer: no 3DS"); }
    @Override public String generateReport() { throw new UnsupportedOperationException("Bank transfer: no report"); }
}
```

**What violates ISP:** `PaymentGateway` bundles unrelated capabilities. `BankTransferGateway` is forced to implement methods that make no sense for it.

**What hurts when requirements change:** Callers cannot trust the interface. Adding another capability makes the fat interface even worse, and every implementation must react.

#### GOOD

Files: `src/main/java/com/yarez/solid/GOOD/ISP/gateway/`

```java
public interface Chargeable { void charge(double amount); }
public interface Refundable { void refund(double amount); }
public interface CardTokenizer { String saveCard(String cardNumber); }
public interface ThreeDSVerifier { boolean verify3DS(String token); }
public interface ReportGenerator { String generateReport(); }
```

```java
public class CardGateway implements Chargeable, Refundable, CardTokenizer, ThreeDSVerifier, ReportGenerator {
    @Override public void charge(double amount) { System.out.printf("[Card] Charged %.2f%n", amount); }
    @Override public void refund(double amount) { System.out.printf("[Card] Refunded %.2f%n", amount); }
    @Override public String saveCard(String cardNumber) {
        return "tok_" + cardNumber.substring(cardNumber.length() - 4);
    }
    @Override public boolean verify3DS(String token) { return token != null && !token.isBlank(); }
    @Override public String generateReport() { return "Card settlement report"; }
}
```

```java
/** Implements only what a bank transfer really does. */
public class BankTransferGateway implements Chargeable {
    @Override public void charge(double amount) { System.out.printf("[Bank] Transferred %.2f%n", amount); }
}
```

**What changed structurally:** The fat interface was split by capability. Implementations now declare exactly what they support.

**Why the pain disappears:** `BankTransferGateway` no longer contains dummy methods. Callers can depend on `Chargeable`, `Refundable`, etc., based on what they actually need.

#### Before/After

| Case | BAD | GOOD |
|---|---|---|
| Bank transfer charges | Works | Works (`Chargeable`) |
| Bank transfer refund | Compiles, crashes | Cannot be treated as `Refundable` |
| Add new card-only feature | Fat interface grows | Add a small capability interface |
| Dummy methods | Required in bank gateway | None |

#### Real console output

BAD (`com.yarez.solid.BAD.ISP.gateway.Main`):

```text
[Card] Charged 100.00
[Card] Refunded 100.00
[Bank] Transferred 100.00
CRASH: Bank transfer: no refund
```

GOOD (`com.yarez.solid.GOOD.ISP.gateway.Main`):

```text
[Card] Charged 100.00
[Bank] Transferred 100.00
[Card] Refunded 100.00
```

**Why the BAD CRASH appears:** `Main` loops over `PaymentGateway` and calls `refund()` on every gateway. `BankTransferGateway` cannot refund, so it throws.

**Why GOOD cannot produce that CRASH:** `Main` charges through `Chargeable` and refunds only the `CardGateway` through a `Refundable` reference. A `BankTransferGateway` cannot be assigned to `Refundable`, so the bad call is a compile-time error.

#### Mermaid diagram (GOOD)

```mermaid
classDiagram
    class Chargeable {
        <<interface>>
        +charge(amount)
    }
    class Refundable {
        <<interface>>
        +refund(amount)
    }
    class CardTokenizer {
        <<interface>>
        +saveCard(cardNumber) String
    }
    class ThreeDSVerifier {
        <<interface>>
        +verify3DS(token) boolean
    }
    class ReportGenerator {
        <<interface>>
        +generateReport() String
    }
    class CardGateway
    class BankTransferGateway

    Chargeable <|.. CardGateway
    Refundable <|.. CardGateway
    CardTokenizer <|.. CardGateway
    ThreeDSVerifier <|.. CardGateway
    ReportGenerator <|.. CardGateway
    Chargeable <|.. BankTransferGateway
```

### ISP Scenario: Printer

**Scenario:** Some devices can print, scan, and fax; a basic printer can only print.

#### BAD

Files: `src/main/java/com/yarez/solid/BAD/ISP/printer/`

```java
/** VIOLATES ISP: a simple printer is forced to depend on scan() and fax(). */
public interface Machine {
    void print(String doc);
    void scan(String doc);
    void fax(String doc);
}
```

```java
public class BasicPrinter implements Machine {
    @Override public void print(String doc) { System.out.println("Basic printer printing " + doc); }
    @Override public void scan(String doc) { throw new UnsupportedOperationException("Basic printer cannot scan"); }
    @Override public void fax(String doc) { throw new UnsupportedOperationException("Basic printer cannot fax"); }
}
```

**What violates ISP:** `BasicPrinter` depends on scan/fax methods it cannot implement meaningfully.

**What hurts when requirements change:** Every simple device pays the cost of the most capable device interface. Callers cannot trust that `scan()` is safe.

#### GOOD

Files: `src/main/java/com/yarez/solid/GOOD/ISP/printer/`

```java
public interface Printer { void print(String doc); }
public interface DocumentScanner { void scan(String doc); }
public interface FaxSender { void fax(String doc); }
```

```java
public class MultiFunctionPrinter implements Printer, DocumentScanner, FaxSender {
    @Override public void print(String doc) { System.out.println("MFP printing " + doc); }
    @Override public void scan(String doc) { System.out.println("MFP scanning " + doc); }
    @Override public void fax(String doc) { System.out.println("MFP faxing " + doc); }
}

public class BasicPrinter implements Printer {
    @Override public void print(String doc) { System.out.println("Basic printer printing " + doc); }
}
```

**What changed structurally:** Capabilities were split into focused interfaces. `BasicPrinter` implements only `Printer`.

**Why the pain disappears:** No dummy methods, no runtime surprises for unsupported capabilities.

#### Before/After

| Case | BAD | GOOD |
|---|---|---|
| Basic printer prints | Works | Works |
| Basic printer scans | Compiles, crashes | Cannot be passed as `DocumentScanner` |
| Add copier capability | Fat `Machine` grows | Add `Copier` interface |

#### Real console output

BAD (`com.yarez.solid.BAD.ISP.printer.Main`):

```text
MFP printing report.pdf
MFP scanning contract.pdf
Basic printer printing report.pdf
CRASH: Basic printer cannot scan
```

GOOD (`com.yarez.solid.GOOD.ISP.printer.Main`):

```text
MFP printing report.pdf
Basic printer printing report.pdf
MFP scanning contract.pdf
```

**Why the BAD CRASH appears:** `Main` treats every device as `Machine` and calls `scan()`. The basic printer cannot scan and throws.

**Why GOOD cannot produce that CRASH:** Only `Printer` is required for printing. Scanning is done through a `DocumentScanner` reference to the MFP. `BasicPrinter` cannot be assigned to `DocumentScanner`.

#### Mermaid diagram (GOOD)

```mermaid
classDiagram
    class Printer {
        <<interface>>
        +print(doc)
    }
    class DocumentScanner {
        <<interface>>
        +scan(doc)
    }
    class FaxSender {
        <<interface>>
        +fax(doc)
    }
    class BasicPrinter
    class MultiFunctionPrinter

    Printer <|.. BasicPrinter
    Printer <|.. MultiFunctionPrinter
    DocumentScanner <|.. MultiFunctionPrinter
    FaxSender <|.. MultiFunctionPrinter
```

### ISP Trade-offs

- **Cost:** More interfaces to name and maintain. Too many tiny interfaces can make discovery harder.
- **When not to apply:** If all implementations genuinely share the same cohesive capability set, splitting it creates noise. ISP is about cohesive roles, not making every method its own interface.
- **In this code:** The splits match real capabilities: not every gateway refunds or tokenizes cards; not every machine scans or faxes.

### ISP Common Mistakes and Interview Questions

1. **Is ISP the same as making interfaces tiny?** No. Interfaces should be small *and cohesive*. Group methods that belong to the same client role.
2. **How do I spot an ISP violation?** Look for implementations with empty methods, default no-op overrides, or `UnsupportedOperationException`.
3. **Can a class implement many small interfaces?** Yes. `CardGateway` and `MultiFunctionPrinter` do exactly that.
4. **How does ISP help testing?** A test double only implements the capability the code under test needs.
5. **What's the relationship with LSP?** A fat interface often causes LSP violations because subtypes cannot honestly implement every method.

## DIP - Dependency Inversion Principle

**Definition in plain words:** High-level business rules should not depend on low-level details. Both should depend on abstractions. Details should plug into policy, not the other way around.

**Typical symptom:** A service creates its dependencies with `new`, reads system time directly, or calls a concrete database/HTTP/SMTP class. Tests become hard, and swapping infrastructure means editing business logic.

### DIP Scenario: Order

**Scenario:** An order checkout charges a payment provider and sends a notification.

#### BAD

Files: `src/main/java/com/yarez/solid/BAD/DIP/order/`

```java
/**
 * VIOLATES DIP: the high-level order logic creates and depends on concrete low-level classes.
 * Pain: cannot switch to PayPal or another mailer without editing this class,
 * and cannot unit-test it without really calling Stripe and SMTP.
 */
public class OrderService {
    private final StripeClient stripe = new StripeClient();
    private final SmtpMailer mailer = new SmtpMailer();

    public void checkout(String email, double amount) {
        stripe.charge(amount);
        mailer.send(email, "Payment of " + String.format("%.2f", amount) + " received");
    }
}
```

**What violates DIP:** `OrderService` is high-level policy, but it creates and knows concrete `StripeClient` and `SmtpMailer` details.

**What hurts when requirements change:** Switching to PayPal means editing `OrderService`. Testing means running real payment/mail side effects or doing awkward hacks.

#### GOOD

Files: `src/main/java/com/yarez/solid/GOOD/DIP/order/`

```java
public interface PaymentPort {
    void charge(double amount);
}

public interface NotificationPort {
    void send(String to, String message);
}
```

```java
/** Depends only on abstractions; concrete adapters are chosen by the caller (composition root). */
public class OrderService {
    private final PaymentPort payment;
    private final NotificationPort notifier;

    public OrderService(PaymentPort payment, NotificationPort notifier) {
        this.payment = payment;
        this.notifier = notifier;
    }

    public void checkout(String email, double amount) {
        payment.charge(amount);
        notifier.send(email, "Payment of " + String.format("%.2f", amount) + " received");
    }
}
```

```java
NotificationPort mail = new SmtpNotificationAdapter();

new OrderService(new StripePaymentAdapter(), mail).checkout("alice@example.com", 120.0);

// Swapping the payment provider needs no change to OrderService.
new OrderService(new PayPalPaymentAdapter(), mail).checkout("bob@example.com", 75.0);
```

**What changed structurally:** `OrderService` depends on `PaymentPort` and `NotificationPort`. Stripe, PayPal, and SMTP are adapters selected by `Main`, the composition root.

**Why the pain disappears:** Swapping payment providers is wiring, not business-logic editing. A test can pass fake ports.

#### Before/After

| Case | BAD | GOOD |
|---|---|---|
| Use PayPal | Edit `OrderService` | Add/use `PayPalPaymentAdapter`, wire in `Main` |
| Unit test checkout | Hard; concrete dependencies | Pass test doubles implementing ports |
| Business rule owner | Mixed with infrastructure | `OrderService` only |

#### Real console output

BAD (`com.yarez.solid.BAD.DIP.order.Main`):

```text
[Stripe] Charged 120.00
[SMTP] To alice@example.com: Payment of 120.00 received
```

GOOD (`com.yarez.solid.GOOD.DIP.order.Main`):

```text
[Stripe] Charged 120.00
[SMTP] To alice@example.com: Payment of 120.00 received
[PayPal] Charged 75.00
[SMTP] To bob@example.com: Payment of 75.00 received
```

The GOOD output intentionally shows the same `OrderService` working with two different payment adapters.

#### Mermaid diagram (BAD)

```mermaid
classDiagram
    class OrderService
    class StripeClient
    class SmtpMailer
    OrderService --> StripeClient : creates/uses
    OrderService --> SmtpMailer : creates/uses
```

#### Mermaid diagram (GOOD)

```mermaid
classDiagram
    class OrderService {
        +checkout(email, amount)
    }
    class PaymentPort {
        <<interface>>
        +charge(amount)
    }
    class NotificationPort {
        <<interface>>
        +send(to, message)
    }
    class StripePaymentAdapter
    class PayPalPaymentAdapter
    class SmtpNotificationAdapter

    OrderService --> PaymentPort
    OrderService --> NotificationPort
    PaymentPort <|.. StripePaymentAdapter
    PaymentPort <|.. PayPalPaymentAdapter
    NotificationPort <|.. SmtpNotificationAdapter
```

### DIP Scenario: Registration

**Scenario:** A user registers with email and password. The system hashes the password, assigns a creation time, and saves the user.

#### BAD

Files: `src/main/java/com/yarez/solid/BAD/DIP/registration/`

```java
/**
 * VIOLATES DIP: creates its own repository and hasher and reads the system clock directly.
 * Pain: untestable without a real database, and the createdAt value can never be controlled in a test.
 */
public class UserRegistration {
    private final MySqlUserRepository repository = new MySqlUserRepository();
    private final BCryptHasher hasher = new BCryptHasher();

    public User register(String email, String password) {
        User user = new User(email, hasher.hash(password), LocalDateTime.now());
        repository.save(user);
        return user;
    }
}
```

**What violates DIP:** `UserRegistration` depends on concrete `MySqlUserRepository`, concrete `BCryptHasher`, and the system clock.

**What hurts when requirements change:** You cannot swap the repository for a test double, cannot control time, and cannot replace the hashing implementation without editing the class.

#### GOOD

Files: `src/main/java/com/yarez/solid/GOOD/DIP/registration/`

```java
public interface UserRepository { void save(User user); }
public interface PasswordHasher { String hash(String password); }
```

```java
/** Depends on abstractions for storage, hashing and time. */
public class UserRegistration {
    private final UserRepository repository;
    private final PasswordHasher hasher;
    private final Clock clock;

    public UserRegistration(UserRepository repository, PasswordHasher hasher, Clock clock) {
        this.repository = repository;
        this.hasher = hasher;
        this.clock = clock;
    }

    public User register(String email, String password) {
        User user = new User(email, hasher.hash(password), LocalDateTime.now(clock));
        repository.save(user);
        return user;
    }
}
```

```java
// "Production" wiring
new UserRegistration(new MySqlUserRepository(), hasher, Clock.systemDefaultZone())
        .register("alice@example.com", "s3cret");

// "Test" wiring: in-memory repository and a fixed clock give a predictable result
Clock fixed = Clock.fixed(Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC);
InMemoryUserRepository fake = new InMemoryUserRepository();
new UserRegistration(fake, hasher, fixed).register("test@example.com", "pw");
System.out.println("Users in fake repository: " + fake.all().size());
```

**What changed structurally:** Repository and hasher became interfaces. `Clock` was injected so time is controllable. `Main` shows both production and test wiring.

**Why the pain disappears:** The same `UserRegistration` works with MySQL or in-memory storage. Tests can fix the clock and inspect the fake repository.

#### Before/After

| Case | BAD | GOOD |
|---|---|---|
| Swap database | Edit `UserRegistration` | Inject another `UserRepository` |
| Control creation time in test | Impossible; uses `LocalDateTime.now()` | Inject fixed `Clock` |
| Test without DB | Hard | Use `InMemoryUserRepository` |
| Hash algorithm change | Edit/use concrete class in service | Inject another `PasswordHasher` |

#### Real console output

BAD (`com.yarez.solid.BAD.DIP.registration.Main`):

```text
[MySQL] INSERT user alice@example.com hash=bcrypt$c73ab77e at 2026-11-28T13:02:47.261722400
```

GOOD (`com.yarez.solid.GOOD.DIP.registration.Main`):

```text
[MySQL] INSERT user alice@example.com hash=bcrypt$c73ab77e at 2026-11-28T13:02:47.547130
[Memory] Saved user test@example.com at 2026-01-01T00:00
Users in fake repository: 1
```

> Note: the lines that use `Clock.systemDefaultZone()` / `LocalDateTime.now()` include a runtime timestamp and will differ on each run. The fixed-clock test wiring is deterministic (`2026-01-01T00:00`).

#### Mermaid diagram (BAD)

```mermaid
classDiagram
    class UserRegistration
    class MySqlUserRepository
    class BCryptHasher
    class LocalDateTime
    UserRegistration --> MySqlUserRepository : creates
    UserRegistration --> BCryptHasher : creates
    UserRegistration --> LocalDateTime : now()
```

#### Mermaid diagram (GOOD)

```mermaid
classDiagram
    class UserRegistration {
        +register(email, password) User
    }
    class UserRepository {
        <<interface>>
        +save(user)
    }
    class PasswordHasher {
        <<interface>>
        +hash(password) String
    }
    class Clock
    class MySqlUserRepository
    class InMemoryUserRepository
    class BCryptPasswordHasher

    UserRegistration --> UserRepository
    UserRegistration --> PasswordHasher
    UserRegistration --> Clock
    UserRepository <|.. MySqlUserRepository
    UserRepository <|.. InMemoryUserRepository
    PasswordHasher <|.. BCryptPasswordHasher
```

### DIP Trade-offs

- **Cost:** More types and explicit wiring. Constructor injection can feel verbose in small programs.
- **When not to apply:** Do not invert stable, local details that have no realistic substitution or testing need. For example, wrapping standard library value objects behind interfaces usually adds noise.
- **In this code:** DIP is useful because payment providers, notification channels, repositories, hashers, and time are realistic seams for tests and change.

### DIP Common Mistakes and Interview Questions

1. **Is DIP the same as dependency injection?** No. Dependency injection is a technique. DIP is the design principle: depend on abstractions, not concretions.
2. **Does DIP mean every class needs an interface?** No. Create abstractions at volatile boundaries: databases, networks, clocks, third-party APIs, or policies you need to swap.
3. **Where should `new` happen?** Near the composition root. In this repo, `Main` classes wire concrete adapters.
4. **Why inject `Clock`?** Time is an external detail. Injecting it makes behavior deterministic in tests.
5. **How does DIP improve testing?** You can pass fakes like `InMemoryUserRepository` instead of booting real infrastructure.

## How the Principles Work Together

The principles are related; real designs usually apply several at once.

- **OCP + DIP in discount/export:** `DiscountPolicy` and `Exporter` are abstractions. DIP gives `DiscountCalculator`/`ExportService` a stable dependency; OCP lets new policies/exporters be added by implementing those abstractions.
- **LSP + ISP in payment/gateway/printer:** The BAD designs had fat contracts that subtypes could not honestly fulfill. Splitting interfaces (ISP) made the contracts truthful, which restored substitutability (LSP).
- **SRP + DIP in checkout/registration:** SRP separated responsibilities into focused classes; DIP made those responsibilities replaceable at volatile boundaries (repositories, hashers, clocks, adapters).
- **DIP enables OCP at runtime:** When high-level code depends on ports/interfaces, new low-level adapters can be introduced with minimal change to policy code.

A useful mental model: SRP separates reasons to change, OCP protects stable code from extension pressure, LSP keeps substitutions safe, ISP keeps contracts honest, and DIP keeps high-level policy independent from details.

## Cheat Sheet

| Principle | Smell | Refactoring move | Example in this repo |
|---|---|---|---|
| SRP | One class changes for validation, pricing, DB, email, and formatting reasons | Extract focused classes; keep an orchestrator | [`BAD/SRP/checkout`](src/main/java/com/yarez/solid/BAD/SRP/checkout) -> [`GOOD/SRP/checkout`](src/main/java/com/yarez/solid/GOOD/SRP/checkout) |
| SRP | Entity owns business rules, persistence, and reporting | Move behavior to services; keep entity as data | [`BAD/SRP/payroll`](src/main/java/com/yarez/solid/BAD/SRP/payroll) -> [`GOOD/SRP/payroll`](src/main/java/com/yarez/solid/GOOD/SRP/payroll) |
| OCP | Growing `if/else` or `switch` for every new type | Introduce a polymorphic interface and register implementations | [`BAD/OCP/discount`](src/main/java/com/yarez/solid/BAD/OCP/discount) -> [`GOOD/OCP/discount`](src/main/java/com/yarez/solid/GOOD/OCP/discount) |
| OCP | New export format edits existing exporter | Create new `Exporter` implementation | [`BAD/OCP/export`](src/main/java/com/yarez/solid/BAD/OCP/export) -> [`GOOD/OCP/export`](src/main/java/com/yarez/solid/GOOD/OCP/export) |
| LSP | Subtype throws for a base method | Split contract by capability; accept narrow type | [`BAD/LSP/payment`](src/main/java/com/yarez/solid/BAD/LSP/payment) -> [`GOOD/LSP/payment`](src/main/java/com/yarez/solid/GOOD/LSP/payment) |
| LSP | Read-only subtype rejects base write operation | Separate readable/writable abstractions | [`BAD/LSP/storage`](src/main/java/com/yarez/solid/BAD/LSP/storage) -> [`GOOD/LSP/storage`](src/main/java/com/yarez/solid/GOOD/LSP/storage) |
| ISP | Fat interface forces dummy methods | Split interface by client capability | [`BAD/ISP/gateway`](src/main/java/com/yarez/solid/BAD/ISP/gateway) -> [`GOOD/ISP/gateway`](src/main/java/com/yarez/solid/GOOD/ISP/gateway) |
| ISP | Simple implementer cannot scan/fax | Create small role interfaces | [`BAD/ISP/printer`](src/main/java/com/yarez/solid/BAD/ISP/printer) -> [`GOOD/ISP/printer`](src/main/java/com/yarez/solid/GOOD/ISP/printer) |
| DIP | High-level service does `new StripeClient()` | Inject port/adapter through constructor | [`BAD/DIP/order`](src/main/java/com/yarez/solid/BAD/DIP/order) -> [`GOOD/DIP/order`](src/main/java/com/yarez/solid/GOOD/DIP/order) |
| DIP | Service creates repo/hasher and reads clock directly | Inject repository, hasher, and `Clock` | [`BAD/DIP/registration`](src/main/java/com/yarez/solid/BAD/DIP/registration) -> [`GOOD/DIP/registration`](src/main/java/com/yarez/solid/GOOD/DIP/registration) |

## Cross-Reference Table

| Principle | Scenario | BAD path | GOOD path | What to notice |
|---|---|---|---|---|
| SRP | checkout | `src/main/java/com/yarez/solid/BAD/SRP/checkout` | `src/main/java/com/yarez/solid/GOOD/SRP/checkout` | One orchestrator replaces one class with five responsibilities. |
| SRP | payroll | `src/main/java/com/yarez/solid/BAD/SRP/payroll` | `src/main/java/com/yarez/solid/GOOD/SRP/payroll` | Entity becomes data; pay, persistence, and report become separate classes. |
| OCP | discount | `src/main/java/com/yarez/solid/BAD/OCP/discount` | `src/main/java/com/yarez/solid/GOOD/OCP/discount` | New discount type becomes a new class, not another `if`. |
| OCP | export | `src/main/java/com/yarez/solid/BAD/OCP/export` | `src/main/java/com/yarez/solid/GOOD/OCP/export` | New format becomes a new exporter implementation. |
| LSP | payment | `src/main/java/com/yarez/solid/BAD/LSP/payment` | `src/main/java/com/yarez/solid/GOOD/LSP/payment` | Unsupported refund moves from runtime crash to compile-time constraint. |
| LSP | storage | `src/main/java/com/yarez/solid/BAD/LSP/storage` | `src/main/java/com/yarez/solid/GOOD/LSP/storage` | Read-only storage no longer pretends to be writable. |
| ISP | gateway | `src/main/java/com/yarez/solid/BAD/ISP/gateway` | `src/main/java/com/yarez/solid/GOOD/ISP/gateway` | Fat gateway contract is split into capabilities. |
| ISP | printer | `src/main/java/com/yarez/solid/BAD/ISP/printer` | `src/main/java/com/yarez/solid/GOOD/ISP/printer` | Basic printer implements only print capability. |
| DIP | order | `src/main/java/com/yarez/solid/BAD/DIP/order` | `src/main/java/com/yarez/solid/GOOD/DIP/order` | Business logic depends on ports; adapters are wired in `Main`. |
| DIP | registration | `src/main/java/com/yarez/solid/BAD/DIP/registration` | `src/main/java/com/yarez/solid/GOOD/DIP/registration` | Repository, hasher, and clock are injected; fake repo/fixed clock become possible. |

## Study Plan

### Suggested order

1. **SRP** - learn to spot mixed responsibilities.
2. **OCP** - learn to extend behavior without editing stable rules.
3. **LSP** - learn why subtype contracts must be trustworthy.
4. **ISP** - learn to keep interfaces role-focused.
5. **DIP** - learn to isolate business rules from infrastructure details.

### Exercises

| Principle | Exercise | What to aim for |
|---|---|---|
| SRP | In `GOOD/SRP/checkout`, add a `ReceiptPrinter` or change invoice wording. | Only the reporting/invoice class should change. |
| SRP | In `GOOD/SRP/payroll`, add a tax deduction rule. | Change `PayCalculator` (or a dedicated tax collaborator), not `EmployeeRepository` or `PayslipReport`. |
| OCP | Add `SeniorDiscount implements DiscountPolicy` and register it in `GOOD/OCP/discount/Main`. | No edits to `DiscountCalculator`, `VipDiscount`, or `StudentDiscount`. |
| OCP | Add `XmlExporter implements Exporter` in `GOOD/OCP/export`. | No edits to `ExportService` or existing exporters; only add class + registration line. |
| LSP | Add a `CryptoPayment` that is payable but not refundable. | It should implement `Payable` only; `RefundService` must reject it at compile time. |
| LSP | Add a `ReadOnlyFileStorage`-like class. | It should implement `ReadableStorage` only and be unusable by `saveMarker(WritableStorage)`. |
| ISP | Add a `Copier` capability to printers. | Create a small interface; do not force `BasicPrinter` to implement it. |
| ISP | Add a `PayoutGateway` capability. | Only gateways that support payouts should implement it. |
| DIP | Add a `SmsNotificationAdapter implements NotificationPort`. | Wire it in `GOOD/DIP/order/Main` without editing `OrderService`. |
| DIP | Write a JUnit test for `GOOD/DIP/registration/UserRegistration` using `InMemoryUserRepository`, `BCryptPasswordHasher`, and a fixed `Clock`. | Test should be deterministic and require no database. |

## Notes and Limitations

- **Password hashing is a demo only.** `BCryptHasher` / `BCryptPasswordHasher` use `Integer.toHexString(password.hashCode())`, which is **not secure**. Do not use it for real passwords.
- **Adapters are console simulations.** There is no real Stripe, PayPal, SMTP, MySQL, printer, scanner, or file system integration. Classes print messages to simulate side effects.
- **No unit tests yet.** I checked the repository and there is no `src/test` directory or test framework configured in `pom.xml`.
- **Root `Main` is minimal.** `com.yarez.solid.Main` prints `Welcome to SOLID principles!`; it does not execute all scenarios. Use each scenario's `Main` class to run specific BAD/GOOD examples.
- **Time-dependent output.** The registration scenarios include `LocalDateTime.now()` / `Clock.systemDefaultZone()` output, so timestamps differ between runs. The GOOD registration scenario also includes a fixed-clock example that is deterministic.
- **Minor source inconsistency observed:** `src/main/java/com/yarez/solid/BAD/OCP/Main.java` prints `Welcome to DIP principle!`. I did not change Java source files; this README reports observed behavior only.

## References

- Robert C. Martin, *Agile Software Development: Principles, Patterns, and Practices* (2002) - source of the SOLID principles.
- Robert C. Martin, *Clean Architecture* (2017) - discusses SOLID at component and architecture boundaries.
- Martin Fowler, [Dependency Injection](https://martinfowler.com/articles/injection.html) - useful background for the DIP scenarios and composition roots.
- Wikipedia, [SOLID](https://en.wikipedia.org/wiki/SOLID) - concise overview of the five principles.
