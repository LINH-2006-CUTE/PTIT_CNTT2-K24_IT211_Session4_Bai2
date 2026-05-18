Phần 1 _lý thuyết
* POST:
- mục đích : Tạo mới một tài nguyên
- Tính Idempotent: Không có tính đồng nhất, mỗi lần send request nó sẽ tạo ra các đơn hàng khác nhau
 * PUT:
- mục đích : cập nhật toàn bộ dữ liệu đã có
- Tính Idempotent : Có tính đồng nhất, mỗi lần send request sẽ ghi đè đúng dữ liệu đó -> kết quả không thay đổi 
-> đồng nghiệp B đúng, phải dùng POST /api/v1/orders 
- đồng nghiệp  A sai vì : Put là cập nhật không phải đưa toàn bộ dữ liệu lên server 
