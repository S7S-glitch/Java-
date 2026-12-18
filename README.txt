SMART EVENT TICKETING & RESERVATION SYSTEM (SETS)
Badr University in Assiut | Java OOP Final Project

طريقة التشغيل في NetBeans
1. فك ضغط الملف بالكامل.
2. افتح NetBeans > File > Open Project.
3. اختر مجلد SETS2 الذي يحتوي على build.xml و src و nbproject.
4. استخدم JDK 17 أو أحدث، ثم Clean and Build Project وبعدها Run Project (F6).
5. Main موجود في package app.

Run without NetBeans (JDK 17+):
  Windows PowerShell:
    $sources = Get-ChildItem -Recurse -Path src -Filter *.java | ForEach-Object { $_.FullName }
    javac -encoding UTF-8 -d out $sources
    java -cp out app.Main
  Linux/macOS:
    javac -encoding UTF-8 -d out $(find src -name '*.java')
    java -cp out app.Main

Project layout (29 Java files):
  app/            Main
  model/          Event, Concert, Conference, SportsMatch, EventCatalog,
                  Customer, BookingItem, Booking
  discount/       DiscountStrategy, NoDiscount, PercentageDiscount,
                  FixedAmountDiscount
  payment/        Payable, Refundable, CreditCardPayment, WalletPayment,
                  CashPayment
  refund/         RefundPolicy, FullRefundPolicy, HalfRefundPolicy
  notification/   NotificationChannel, EmailNotification, SmsNotification
  repository/     BookingRepository, InMemoryBookingRepository
  service/        BookingService
  exception/      PaymentFailedException, BookingNotFoundException

Documentation:
  docs/SOLID_Checklist.txt  - required OOP/SOLID checklist (English + Arabic)
  docs/Class_Guide.txt      - class-by-class overview
  docs/Demo_Output.txt      - actual output from the three required Main tests
  docs/Verification.txt     - additional checks performed

The program simulates payments and notifications in the console; no external
libraries, GUI, database or real payment/notification services are needed.
Before submission, confirm the team has 3–5 students from the same section.
