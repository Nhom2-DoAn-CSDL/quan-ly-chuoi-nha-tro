# Phân công và quy trình đóng góp

| Thành viên | Nhánh | Phần việc |
|---|---|---|
| Hồng Ánh | `anh-docs` | Đặc tả, quản lý tiến độ, báo cáo và slide |
| Nguyễn Trọng Diệp | `diep-database` | Thiết kế CSDL, chuẩn hóa, từ điển dữ liệu và dữ liệu mẫu |
| Ngô Hồng Xuân Chiến | `chien-dba` | Lập trình SQL, phân quyền và đo hiệu năng |
| Lê Xuân Bắc | `bac-backend` | JDBC, DAO, Service và cấu hình Maven |
| Hồ Long Dũng | `dung-frontend` | Java Swing, kiểm thử ứng dụng và biên bản T01–T12 |

## Ghép bài qua develop

1. Dùng tài khoản cá nhân. Chọn nhánh của mình trước khi sửa hoặc tải tệp lên.
2. Cập nhật từ `develop` trước khi bắt đầu. Ví dụ với nhánh Chiến, từ bản clone sạch chạy lần lượt `git fetch origin`, `git switch chien-dba`, `git merge origin/develop`.
3. Kiểm tra thay đổi, chạy thử phần liên quan và commit với mô tả cụ thể. Chỉ thêm tệp thuộc phần việc của mình.
4. Push lên nhánh cá nhân rồi mở Pull Request với nhánh đích `develop`. Ghi nội dung thay đổi, cách kiểm thử và các phụ thuộc.
5. Nhờ thành viên có phần việc liên quan rà soát trước khi ghép vào `develop`. Nếu sửa tên bảng, cột hoặc tham số thủ tục, trao đổi với cả nhóm SQL và Java.

6. Sau khi kiểm thử tích hợp trên `develop`, mở Pull Request vào `main` để chốt phiên bản chung.

Giữ thông tin đăng nhập ở máy cá nhân. Chỉ chia sẻ cấu hình mẫu đã bỏ thông tin bí mật. Bàn giao tệp .bak riêng.
