-- =========================================================================
-- KỊCH BẢN KIỂM THỬ CA BIÊN & RÀNG BUỘC CSDL (HỒ LONG DŨNG – 75DCHT21236)
-- Đồ án: Hệ thống Quản lý vận hành chuỗi nhà trọ (Nhóm 2 – 75DCHT22)
--
-- HƯỚNG DẪN AN TOÀN:
-- 1. Chỉ chạy trên CSDL thử nghiệm (KHÔNG chạy trên dữ liệu thật đang dùng).
-- 2. Mọi bài test đều chạy trong BEGIN TRAN ... ROLLBACK hoặc BEGIN TRY...CATCH
--    nên không làm thay đổi dữ liệu mẫu sau khi chạy xong.
-- 3. Đã chốt tên DB chính thức: QuanLyChuoiNhaTro (bỏ comment dòng dưới nếu chạy trực tiếp).
-- =========================================================================
-- USE [QuanLyChuoiNhaTro];
-- GO
SET NOCOUNT ON;

DECLARE @KetQua TABLE (
    MaTest VARCHAR(10),
    MoTa NVARCHAR(200),
    MaLoiKyVong INT,
    MaLoiThucTe INT,
    TrangThai VARCHAR(10),
    GhiChu NVARCHAR(255)
);

-- CB02: Trùng CCCD toàn chuỗi (BR02 / UNIQUE citizen_id)
BEGIN TRY
    BEGIN TRAN;
    DECLARE @cccd VARCHAR(12) = (SELECT TOP 1 citizen_id FROM dbo.tenants);
    INSERT INTO dbo.tenants(citizen_id, full_name, phone) VALUES (@cccd, N'Khách trùng CCCD', '0900000000');
    ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB02', N'Trùng CCCD khách thuê toàn chuỗi', 2627, 0, 'FAIL', N'Không chặn trùng CCCD!');
END TRY
BEGIN CATCH
    IF XACT_STATE() <> 0 ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB02', N'Trùng CCCD khách thuê toàn chuỗi', 2627, ERROR_NUMBER(),
        CASE WHEN ERROR_NUMBER() IN (2601, 2627) THEN 'PASS' ELSE 'FAIL' END, ERROR_MESSAGE());
END CATCH;

-- CB03a: Ngày kết thúc hợp đồng <= ngày bắt đầu (BR04 / CK_contracts_dates_money)
BEGIN TRY
    BEGIN TRAN;
    DECLARE @r1 BIGINT = (SELECT TOP 1 id FROM dbo.rooms WHERE status = 'AVAILABLE');
    DECLARE @t1 BIGINT = (SELECT TOP 1 id FROM dbo.tenants);
    DECLARE @s1 BIGINT = (SELECT TOP 1 id FROM dbo.staff_users);
    INSERT INTO dbo.contracts(contract_no, room_id, tenant_id, start_date, end_date, agreed_rent, created_by)
    VALUES ('TEST_CB03A', @r1, @t1, '2026-12-10', '2026-12-01', 3500000, @s1);
    ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB03a', N'Ngày kết thúc <= ngày bắt đầu hợp đồng', 547, 0, 'FAIL', N'Không chặn ngày sai!');
END TRY
BEGIN CATCH
    IF XACT_STATE() <> 0 ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB03a', N'Ngày kết thúc <= ngày bắt đầu hợp đồng', 547, ERROR_NUMBER(),
        CASE WHEN ERROR_NUMBER() = 547 THEN 'PASS' ELSE 'FAIL' END, ERROR_MESSAGE());
END CATCH;

-- CB03b: Giá thuê phòng <= 0 hoặc tiền cọc < 0 (BR04)
BEGIN TRY
    BEGIN TRAN;
    DECLARE @r2 BIGINT = (SELECT TOP 1 id FROM dbo.rooms WHERE status = 'AVAILABLE');
    DECLARE @t2 BIGINT = (SELECT TOP 1 id FROM dbo.tenants);
    DECLARE @s2 BIGINT = (SELECT TOP 1 id FROM dbo.staff_users);
    INSERT INTO dbo.contracts(contract_no, room_id, tenant_id, start_date, end_date, agreed_rent, deposit_amount, created_by)
    VALUES ('TEST_CB03B', @r2, @t2, '2026-12-01', '2027-12-01', 0, -1000, @s2);
    ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB03b', N'Giá thuê <= 0 hoặc cọc âm', 547, 0, 'FAIL', N'Không chặn số tiền âm!');
END TRY
BEGIN CATCH
    IF XACT_STATE() <> 0 ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB03b', N'Giá thuê <= 0 hoặc cọc âm', 547, ERROR_NUMBER(),
        CASE WHEN ERROR_NUMBER() = 547 THEN 'PASS' ELSE 'FAIL' END, ERROR_MESSAGE());
END CATCH;

-- CB06: Đổi đơn giá điện không phải ngày mùng 1 đầu tháng (BR05 / CK_fix_utility_rates)
BEGIN TRY
    BEGIN TRAN;
    DECLARE @b1 BIGINT = (SELECT TOP 1 id FROM dbo.branches);
    INSERT INTO dbo.utility_rates(branch_id, utility_type, unit_price, valid_from)
    VALUES (@b1, 'ELECTRIC', 4200, '2027-02-15');
    ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB06', N'Đơn giá điện đổi giữa tháng (ngày 15)', 547, 0, 'FAIL', N'Không chặn ngày != 1!');
END TRY
BEGIN CATCH
    IF XACT_STATE() <> 0 ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB06', N'Đơn giá điện đổi giữa tháng (ngày 15)', 547, ERROR_NUMBER(),
        CASE WHEN ERROR_NUMBER() = 547 THEN 'PASS' ELSE 'FAIL' END, ERROR_MESSAGE());
END CATCH;

-- CB07: Chồng lấn khoảng thời gian giá phòng (BR05 / trg_PreventOverlappingRoomRates = 50001)
BEGIN TRY
    BEGIN TRAN;
    DECLARE @rb BIGINT, @rt BIGINT, @vf DATE;
    SELECT TOP 1 @rb = branch_id, @rt = room_type_id, @vf = valid_from FROM dbo.room_rates WHERE valid_to IS NULL;
    INSERT INTO dbo.room_rates(branch_id, room_type_id, monthly_price, valid_from)
    VALUES (@rb, @rt, 9999999, DATEADD(DAY, 1, @vf));
    ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB07', N'Chồng lấn khoảng hiệu lực giá phòng', 50001, 0, 'FAIL', N'Trigger chưa chặn!');
END TRY
BEGIN CATCH
    IF XACT_STATE() <> 0 ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB07', N'Chồng lấn khoảng hiệu lực giá phòng', 50001, ERROR_NUMBER(),
        CASE WHEN ERROR_NUMBER() = 50001 THEN 'PASS' ELSE 'FAIL' END, ERROR_MESSAGE());
END CATCH;

-- CB09: Xóa vật lý phiếu thu (BR12 / trg_ProtectPayments = 50006)
BEGIN TRY
    BEGIN TRAN;
    DECLARE @pid BIGINT = (SELECT TOP 1 id FROM dbo.payments);
    DELETE FROM dbo.payments WHERE id = @pid;
    ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB09', N'Cấm xóa vật lý phiếu thu', 50006, 0, 'FAIL', N'Trigger chưa chặn DELETE!');
END TRY
BEGIN CATCH
    IF XACT_STATE() <> 0 ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB09', N'Cấm xóa vật lý phiếu thu', 50006, ERROR_NUMBER(),
        CASE WHEN ERROR_NUMBER() = 50006 THEN 'PASS' ELSE 'FAIL' END, ERROR_MESSAGE());
END CATCH;

-- CB10: Xóa vật lý hợp đồng (BR12 / trg_ProtectContracts = 50015)
BEGIN TRY
    BEGIN TRAN;
    DECLARE @cid BIGINT = (SELECT TOP 1 id FROM dbo.contracts);
    DELETE FROM dbo.contracts WHERE id = @cid;
    ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB10', N'Cấm xóa vật lý hợp đồng', 50015, 0, 'FAIL', N'Trigger chưa chặn DELETE!');
END TRY
BEGIN CATCH
    IF XACT_STATE() <> 0 ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB10', N'Cấm xóa vật lý hợp đồng', 50015, ERROR_NUMBER(),
        CASE WHEN ERROR_NUMBER() = 50015 THEN 'PASS' ELSE 'FAIL' END, ERROR_MESSAGE());
END CATCH;

-- CB11a: audit_logs thiếu cả staff_id và tenant_id (R07 / CK_al_actor)
BEGIN TRY
    BEGIN TRAN;
    INSERT INTO dbo.audit_logs(staff_id, tenant_id, [action], entity_name) VALUES (NULL, NULL, 'TEST', 'rooms');
    ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB11a', N'audit_logs cả staff_id và tenant_id NULL', 547, 0, 'FAIL', N'Không chặn!');
END TRY
BEGIN CATCH
    IF XACT_STATE() <> 0 ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB11a', N'audit_logs cả staff_id và tenant_id NULL', 547, ERROR_NUMBER(),
        CASE WHEN ERROR_NUMBER() = 547 THEN 'PASS' ELSE 'FAIL' END, ERROR_MESSAGE());
END CATCH;

-- CB11b: audit_logs có đồng thời cả staff_id và tenant_id (R07 / CK_al_actor)
BEGIN TRY
    BEGIN TRAN;
    INSERT INTO dbo.audit_logs(staff_id, tenant_id, [action], entity_name) VALUES (1, 1, 'TEST', 'rooms');
    ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB11b', N'audit_logs cả staff_id và tenant_id đều NOT NULL', 547, 0, 'FAIL', N'Không chặn!');
END TRY
BEGIN CATCH
    IF XACT_STATE() <> 0 ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB11b', N'audit_logs cả staff_id và tenant_id đều NOT NULL', 547, ERROR_NUMBER(),
        CASE WHEN ERROR_NUMBER() = 547 THEN 'PASS' ELSE 'FAIL' END, ERROR_MESSAGE());
END CATCH;

-- CB12: Gắn hóa đơn của hợp đồng 1 vào phiếu sự cố của hợp đồng 2 (FK kép)
BEGIN TRY
    BEGIN TRAN;
    DECLARE @c1 BIGINT, @c2 BIGINT, @rm2 BIGINT, @inv1 BIGINT;
    SELECT TOP 1 @c1 = id FROM dbo.contracts ORDER BY id;
    SELECT TOP 1 @c2 = id, @rm2 = room_id FROM dbo.contracts WHERE id <> @c1 ORDER BY id;
    SELECT TOP 1 @inv1 = id FROM dbo.invoices WHERE contract_id = @c1;
    INSERT INTO dbo.maintenance_tickets(ticket_no, room_id, contract_id, reported_by_type, category, title, repair_cost, payer_type, charge_method, charged_invoice_id)
    VALUES ('TEST_CB12', @rm2, @c2, 'STAFF', N'Điện', N'Test FK kép', 100000, 'TENANT', 'INVOICE', @inv1);
    ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB12', N'FK kép chặn gắn nhầm hóa đơn hợp đồng khác', 547, 0, 'FAIL', N'Không chặn!');
END TRY
BEGIN CATCH
    IF XACT_STATE() <> 0 ROLLBACK;
    INSERT INTO @KetQua VALUES ('CB12', N'FK kép chặn gắn nhầm hóa đơn hợp đồng khác', 547, ERROR_NUMBER(),
        CASE WHEN ERROR_NUMBER() = 547 THEN 'PASS' ELSE 'FAIL' END, ERROR_MESSAGE());
END CATCH;

SELECT * FROM @KetQua ORDER BY MaTest;
