- Lý do việc chỉ in log không thể ngăn chặn phương thức gốc:
Cơ chế của `@Before` Advice là chỉ chạy thêm một đoạn code phụ trước khi phương thức gốc được thực thi.
    Nếu đoạn code phụ này chạy xong, Spring AOP sẽ coi như không có chuyện gì xảy ra và 
tiếp tục cho luồng chạy nhảy vào phương thức gốc.

--> Để chặn luồng chạy và ngăn không cho phương thức gốc thực thi,phải ném ra một Exception
ngay trong `@Before`. Khi gặp Exception, chương trình sẽ lập tức dừng luồng xử lý hiện tại, 
phương thức gốc sẽ không bao giờ được chạm tới.



