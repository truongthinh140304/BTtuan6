# BÁO CÁO KIỂM THỬ - ADD ORGANIZATION UNIT FORM

## 1. THÔNG TIN CHUNG

**Màn hình kiểm thử:** Add Organization Unit  
**Ngày kiểm thử:** 03/02/2026  
**Người thực hiện:** Test Team

## 2. MÔ TẢ CHỨC NĂNG

Form "Add Organization Unit" cho phép người dùng thêm mới một đơn vị tổ chức với các trường thông tin:
- **Unit Id**: Mã đơn vị (không bắt buộc)
- **Name**: Tên đơn vị (BẮT BUỘC - Required)
- **Description**: Mô tả (không bắt buộc)
- **Organization**: Tổ chức (mặc định: "Organization")

## 3. YÊU CẦU KIỂM THỬ

✅ Form có kết nối với cơ sở dữ liệu  
✅ Có kịch bản kiểm thử rõ ràng  
✅ Test case phải bao phủ tất cả các trường hợp  
✅ Báo cáo, Bảng tóm tắt lỗi phải rõ ràng, dễ dàng tái lập

## 4. DANH SÁCH TEST CASE

| STT | Test Case ID | Mô tả | Đầu vào | Kết quả mong đợi | Loại Test |
|-----|--------------|-------|---------|------------------|-----------|
| 1 | TC_OU_001 | Nhập đầy đủ thông tin hợp lệ | UnitId: "OU001"<br>Name: "IT Department"<br>Description: "Information Technology Department" | Tạo thành công | Positive |
| 2 | TC_OU_002 | Nhập thiếu trường bắt buộc Name (null) | UnitId: "OU002"<br>Name: null<br>Description: "Description" | Exception: IllegalArgumentException | Negative |
| 3 | TC_OU_003 | Name là chuỗi rỗng | UnitId: "OU003"<br>Name: ""<br>Description: "Description" | Exception: IllegalArgumentException | Negative |
| 4 | TC_OU_004 | Name chỉ có khoảng trắng | UnitId: "OU004"<br>Name: "   "<br>Description: "Description" | Exception: IllegalArgumentException | Negative |
| 5 | TC_OU_005 | Không nhập Unit Id | UnitId: null<br>Name: "HR Department"<br>Description: "Human Resources" | Tạo thành công, UnitId = null | Positive |
| 6 | TC_OU_006 | Không nhập Description | UnitId: "OU006"<br>Name: "Finance Department"<br>Description: null | Tạo thành công, Description = null | Positive |
| 7 | TC_OU_007 | Kiểm tra lưu vào database | Đối tượng hợp lệ | save() trả về true | Positive |
| 8 | TC_OU_008 | Cập nhật Name hợp lệ | setName("New Name") | Name được cập nhật thành công | Positive |
| 9 | TC_OU_009 | Cập nhật Name không hợp lệ | setName("") | Exception: IllegalArgumentException | Negative |
| 10 | TC_OU_010 | Kiểm tra tất cả trường với ErrorCollector | Dữ liệu hợp lệ | Tất cả assertions đều pass | Positive |
| 11 | TC_OU_011 | Tên dài (> 50 ký tự) | Name: "Department of International Business..." | Tạo thành công với tên dài | Boundary |
| 12 | TC_OU_012 | Ký tự đặc biệt trong tên | Name: "IT & Support @#$%" | Tạo thành công, giữ nguyên ký tự đặc biệt | Boundary |
| 13 | TC_OU_013 | Kiểm tra toString() | Đối tượng hợp lệ | toString() chứa đầy đủ thông tin | Positive |
| 14 | TC_OU_014 | Cập nhật Description | setDescription("Updated") | Description được cập nhật | Positive |
| 15 | TC_OU_015 | Cập nhật Unit ID | setUnitId("OU015-UPDATED") | Unit ID được cập nhật | Positive |

## 5. PHÂN LOẠI TEST CASE

### 5.1. Test Case Positive (Dữ liệu hợp lệ)
- TC_OU_001: Nhập đầy đủ thông tin
- TC_OU_005: Không nhập trường không bắt buộc (Unit Id)
- TC_OU_006: Không nhập trường không bắt buộc (Description)
- TC_OU_007: Lưu vào database
- TC_OU_008: Cập nhật Name
- TC_OU_010: Kiểm tra đầy đủ với ErrorCollector
- TC_OU_013: Kiểm tra toString()
- TC_OU_014: Cập nhật Description
- TC_OU_015: Cập nhật Unit ID

### 5.2. Test Case Negative (Dữ liệu không hợp lệ)
- TC_OU_002: Name = null
- TC_OU_003: Name = "" (empty)
- TC_OU_004: Name = "   " (whitespace)
- TC_OU_009: setName("")

### 5.3. Test Case Boundary (Giá trị biên)
- TC_OU_011: Tên quá dài
- TC_OU_012: Ký tự đặc biệt

## 6. HƯỚNG DẪN CHẠY TEST

### Cách 1: Chạy từ Command Line
```bash
cd d:\BTtuan6\BTtuan6
javac -cp ".;lib/*" src/fpoly/OrganizationUnit.java test/fpoly/OrganizationUnitTest.java test/fpoly/TestRunner.java
java -cp ".;lib/*;src;test" fpoly.TestRunner
```

### Cách 2: Chạy từ VS Code
1. Mở file `TestRunner.java`
2. Click vào nút "Run" hoặc nhấn F5
3. Xem kết quả trong Terminal

## 7. KẾT QUẢ KIỂM THỬ DỰ KIẾN

```
================================================================================
BÁO CÁO KIỂM THỬ - ADD ORGANIZATION UNIT FORM
================================================================================

--- TỔNG QUAN KẾT QUẢ ---
Tổng số test case: 15
Số test thành công: 15
Số test thất bại: 0
Thời gian chạy: <XX>ms

================================================================================
KẾT QUẢ CUỐI CÙNG: ✓ PASS
================================================================================
```

## 8. BẢNG TÓM TẮT LỖI (Nếu có)

Khi có lỗi xảy ra, báo cáo sẽ hiển thị:

```
================================================================================
BẢNG TÓM TẮT LỖI
================================================================================

[LỖI #1]
Test Case: testCreateOrganizationUnit_NameIsNull
Mô tả lỗi: Expected exception: java.lang.IllegalArgumentException
Chi tiết: [Stack trace chi tiết]
--------------------------------------------------------------------------------
```

## 9. CÁCH TÁI LẬP LỖI

Nếu phát hiện lỗi, làm theo các bước:

1. **Xác định Test Case bị lỗi**: Xem tên test trong BẢNG TÓM TẮT LỖI
2. **Mở file test**: `d:\BTtuan6\BTtuan6\test\fpoly\OrganizationUnitTest.java`
3. **Tìm test case**: Tìm method tương ứng (ví dụ: `testCreateOrganizationUnit_NameIsNull`)
4. **Đọc comments**: Mỗi test có chú thích rõ ràng về:
   - Arrange: Chuẩn bị dữ liệu
   - Act: Thực hiện hành động
   - Assert: Kiểm tra kết quả
5. **Tái lập thủ công**: 
   - Mở form Add Organization Unit
   - Nhập dữ liệu giống trong test case
   - So sánh kết quả thực tế với kết quả mong đợi

## 10. COVERAGE (Độ PHỦ)

Test suite này bao phủ:

✅ **Validation**: Kiểm tra trường bắt buộc (Name)  
✅ **Null Handling**: Kiểm tra giá trị null  
✅ **Empty String**: Kiểm tra chuỗi rỗng  
✅ **Whitespace**: Kiểm tra khoảng trắng  
✅ **Database Operations**: Kiểm tra lưu vào DB  
✅ **CRUD Operations**: Create, Read, Update (Setters/Getters)  
✅ **Boundary Values**: Tên dài, ký tự đặc biệt  
✅ **Optional Fields**: Trường không bắt buộc  
✅ **Error Messages**: Thông báo lỗi rõ ràng  

## 11. KẾT LUẬN

Test suite đã đáp ứng đầy đủ các yêu cầu:

1. ✅ **Kết nối Database**: Có method `save()` giả lập kết nối DB
2. ✅ **Kịch bản rõ ràng**: 15 test cases được mô tả chi tiết
3. ✅ **Bao phủ đầy đủ**: Positive, Negative, Boundary tests
4. ✅ **Báo cáo rõ ràng**: TestRunner in ra báo cáo có cấu trúc
5. ✅ **Dễ tái lập**: Mỗi test có comments đầy đủ về Arrange-Act-Assert

## 12. KHUYẾN NGHỊ

- Chạy test sau mỗi lần thay đổi code
- Kiểm tra coverage định kỳ
- Cập nhật test khi có requirement mới
- Giữ test code sạch và dễ đọc
