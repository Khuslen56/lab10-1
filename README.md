# lab10-1

Заавар:

1. Энэ репог fork хийнэ үү.
2. Дасгал тус бүрт кодыг хэрэгжүүлнэ.
3. Commit хийж, надад линкээ явуулна уу.

## Lab11 - Multithreading: Банкны симуляци

### Хэсэг 1: Аюултай банкны данс

`src/BankSimulationUnsafe.java` файлд синхрончлолгүй `BankAccount` ашигласан. Олон thread нэг `balance` хувьсагчийг зэрэг өөрчлөх үед race condition үүсэж, үр дүн тогтворгүй болох боломжтой.

### Хэсэг 2: Синхрончлогдсон банкны данс

`src/BankSimulationSynchronized.java` файлд `deposit()` болон `withdraw()` method-уудыг `synchronized` болгож, `join()` ашиглан бүх thread дууссаны дараа final balance хэвлэдэг.

Баланс тогтвортой байдаг шалтгаан нь нэг агшинд зөвхөн нэг thread `balance`-ийг өөрчилдөг. Хүлээгдэх утга:

```text
1000 + 500 - 700 - 600 = 200
```

### Хэсэг 3: ExecutorService

`src/BankSimulationExecutor.java` файлд `Executors.newFixedThreadPool(2)` ашиглан гурван хэрэглэгчийн ажлыг хоёр thread-ээр гүйцэтгүүлсэн. `shutdown()` болон `awaitTermination()` ашиглаж бүх ажил дуусахыг хүлээнэ.

ExecutorService нь thread-үүдийг гараар үүсгэж удирдахаас илүү цэвэр бүтэцтэй, thread pool дахин ашигладаг, олон task-ийг дараалалд оруулж хянахад амар болгодог.
