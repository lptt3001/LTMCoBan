package UDP;

import java.net.*;
import static java.nio.charset.StandardCharsets.UTF_8;

public class BaiUDP {
    public static void main(String[] args) throws Exception {
        DatagramSocket s = new DatagramSocket();
        s.setSoTimeout(5000);
        InetAddress ip = InetAddress.getByName("36.50.135.242");
        int port = 2207;

        String ma = ";B23DCCN856;lM6D3DAN";
        byte[] b = ma.getBytes(UTF_8);
        s.send(new DatagramPacket(b, b.length, ip, port));

        byte[] buf = new byte[8192];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        String raw = new String(p.getData(), 0, p.getLength(), UTF_8);
        String[] a = raw.split(";", 2);
        String id = a[0];
        String data = a[1];
        System.out.println(data);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Tìm số lớn nhất và nhỏ nhất trong data. Phần gửi tự thêm id.
        // Ví dụ  1,5,3,9,2 → 9,1
        String kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) {
            b = (id + ";" + kq).getBytes(UTF_8);
            s.send(new DatagramPacket(b, b.length, ip, port));
        }
        s.close();
    }
}
