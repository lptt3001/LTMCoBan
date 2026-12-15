# LTMCoBan

Mở **File → Open Project → LTMCoBan** trong NetBeans với JDK 17 trở lên. Vào **Source Packages** và chọn một trong 5 file chính.

| Mở file | Dữ liệu nhận | Việc cần làm |
| --- | --- | --- |
| [TCP → BaiTCP.java](src/TCP/BaiTCP.java) | Chuỗi `data` | Lọc tên miền kết thúc bằng `.edu` |
| [UDP → BaiUDP.java](src/UDP/BaiUDP.java) | Chuỗi `data` đã tách ID | Tìm số lớn nhất và nhỏ nhất, viết theo dạng `9,1` |
| [RMI → BaiRMI.java](src/RMI/BaiRMI.java) | Chuỗi `data` | Mã hóa đường dẫn URI |
| [WS → BaiWS.java](src/WS/BaiWS.java) | Chuỗi `data` | Đảo chuỗi |
| [MIXED → BaiMIXED.java](src/MIXED/BaiMIXED.java) | Hai số `a`, `b` từ TCP | Gửi tổng qua UDP trên máy của bạn |

## Làm thử một bài

1. Mở `WS/BaiWS.java`. Kiểm tra mã sinh viên và mã câu hỏi. Thư viện WS có sẵn trong `lib`.
2. Tìm dòng `String kq = null;`. Viết thêm dòng sau **ngay bên dưới** rồi lưu file.

```java
kq = new StringBuilder(data).reverse().toString();
```

3. Bấm **Shift + F6** hoặc chuột phải trong file → **Run File**. F6 chạy theo lớp chính của project nên có thể chạy nhầm bài.
4. Xem dữ liệu ở **Output**. Nếu làm trên DB-Lab, kiểm tra trạng thái bài trên web. `BUILD SUCCESSFUL` chỉ cho biết chương trình đã chạy xong.

TCP, UDP, RMI và WS dùng mã sinh viên trong ảnh và kết nối đến server của đề ngay khi chạy. Nếu `kq` còn là `null`, chương trình chỉ xin dữ liệu và in ra. Khi đã gán `kq`, chạy lại để nhận dữ liệu mới, xử lý và gửi kết quả trong cùng lượt. Không chờ nhập bằng bàn phím vì đề có giới hạn thời gian.

## Tập trên máy với MIXED

Đây là ví dụ tự luyện do chưa có đề MIXED của lớp. Chạy [ServerThu.java](src/MIXED/ServerThu.java) trước. Trong `BaiMIXED.java`, thêm `kq = String.valueOf(a + b);` dưới dòng khai báo `kq`. Chạy file đó và xem tab Output của server. Nếu đúng sẽ thấy `Đúng! Đã nhận ID01;12`. Bấm **Stop** ở tab server khi tập xong.

## Khi gặp đề khác

Các file còn lại trong từng gói dùng cho những kiểu dữ liệu khác. Chọn file có đúng luồng hoặc phương thức đề yêu cầu, rồi đổi mã câu hỏi, địa chỉ và cổng theo đề. Ví dụ TCP dùng `readInt()` thì mở `TCP/Data.java`, còn `readUTF()` kèm `readInt()` thì mở `TCP/DataChuoi.java`. Riêng `TCP/ByteRaw.java` tạm coi 300 ms ngắt quãng là hết dữ liệu vì bài mẫu không cho độ dài. Nếu đề nêu độ dài hoặc dấu kết thúc, hãy đọc theo đề.

Xem [gợi ý cho từng bài](GoiY.md) khi cần đối chiếu phần xử lý.
