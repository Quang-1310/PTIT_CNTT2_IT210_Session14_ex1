Trong Hibernate, khi thao tác với một thực thể đã được session.get(), mọi thay đổi trên đối tượng đó sẽ được đồng bộ xuống cơ sở dữ liệu
Thiếu tính nguyên tử: Đoạn code hiện tại thực hiện hai bước (Cập nhật đơn hàng và Trừ tiền) một cách rời rạc.

Lỗi xảy ra ở giữa: Khi lệnh throw new RuntimeException được kích hoạt, chương trình dừng lại và nhảy vào khối catch.

Dữ liệu bị "lọt": Do không có lệnh rollback(), lệnh session.update(order) thực hiện trước đó có thể đã kịp lưu trạng thái "PAID" vào Database ngay khi hàm kết thúc hoặc trong quá trình thực thi, trong khi bước trừ tiền ở bước 2 chưa bao giờ được chạy.

Vòng đời của Transaction đang bị thiếu những lệnh quan trọng nào?
Bắt đầu 1 transaction: session.beginTransaction()
Hoàn tất transaction: .commit()
Huỷ bỏ transaction khi có lỗi: .rollback