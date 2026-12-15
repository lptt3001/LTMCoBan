package TCP;

import java.io.*;
import java.net.*;

public class Data {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("36.50.135.242", 2207);
        s.setSoTimeout(5000);
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        out.writeUTF("B23DCCN856;A3HySm0N");
        out.flush();

        int a = in.readInt();
        int b = in.readInt();
        System.out.println(a + " " + b);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Tính tổng và tích của a, b. Gán kq = new int[]{tong, tich}.
        // Ví dụ  7, 5 → [12, 35]
        int[] kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) {
            out.writeInt(kq[0]);
            out.writeInt(kq[1]);
            out.flush();
        }
        s.close();
    }
}
