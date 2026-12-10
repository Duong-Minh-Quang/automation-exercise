Phạm vi automation đã thực hiện:
Thực hiện những cái flow cơ bản có ghi trong phần Yêu cầu kĩ thuật

Các test case đã cover: 5
Các test case chưa cover: 0

Phân tích rủi ro automation:
- Flaky test: test pass/fail không ổn định do nhiều yếu tố (network, chưa load xong element...)
- Phụ thuộc vào môi trường test: có thể dẫn đến flaky test
- Locator không bền vững: dùng xpath/css selector dễ làm test case fail khi UI thay đổi
- Chi phí bảo trì tăng nếu test case ngày nhiều và không được kiểm tra định kì để loại bỏ bớt những test cases không còn cần thiết
- Bảo mật: lộ API key hardcore trong test script hoặc xài thẳng dữ liệu thật

Đề xuất cải thiện nếu có thêm thời gian:
Nghiên cứu cách xuất ra Allure Report để có thể coi được report mà chỉ cần file html

Task 1: Register user: thêm test case
- Màn hình đăng nhập/đăng kí: ở phần đăng kí người dùng mà nhập mail không có "@"
- Màn hình đăng kí: 
----xác nhận có những chỗ nhập nào yêu cầu bắt buộc và không bắt buộc, đủ số lượng trường nhập
----khi không nhập ở những trường bắt buộc (password, first name, last name, address, state, city, zipcode, mobile number)

Task 3: 
Thêm test case: verify có thể delete product khỏi giỏ hàng, nếu có thì trong giỏ hàng không còn tồn tại sản phẩm vừa mới xóa

Task 5:
Thêm test case: Verify sau khi delete account thì không còn đăng nhập được account đó nữa




