package TCP;

import java.io.*;
import java.net.*;
import java.util.Base64;
import java.util.zip.*;
import static java.nio.charset.StandardCharsets.UTF_8;

public class Gzip {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("36.50.135.242", 2210);
        s.setSoTimeout(5000);
        GZIPOutputStream out = new GZIPOutputStream(s.getOutputStream(), true);
        out.write("B23DCCN856;1rBUGiMF\n".getBytes(UTF_8));
        out.flush();

        GZIPInputStream in = new GZIPInputStream(s.getInputStream());
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        int c;
        while ((c = in.read()) != -1 && c != '\n') buf.write(c);
        String data = buf.toString(UTF_8);
        System.out.println(data);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Nhận chuỗi đã giải nén. Đảo, mã hóa Base64 chuỗi đã đảo rồi nối bằng dấu |.
        // Ví dụ  123 → 321|MzIx
        String kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) {
            out.write((kq + "\n").getBytes(UTF_8));
            out.finish();
        }
        s.close();
    }
}
