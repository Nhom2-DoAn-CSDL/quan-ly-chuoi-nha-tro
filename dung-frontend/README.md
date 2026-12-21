# Phân hệ Giao diện Java Swing (`dung-frontend`)

**Phụ trách:** Hồ Long Dũng – MSSV `75DCHT21236`  
**Công nghệ:** Java 17+, Java Swing, FlatLaf `3.5.4`, Maven

## Cấu trúc thư mục

- `src/main/java/Main.java`: Điểm khởi chạy ứng dụng (khởi tạo FlatLaf, mở `LoginDialog`, phân luồng `MainFrame` theo vai trò A01–A04).
- `src/main/java/ui/theme/`: Cấu hình Light/Dark theme, palette màu Enterprise, font `Segoe UI`, bộ icon vector Java2D.
- `src/main/java/ui/components/`: Thành phần dùng chung (`KpiCard`, `RoomCard`, `StatusBadge`, renderer bảng, validate, dialog xác nhận, `AsyncTask`).
- `src/main/java/ui/contract/`: DTO, `SessionContext`, `ServiceException` và các Service interface cần Backend của Xuân Bắc triển khai.
- `src/main/java/ui/mock/`: `MockBackendAdapter` (dữ liệu giả lập in-memory để chạy & kiểm thử UI độc lập, hiển thị rõ nhãn **CHẾ ĐỘ DEMO**).
- `src/main/java/ui/navigation/`: Hệ thống điều hướng `Route` & `AppNavigator` kiểm soát quyền truy cập A01–A04.
- `src/main/java/ui/admin/`: Màn hình phân hệ Quản trị / Vận hành (A01–A03, F01–F08).
- `src/main/java/ui/tenant/`: Màn hình Cổng khách thuê (A04, UC12–UC13).
- `src/test/java/ui/UiSelfTest.java`: Kiểm thử tự động RBAC, validation, công thức tính tiền tháng lẻ, luồng T02–T11 và khởi tạo toàn bộ màn hình Swing.

## Cách build & chạy (dùng Maven tích hợp NetBeans 21 nếu `mvn` chưa có trong PATH)

```powershell
$mvn = "C:\Program Files\NetBeans-21\netbeans\java\maven\bin\mvn.cmd"
& $mvn -o -f dung-frontend/pom.xml compile test-compile package
java -cp "dung-frontend/target/classes;C:\Users\holon\.m2\repository\com\formdev\flatlaf\3.5.4\flatlaf-3.5.4.jar" Main
```

## Tài khoản Demo (chế độ giả lập)

| Vai trò | Tên đăng nhập | Mật khẩu | Phạm vi |
|---|---|---|---|
| A01 – Chủ chuỗi (`ADMIN`) | `admin` | `123456` | Toàn chuỗi (3 cơ sở) |
| A02 – Quản lý (`MANAGER`) | `ql_caugiay` | `123456` | Cơ sở Cầu Giấy (`CS1`) |
| A02 – Quản lý (`MANAGER`) | `ql_hadong` | `123456` | Cơ sở Hà Đông (`CS2`) |
| A03 – Nhân viên (`STAFF`) | `nv_caugiay` | `123456` | Cơ sở Cầu Giấy (`CS1`) |
| A04 – Khách thuê (`TENANT`) | `khach_p201` | `123456` | Phòng P201 – Cầu Giấy |

> Tài liệu hợp đồng tích hợp Backend và đối chiếu tên DB: xem [../docs/02_HOP_DONG_TICH_HOP_BACKEND.md](../docs/02_HOP_DONG_TICH_HOP_BACKEND.md).
