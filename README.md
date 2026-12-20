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

## Quy trình ghép bài

Mở Pull Request từ nhánh cá nhân vào `develop` để kiểm thử chung. Khi nhóm đã xác nhận kết quả, mở Pull Request từ `develop` vào `main` để chốt phiên bản nộp.

## Bắt đầu

1. Clone kho bằng tài khoản cá nhân và chọn nhánh theo [hướng dẫn đóng góp](CONTRIBUTING.md).
2. Giữ `database-design/` và `database-programming/` cùng cấp. Khi đưa script từ máy cá nhân lên, cập nhật đường dẫn thư mục cũ tương ứng. Giữ nguyên tên CSDL trong câu lệnh SQL.
3. Khi có mã nguồn Java, mở pom.xml bằng IDE hỗ trợ Maven. Cấu hình ban đầu dùng JDK 17 và Microsoft JDBC Driver. Dùng `mvn test` để chạy các kiểm thử Java đã tích hợp.

Các tệp .gitkeep chỉ giữ chỗ cho thư mục trống. Khung dự án chưa bao gồm ứng dụng hoàn chỉnh. Không đưa mật khẩu hoặc bản sao lưu CSDL lên GitHub.
