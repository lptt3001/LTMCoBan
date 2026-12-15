package TCP;

import java.io.*;
import java.net.*;
import java.util.*;

public class DoiTuong {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("36.50.135.242", 2209);
        s.setSoTimeout(5000);
        ObjectOutputStream out = new ObjectOutputStream(s.getOutputStream());
        out.writeObject("B23DCCN856;pROYy8FD");
        out.flush();

        ObjectInputStream in = new ObjectInputStream(s.getInputStream());
        in.setObjectInputFilter(ObjectInputFilter.Config.createFilter("TCP.Laptop;!*"));
        Laptop x = (Laptop) in.readObject();
        System.out.println(x.name + " " + x.quantity);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Đổi chỗ từ đầu và cuối trong x.name, đảo số x.quantity. Trả lại x.
        // Ví dụ  T520 thinkpad lenovo | 1899 → lenovo thinkpad T520 | 9981
        Laptop kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) {
            out.writeObject(kq);
            out.flush();
        }
        s.close();
    }
}
