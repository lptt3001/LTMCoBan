package MIXED;

import java.io.*;
import java.net.*;
import static java.nio.charset.StandardCharsets.UTF_8;

public class BaiMIXED {
    public static void main(String[] args) throws Exception {
        // Bài tự luyện trên máy. Chạy ServerThu.java trước.
        InetAddress ip = InetAddress.getByName("127.0.0.1");
        Socket tcp = new Socket(ip, 12207);
        tcp.setSoTimeout(5000);
        DataOutputStream out = new DataOutputStream(tcp.getOutputStream());
        DataInputStream in = new DataInputStream(tcp.getInputStream());
        out.writeUTF("SV01;DEMO");
        out.flush();

        String id = in.readUTF();
        int a = in.readInt();
        int b = in.readInt();
        tcp.close();
        System.out.println(a + " " + b);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Cộng hai số a và b. Gán kq = String.valueOf(a + b).
        // Ví dụ  7, 5 → 12
        String kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) {
            DatagramSocket udp = new DatagramSocket();
            byte[] buf = (id + ";" + kq).getBytes(UTF_8);
            udp.send(new DatagramPacket(buf, buf.length, ip, 12208));
            udp.close();
        }
    }
}
