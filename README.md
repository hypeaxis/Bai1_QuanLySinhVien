# Bài 1: Quản Lý Sinh Viên

## Mô tả
Ứng dụng quản lý danh sách sinh viên với các chức năng:
- Thêm sinh viên mới (Add)
- Xóa sinh viên (Delete)
- Cập nhật thông tin sinh viên (Update)
- Hiển thị danh sách sinh viên

## Chức năng chi tiết
1. **Thêm sinh viên**: Nhập họ tên và MSSV, nhấn nút "Add"
2. **Xóa sinh viên**: Nhấn nút "Xóa" trên từng phần tử trong danh sách
3. **Cập nhật sinh viên**: 
   - Nhấn vào phần tử trong danh sách
   - Thông tin sẽ hiển thị trong EditText
   - Chỉnh sửa thông tin và nhấn "Update"

## Cấu trúc dự án
```
Bai1_QuanLySinhVien/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/quanlysinhvien/
│   │       │   ├── MainActivity.kt
│   │       │   ├── Student.kt
│   │       │   └── StudentAdapter.kt
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   └── item_student.xml
│   │       │   ├── drawable/
│   │       │   └── values/
│   │       └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
└── settings.gradle
```

## Cách chạy
1. Mở Android Studio
2. Chọn "Open an Existing Project"
3. Chọn thư mục `Bai1_QuanLySinhVien`
4. Đợi Gradle sync hoàn tất
5. Nhấn Run (Shift+F10)

## Yêu cầu hệ thống
- Android Studio Flamingo trở lên
- Gradle 8.1.0
- Kotlin 1.9.0
- Min SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
