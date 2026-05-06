# Phân tích lỗi "400 Bad Request" khi thiếu Cookie

## Mô tả vấn đề

Khách hàng **lần đầu truy cập** vào hệ thống (chưa có cookie `guest_name`).

Kỳ vọng:

* Hiển thị: **"Chào khách lạ"**

Thực tế:

* Bị lỗi **400 Bad Request**
* Exception:

  ```
  MissingRequestCookieException: Missing cookie 'guest_name'
  ```

---

## Phân tích nguyên nhân

Trong Controller, tham số được khai báo dạng:

```java
@CookieValue("guest_name") String guestName
```

Mặc định của Spring:

> `@CookieValue` là **required = true**

---

##  Điều gì xảy ra khi request tới?

###  Bước 1: Client gửi request

```
GET /home
```

 Nhưng **KHÔNG có cookie `guest_name`**

---

### ⚙️ Bước 2: Spring xử lý request

Trước khi chạy vào method controller, Spring sẽ:

* Tìm cookie `guest_name`
* Không thấy 

Ngay lập tức:

* Ném Exception:

  ```
  MissingRequestCookieException
  ```
* Trả về HTTP **400 Bad Request**

---

### Quan trọng

Lỗi xảy ra **TRƯỚC KHI method được gọi**

⟹ Code bên trong method:

```java
if (guestName == null) {
    // ...
}
```

**KHÔNG BAO GIỜ được chạy tới**

---

## Root cause (nguyên nhân gốc)

Không phải do:

* Logic if sai
* Biến guestName null

Mà là do:

> Spring không cho phép thiếu cookie khi `@CookieValue` để mặc định

---

## Kết luận

* `@CookieValue` mặc định `required = true`
* Nếu cookie không tồn tại → Spring ném lỗi ngay
* Method không được thực thi
* Do đó, `if (guestName == null)` là **vô dụng**

---