package RMI;

import java.rmi.registry.*;
import java.util.*;

public class MangByte {
    public static void main(String[] args) throws Exception {
        String sv = "B23DCCN856";
        String q = "DYyANupv";

        Registry r = LocateRegistry.getRegistry("36.50.135.242");
        ByteService cs = (ByteService) r.lookup("RMIByteService");

        byte[] a = cs.requestData(sv, q);
        System.out.println(Arrays.toString(a));

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Trả [byte ít xuất hiện nhất, số lần]. Nếu hòa, lấy byte gặp trước.
        // Ví dụ  [1,2,3,2,1] → [3,1]
        byte[] kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) cs.submitData(sv, q, kq);
    }
}
