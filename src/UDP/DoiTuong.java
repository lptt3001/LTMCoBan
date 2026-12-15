package UDP;

import java.io.*;
import java.net.*;
import java.util.*;
import static java.nio.charset.StandardCharsets.UTF_8;

public class DoiTuong {
    public static void main(String[] args) throws Exception {
        DatagramSocket s = new DatagramSocket();
        s.setSoTimeout(5000);
        InetAddress ip = InetAddress.getByName("36.50.135.242");
        int port = 2209;

        String ma = ";B23DCCN856;C7AbbRtl";
        byte[] b = ma.getBytes(UTF_8);
        s.send(new DatagramPacket(b, b.length, ip, port));

        byte[] buf = new byte[8192];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        // 8 byte đầu là requestId. Các byte sau chứa đối tượng.
        ByteArrayInputStream bytes = new ByteArrayInputStream(buf, 8, p.getLength() - 8);
        ObjectInputStream in = new ObjectInputStream(bytes);
        in.setObjectInputFilter(ObjectInputFilter.Config.createFilter("UDP.Student;!*"));
        Student x = (Student) in.readObject();
        System.out.println(x.name);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Chuẩn hóa x.name và tạo x.email, sau đó gán kq = x.
        // Ví dụ  nguyen van tuan nam → Nguyen Van Tuan Nam | namnvt@ptit.edu.vn
        Student kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) {
            ByteArrayOutputStream tmp = new ByteArrayOutputStream();
            tmp.write(buf, 0, 8);
            ObjectOutputStream out = new ObjectOutputStream(tmp);
            out.writeObject(kq);
            out.flush();
            b = tmp.toByteArray();
            s.send(new DatagramPacket(b, b.length, ip, port));
        }
        s.close();
    }
}
