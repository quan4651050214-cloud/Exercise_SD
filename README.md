
# Shopping Cart - Design Patterns

## 1. Giới thiệu

Bài tập thiết kế và cài đặt Use Case quản lý giỏ hàng
và thanh toán, áp dụng bốn mẫu thiết kế GoF nhằm nâng
cao khả năng mở rộng, tái sử dụng và bảo trì mã nguồn.

- Học phần: Thiết kế phần mềm
- Lớp: CNPM 46E
- Ngôn ngữ lập trình: Java 21
- IDE: Eclipse
- Kiểm thử tự động: JUnit 5
- Quản lý mã nguồn: Git và GitHub

## 2. Thành viên và phân công công việc

| Thành viên | Vai trò | Nội dung phụ trách |
|---|---|---|
| Nguyễn Minh Quân | Nhóm trưởng | Phân tích yêu cầu, thiết kế kiến trúc, UML, Composite, Iterator, Money, Main, Unit Test, Integration Test, quản lý GitHub và tích hợp hệ thống |
| Bùi Minh Quốc | Thành viên | Decorator, Strategy, Unit Test tương ứng, phân tích khả năng mở rộng theo OCP và câu hỏi tư duy |

## 3. Design Patterns được áp dụng

| Design Pattern | Phân loại | Mục đích |
|---|---|---|
| Composite | Structural | Quản lý sản phẩm đơn lẻ và Combo lồng nhiều cấp |
| Iterator | Behavioral | Duyệt giỏ hàng mà không làm lộ cấu trúc lưu trữ |
| Decorator | Structural | Bổ sung và kết hợp các dịch vụ tùy chọn |
| Strategy | Behavioral | Thay đổi chính sách giảm giá tại runtime |

## 4. Chức năng chính

### Composite Pattern

- Quản lý sản phẩm đơn lẻ và Combo.
- Hỗ trợ Combo lồng nhau nhiều cấp.
- Tính tổng giá trị thông qua đa hình và đệ quy.

### Iterator Pattern

- Duyệt các phần tử trong giỏ hàng.
- Không truy cập trực tiếp danh sách lưu trữ nội bộ.
- Hiển thị thông tin và giá trị từng phần tử.

### Decorator Pattern

- Gói quà: 20.000 VNĐ.
- Bảo hiểm rơi vỡ: 50.000 VNĐ.
- Giao hàng hỏa tốc: 30.000 VNĐ.
- Hỗ trợ kết hợp nhiều dịch vụ.
- Thứ tự kết hợp không ảnh hưởng đến tổng chi phí.

### Strategy Pattern

- Không giảm giá.
- Giảm giá theo phần trăm.
- Giảm số tiền cố định khi đạt ngưỡng tối thiểu.
- Thay đổi chính sách giảm giá tại runtime.

## 5. Cấu trúc mã nguồn

Cấu trúc project sau khi tích hợp đầy đủ:

```text
Exercise_SD/
├── src/
│   ├── main/java/com/shoppingcart/
│   │   ├── composite/
│   │   ├── iterator/
│   │   ├── decorator/
│   │   ├── strategy/
│   │   ├── util/
│   │   └── Main.java
│   └── test/java/com/shoppingcart/
│       ├── composite/
│       ├── iterator/
│       ├── decorator/
│       ├── strategy/
│       ├── util/
│       └── integration/
├── .settings/
├── .classpath
├── .project
├── .gitignore
└── README.md
```

## 6. Hướng dẫn chạy chương trình

### Yêu cầu môi trường

- JDK 21.
- Eclipse IDE hỗ trợ Java 21.
- JUnit 5.

Project sử dụng Java thuần, không yêu cầu Maven
hoặc Gradle.

### Clone repository

```bash
git clone https://github.com/quan4651050214-cloud/Exercise_SD.git
```

### Import project vào Eclipse

1. Mở Eclipse IDE.
2. Chọn File > Import.
3. Chọn General > Existing Projects into Workspace.
4. Chọn thư mục Exercise_SD vừa clone.
5. Chọn project và nhấn Finish.

### Chạy chương trình

1. Mở file Main.java trong package com.shoppingcart.
2. Click chuột phải vào Main.java.
3. Chọn Run As > Java Application.

### Chạy kiểm thử tự động

1. Kiểm tra JUnit 5 trong Java Build Path.
2. Nếu chưa có, chọn Add Library > JUnit > JUnit 5.
3. Click chuột phải vào source folder src/test/java.
4. Chọn Run As > JUnit Test.

Thực hiện sau khi mã nguồn của cả hai thành viên
đã được tích hợp đầy đủ vào nhánh main.

## 7. Kịch bản thực nghiệm

Giỏ hàng gồm:

| Sản phẩm | Giá (VNĐ) |
|---|---:|
| Sách Design Patterns | 300.000 |
| Bút ký | 50.000 |
| Combo Sinh Viên | 600.000 |
| Tổng cộng | 950.000 |

Combo Sinh Viên bao gồm Tai nghe (400.000 VNĐ)
và Chuột (200.000 VNĐ).

Kết quả mong đợi:

| Kịch bản | Kết quả (VNĐ) |
|---|---:|
| Tổng tiền gốc | 950.000 |
| Gói quà và giao hàng hỏa tốc | 1.000.000 |
| Áp dụng giảm giá 10% | 900.000 |
| Áp dụng giảm giá cố định 150.000 VNĐ | 850.000 |

Hai chính sách giảm giá được áp dụng độc lập trên
tổng tiền sau dịch vụ, không cộng dồn giảm giá.

## 8. Kiểm thử tự động

Bộ kiểm thử được xây dựng bằng JUnit 5, bao gồm
53 ca kiểm thử đơn vị/thành phần và 1 ca kiểm thử
tích hợp.

| Nhóm kiểm thử | Số Test Case |
|---|---:|
| Composite | 12 |
| Iterator | 12 |
| Decorator | 14 |
| Strategy | 14 |
| Utility | 1 |
| Integration | 1 |
| Tổng cộng | 54 |

Các nội dung kiểm thử bao gồm:

- Kiểm tra tính đúng đắn của nghiệp vụ.
- Kiểm tra Combo lồng nhau nhiều cấp.
- Kiểm tra cơ chế duyệt giỏ hàng.
- Kiểm tra khả năng kết hợp các Decorator.
- Kiểm tra thay đổi Strategy tại runtime.
- Kiểm tra giá trị biên và dữ liệu không hợp lệ.
- Kiểm tra ngoại lệ và tràn số.
- Kiểm tra luồng tích hợp toàn bộ hệ thống.

Kết quả nghiệm thu mong đợi:

```text
Runs:     54/54
Errors:   0
Failures: 0
```

## 9. Nguyên lý thiết kế

Mã nguồn được tổ chức theo các nguyên lý SOLID:

- SRP: Phân tách trách nhiệm giữa các lớp.
- OCP: Mở rộng dịch vụ và chính sách giảm giá
  thông qua các lớp mới.
- LSP: Thay thế các đối tượng thông qua abstraction
  khi tuân thủ hợp đồng hành vi.
- ISP: Interface chỉ chứa các hành vi cần thiết.
- DIP: Phụ thuộc vào abstraction thay vì các lớp
  cài đặt cụ thể.

Áp dụng Java Code Convention, đóng gói dữ liệu,
đặt tên rõ ràng và tổ chức package theo chức năng.

## 10. Quản lý mã nguồn

| Branch | Mục đích |
|---|---|
| main | Phiên bản tích hợp chính thức |
| feat/Quan | Mã nguồn và kiểm thử do Quân phụ trách |
| feat/Quoc | Mã nguồn và kiểm thử do Quốc phụ trách |

Các thay đổi được quản lý thông qua commit và
Pull Request để theo dõi quá trình phát triển,
kiểm tra mã nguồn và tích hợp hệ thống.
