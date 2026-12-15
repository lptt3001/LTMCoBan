package TCP;

import java.io.*;
import java.net.*;
import java.util.*;

public class BaiTCP {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("36.50.135.242", 2208);
        s.setSoTimeout(5000);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream(), "UTF-8"));
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(s.getOutputStream(), "UTF-8"));

        out.write("B23DCCN856;TpQ3JnmX");
        out.newLine();
        out.flush();

        String data = in.readLine();
        System.out.println(data);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Lọc các tên miền kết thúc bằng .edu, giữ nguyên thứ tự.
        // Ví dụ  a.edu, b.io, c.edu → a.edu, c.edu
        String kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) {
            out.write(kq);
            out.newLine();
            out.flush();
        }
        s.close();
    }
}
