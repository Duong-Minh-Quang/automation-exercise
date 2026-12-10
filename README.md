# Automation Exercise UI Test Framework

Framework kiểm thử UI cho https://automationexercise.com bằng **Java 17, Maven, Playwright Java, JUnit 5 và Allure**. Thiết kế theo Page Object Model (POM).

## 1. Yêu cầu môi trường

- JDK 17
- Maven 3.10.2 (hoặc tương thích)
- VS Code + Extension Pack for Java
- Allure Commandline để xem HTML report
- Internet để truy cập website và tải browser của Playwright lần đầu

Kiểm tra cài đặt:

```bash
java -version
mvn -version
allure --version
```

## 2. Cấu trúc thư mục

```text
src/
├── main/java/com/automation/
│   ├── config/       # Đọc cấu hình
│   ├── constants/    # URL, dữ liệu dùng chung
│   ├── pages/        # Page Object
│   └── utils/        # Sinh dữ liệu test
└── test/
    ├── java/com/automation/
    │   ├── base/     # Khởi tạo/đóng browser
    │   └── tests/    # 5 test case theo đề bài
    └── resources/
        └── config.properties
```

## 3. Cài đặt

Clone hoặc giải nén project, mở terminal tại thư mục có `pom.xml`, sau đó chạy:

```bash
mvn clean test-compile
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```

Nếu lệnh `exec:java` không tải được browser, dùng:

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

## 4. Chạy test

Chạy toàn bộ 5 test:

```bash
mvn clean test
```

Chạy riêng một test class:

```bash
mvn -Dtest=RegisterUserTest test
mvn -Dtest=LoginUserTest test
mvn -Dtest=AddProductToCartTest test
mvn -Dtest=CheckoutTest test
mvn -Dtest=NegativeLoginTest test
```

Chạy browser có giao diện (headed):

```bash
mvn clean test -Dheadless=false
```

Có thể cấu hình URL/browser/headless trong `src/test/resources/config.properties`.

## 5. Allure HTML report

Sau khi chạy test, kết quả raw được lưu tại `target/allure-results/`.

Tạo report tĩnh:

```bash
allure generate target/allure-results --clean -o allure-report
```

Mở report:

```bash
allure open allure-report
```

Hoặc xem nhanh bằng:

```bash
allure serve target/allure-results
```

Report hiển thị trạng thái passed/failed, thời gian thực thi, steps và attachment (screenshot khi test fail).

## 6. Danh sách test case

| Test | Nội dung |
|---|---|
| RegisterUserTest | Đăng ký tài khoản mới, xác nhận account created, logout |
| LoginUserTest | Tạo account dùng riêng cho test, logout rồi login lại, kiểm tra username, logout |
| AddProductToCartTest | Thêm 2 sản phẩm và kiểm tra tên, giá, số lượng trong cart |
| CheckoutTest | Login, thêm sản phẩm, checkout, kiểm tra delivery address, đặt hàng |
| NegativeLoginTest | Login với password sai và xác nhận thông báo lỗi |

## 7. Test data và tính độc lập

Email được sinh mới cho mỗi lần chạy để tránh lỗi do dữ liệu đã tồn tại. Các test Login và Checkout tự tạo account prerequisite của riêng test đó, do đó không phụ thuộc thứ tự chạy hoặc trạng thái của test Register.

Thông tin checkout là dữ liệu giả lập dùng riêng cho website demo. Không sử dụng thông tin cá nhân hoặc thẻ thanh toán thật.

## 8. Locator và assertion

Ưu tiên `data-qa`, ID, CSS selector có ý nghĩa và locator theo role/text. Không sử dụng absolute XPath. Các assertion kiểm tra URL, nội dung thông báo, username, product name/price/quantity, địa chỉ giao hàng và thông báo đặt hàng thành công.

## 9. Cấu hình

`src/test/resources/config.properties`:

```properties
base.url=https://automationexercise.com
browser=chromium
headless=true
timeout.ms=15000
```

Có thể override headless qua JVM option `-Dheadless=false`.

## 10. Lưu ý

- Website demo bên ngoài có thể thay đổi giao diện, dữ liệu sản phẩm hoặc trạng thái dịch vụ. Nếu locator không còn đúng, cập nhật Page Object tương ứng.
- Giá sản phẩm được đọc trực tiếp từ trang sản phẩm và đối chiếu lại trong cart thay vì hard-code giá, giúp test ít phụ thuộc dữ liệu thay đổi.
- Test checkout có thể phụ thuộc khả năng xử lý order của website demo tại thời điểm chạy.
