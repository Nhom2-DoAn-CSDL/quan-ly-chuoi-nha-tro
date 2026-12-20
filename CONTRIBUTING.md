# Phân công và quy trình đóng góp

| Thành viên | Thư mục trên develop | Phần việc |
|---|---|---|
| Hồng Ánh | `anh-docs` | Đặc tả, quản lý tiến độ, báo cáo và slide |
| Nguyễn Trọng Diệp | `diep-database` | Thiết kế CSDL, chuẩn hóa, từ điển dữ liệu và dữ liệu mẫu |
| Ngô Hồng Xuân Chiến | `chien-dba` | Lập trình SQL, phân quyền và đo hiệu năng |
| Lê Xuân Bắc | `bac-backend` | JDBC, DAO, Service và cấu hình Maven |
| Hồ Long Dũng | `dung-frontend` | Java Swing, kiểm thử ứng dụng và biên bản T01–T12 |

Hồng Ánh cập nhật bảng phân công. Xuân Bắc và Long Dũng cùng phụ trách Main.java và kiểm thử Java.

## Bàn giao và tổng hợp

1. Dùng tài khoản cá nhân, chọn nhánh `develop` rồi mở đúng thư mục của mình trong bảng trên.
2. Cập nhật phần việc, kiểm tra tệp trước khi tải lên và ghi rõ nội dung thay đổi trong commit. Không đưa mật khẩu, cấu hình riêng hoặc bản sao lưu CSDL vào kho.
3. Khi đổi tên bảng, cột hoặc tham số thủ tục, báo cho các thành viên phụ trách SQL và Java.
4. Người tổng hợp lấy các tệp đã kiểm tra từ từng thư mục và đưa vào đúng vị trí trên `main` theo README. Không ghép nguyên nhánh `develop` vào `main` vì hai nhánh có cấu trúc khác nhau.
