Nguyên nhân gốc rễ là do sự thiếu vắng của tầng Filter Chain (Chuỗi bộ lọc) chặn trước các Request.

Trong kiến trúc của Spring Web (MVC/REST), khi một Client gửi một HTTP Request (ví dụ: GET /products), luồng xử lý cơ bản diễn ra như sau:

Request chạm vào DispatcherServlet (người gác cổng của Spring).

DispatcherServlet tìm kiếm trong bộ định tuyến (Handler Mapping) xem có Controller nào đang lắng nghe đường dẫn /products hay không.

Nó tìm thấy ProductController và gọi hàm getAllProducts().

Hàm trả về danh sách, DispatcherServlet đóng gói lại thành HTTP Response và gửi về cho Client.

Toàn bộ quá trình này không hề có một trạm kiểm soát vé nào. Spring Boot mặc định ưu tiên sự đơn giản và tốc độ phát triển (convention over configuration). Nếu bạn không khai báo rằng dự án này cần bảo mật (thông qua việc thêm thư viện Security), Spring sẽ tự động mở toang mọi cánh cửa, cho phép Request đi thẳng từ Client vào tận Controller mà không có bất kỳ rào cản nào.