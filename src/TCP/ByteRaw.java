package TCP;

import java.io.*;
import java.net.*;
import static java.nio.charset.StandardCharsets.UTF_8;

public class ByteRaw {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("36.50.135.242", 2206);
        s.setSoTimeout(5000);
        InputStream in = s.getInputStream();
        OutputStream out = s.getOutputStream();
        out.write("B23DCCN856;Qo47V0qm".getBytes(UTF_8));
        out.flush();

        // Đề không có độ dài gói. Tạm dừng khi đã nhận dữ liệu và chờ thêm 300 ms.
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        byte[] b = new byte[4096];
        try {
            int n;
            while ((n = in.read(b)) != -1) {
                buf.write(b, 0, n);
                if (b[n - 1] == '\n') break;
                s.setSoTimeout(300);
            }
        } catch (SocketTimeoutException e) {
            if (buf.size() == 0) throw e;
        }
        String data = buf.toString(UTF_8).trim();
        System.out.println(data);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Tìm số phân biệt lớn thứ hai và vị trí đầu tiên của nó, tính từ 0.
        // Ví dụ  1,3,9,19,33,20 → 20,5
        String kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) {
            out.write(kq.getBytes(UTF_8));
            out.flush();
        }
        s.close();
    }
}
