# Quản lý chuỗi nhà trọ

Đồ án Cơ sở dữ liệu, Nhóm 2, lớp 75DCHT22, Trường Đại học Công nghệ Giao thông Vận tải.

Hệ thống quản lý phòng, khách thuê, hợp đồng, điện nước, hóa đơn, thanh toán và sự cố tại nhiều cơ sở. Ứng dụng dự kiến dùng Java Swing, JDBC và SQL Server.

## Cấu trúc dự án

| Đường dẫn | Nội dung | Phụ trách |
|---|---|---|
| [database-design/](database-design/) | Lược đồ, ràng buộc, ERD và dữ liệu mẫu | Trọng Diệp |
| [database-programming/](database-programming/) | Thủ tục, hàm, view, trigger, chỉ mục, phân quyền và kiểm thử SQL | Xuân Chiến |
| [src/](src/) | Backend Java, giao diện Swing và kiểm thử ứng dụng | Xuân Bắc và Long Dũng |
| [docs/](docs/) | Đặc tả, biên bản kiểm thử, báo cáo và slide | Hồng Ánh và Long Dũng |

## Bàn giao bài

Mỗi thành viên đưa phần việc vào thư mục cá nhân trên `develop`. Người tổng hợp chọn các tệp đã kiểm tra và sắp xếp theo bảng trên. Không ghép toàn bộ `develop` vào `main`.

## Bắt đầu

1. Clone kho bằng tài khoản cá nhân và chọn thư mục theo [hướng dẫn đóng góp](CONTRIBUTING.md).
2. Giữ `database-design/` và `database-programming/` cùng cấp. Khi đưa script từ máy cá nhân lên, cập nhật đường dẫn thư mục cũ tương ứng. Giữ nguyên tên CSDL trong câu lệnh SQL.
3. Khi có mã nguồn Java, mở pom.xml bằng IDE hỗ trợ Maven. Cấu hình ban đầu dùng JDK 17 và Microsoft JDBC Driver. Dùng `mvn test` để chạy các kiểm thử Java đã tích hợp.

Hồng Ánh phụ trách phần giới thiệu. Các tệp SQL và Java ban đầu là khung chờ tích hợp. Các tệp .gitkeep chỉ giữ chỗ cho thư mục trống. Khung dự án chưa bao gồm ứng dụng hoàn chỉnh. Không đưa mật khẩu hoặc bản sao lưu CSDL lên GitHub.
