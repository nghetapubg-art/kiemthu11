# SOF3041 – Đề mẫu

Mở pom.xml trong IntelliJ với JDK 21. Chạy `mvn verify` để build và chạy JUnit 5.

- Phần 1 cộng các giá trị thuộc [1, 1000], tính cả phần tử lặp. Mảng rỗng cho 0, null báo lỗi.
- Phần 2 dùng mã sinh viên làm khóa cố định. Điểm thuộc [0, 10], tuổi và kỳ học phải dương. Các trường chuỗi không được null, rỗng hoặc toàn khoảng trắng. Dữ liệu sai giữ nguyên bản ghi cũ.
- Phần 3 cần Chrome. Trong IntelliJ tạo cấu hình JUnit cho VitimexIT, đặt hai biến môi trường VITIMEX_EMAIL và VITIMEX_PASSWORD với email mới và mật khẩu riêng cho tài khoản thử. Chạy lớp này hoặc dùng `mvn -Dtest=VitimexIT test` khi đã đặt biến trong terminal. Thao tác này tạo tài khoản thật tên Nguyen An. Chỉ chạy khi được phép. Hoàn tất xác minh nếu trang yêu cầu. Script chờ tối đa 120 giây mỗi bước và giả định đăng ký xong sẽ đăng nhập tự động. Nếu trang đổi giao diện hoặc yêu cầu kích hoạt riêng, cần kiểm tra lại luồng.
- Phần 4 tạo kho GitHub trống, chạy `git remote add origin URL_KHO` với URL thực rồi `git push -u origin HEAD`. Mở Actions → Java CI để xem kết quả. Workflow chạy khi push hoặc mở pull request. VitimexIT được chạy riêng để tránh tạo tài khoản mỗi lần build.
