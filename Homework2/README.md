# Homework 2 – Order Management System

## 1. طريقة التشغيل

### المتطلبات
- Java JDK 17 أو أحدث.
- IntelliJ IDEA (اختياري).
- لا يحتاج المشروع إلى قاعدة بيانات أو مكتبات خارجية لتشغيل أمثلة أنماط التصميم.

### التشغيل من IntelliJ IDEA
1. فك ضغط المشروع.
2. افتح مجلد `Homework2_ff` الذي يحتوي ملفات المشروع.
3. افتح مجلد `src`.
4. شغّل الملف `Main.java`.
5. راقب النتائج في نافذة Run.

### التشغيل من Terminal
انتقل إلى مجلد المشروع ثم نفّذ:

```bash
javac -d out src/*.java
java -cp out Main
```

---

## 2. Design Patterns المستخدمة

يطبّق المشروع خمسة أنماط تصميم (Design Patterns) ضمن نظام إدارة الطلبات:

| Design Pattern | النوع | الاستخدام في المشروع |
|---|---|---|
| State | Behavioral | إدارة حالات الطلب مثل Pending وPaid وShipped وDelivered وCancelled. |
| Strategy | Behavioral | اختيار طريقة الدفع المناسبة مثل Card وCash on Delivery وPayPal. |
| Adapter | Structural | ربط مكتبة PayPal الخارجية مع واجهة الدفع المستخدمة في المشروع. |
| Decorator | Structural | إضافة وظائف مثل Logging وCaching إلى خدمة الطلبات دون تعديل الخدمة الأساسية. |
| Facade | Structural | تبسيط عملية تنفيذ الطلب من خلال واجهة موحّدة تنسّق بين الخدمات. |

### الخدمات المستخدمة مع Facade
- `InventoryService`: التحقق من توفر المنتجات في المخزون.
- `ShippingService`: تنفيذ عملية الشحن.
- `NotificationService`: إرسال إشعار بنتيجة العملية.
- `CheckoutFacade`: تنسيق خطوات إتمام الطلب والتعامل مع الخدمات السابقة.

---

## 3. UML Class Diagram

يوضح مخطط UML الأصناف والعلاقات الأساسية في المشروع، بما فيها:
- Inheritance: الوراثة بين الأصناف.
- Interface Implementation: تنفيذ الواجهات.
- Aggregation: التجميع بين الكائنات.
- Dependency: الاعتماد بين الأصناف والخدمات.

**ملفات المخطط:**
- `docs/OrderManagement_UML.png`
- `docs/OrderManagement_UML.svg`
- `docs/OrderManagement_UML.puml`
- `docs/OrderManagement_UML.dot`

### UML Diagram

![Order Management UML](docs/OrderManagement_UML.png)

---

## 4. Example Run

عند تشغيل `Main.java` يتم تنفيذ مجموعة من السيناريوهات لتوضيح عمل الأنماط الخمسة.

### السيناريوهات
1. إنشاء طلب جديد.
2. اختيار طريقة الدفع باستخدام Strategy.
3. تغيير حالة الطلب باستخدام State.
4. استخدام PayPal Adapter لربط مكتبة الدفع الخارجية.
5. إضافة Logging وCaching باستخدام Decorator.
6. تنفيذ عملية Checkout باستخدام Facade.
7. تجربة طلب لا تتوفر منتجاته في المخزون للتأكد من التعامل مع فشل العملية.

### مثال على نتيجة التنفيذ

```text
===== Checkout Started =====
Checking inventory...
Processing payment...
Shipping order...
Sending notification...
===== Checkout Completed =====
```

*ملاحظة: المخرجات الفعلية قد تختلف حسب السيناريوهات التي يتم تشغيلها في Main.java.*

---

## 5. Screenshots

توجد لقطات الشاشة داخل مجلد `screenshots`، وتوضح تشغيل المشروع وتنفيذ الأنماط المختلفة.

### 1. Project Structure
![Project Structure](screenshots/01-project-structure.png)

### 2. Successful Checkout
![Successful Checkout](screenshots/02-successful-checkout.png)

### 3. Out of Stock Scenario
![Out of Stock](screenshots/03-out-of-stock.png)

### 4. Payment Methods
![Payment Methods](screenshots/04-payment-methods.png)

### 5. State Transitions
![State Transitions](screenshots/05-state-transitions.png)

### 6. UML Diagram
![UML Diagram](screenshots/06-uml.png)

### 7. Facade Code
![Facade Code](screenshots/07-facade-code.png)

### 8. Main Facade Call
![Main Facade Call](screenshots/08-main-facade-call.png)

---

## 6. Team Members


| أمينة عمر عمر | 1722204701 |
| سارة علي قصيدة | 1721122726 |
| بتول الخوري |1720072904 |
| وئام ياسر شقرة | 1723240772 |

**Group Number:** 75

---

## 7. Project Structure

```text
Homework2_ff/
│
├── src/
│   ├── Main.java
│   ├── Order.java
│   ├── OrderService.java
│   ├── BasicOrderService.java
│   ├── CachingOrderService.java
│   ├── LoggingOrderService.java
│   ├── PaymentStrategy.java
│   ├── CardPayment.java
│   ├── CashOnDelivery.java
│   ├── PayPalAdapter.java
│   ├── ExternalPayPalLib.java
│   ├── OrderState.java
│   ├── PendingState.java
│   ├── PaidState.java
│   ├── ShippedState.java
│   ├── DeliveredState.java
│   ├── CancelledState.java
│   ├── InventoryService.java
│   ├── ShippingService.java
│   ├── NotificationService.java
│   └── CheckoutFacade.java
│
├── docs/
│   ├── README.md
│   ├── شرح-الأنماط.md
│   ├── OrderManagement_UML.png
│   ├── OrderManagement_UML.svg
│   ├── OrderManagement_UML.puml
│   └── OrderManagement_UML.dot
│
└── screenshots/
    ├── 01-project-structure.png
    ├── 02-successful-checkout.png
    ├── 03-out-of-stock.png
    ├── 04-payment-methods.png
    ├── 05-state-transitions.png
    ├── 06-uml.png
    ├── 07-facade-code.png
    └── 08-main-facade-call.png
```

---

## 8. Conclusion

يهدف المشروع إلى تطبيق خمسة من أنماط التصميم الأساسية في Java ضمن نظام إدارة الطلبات، مع توضيح كيفية تنظيم الكود، وتقليل الترابط بين مكوناته، وتحسين قابلية التوسع والصيانة وإعادة الاستخدام.