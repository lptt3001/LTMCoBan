package TCP;

import java.io.*;
import java.net.*;

public class DataChuoi {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("36.50.135.242", 2207);
        s.setSoTimeout(5000);
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        out.writeUTF("B23DCCN856;EeNk74uX");
        out.flush();

        String data = in.readUTF();
        int shift = in.readInt();
        System.out.println(data + " " + shift);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Dịch mỗi chữ cái tiến shift vị trí. Giữ nguyên ký tự khác.
        // Ví dụ  AbZ!, 3 → DeC!
        String kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) {
            out.writeUTF(kq);
            out.flush();
        }
        s.close();
    }
}
