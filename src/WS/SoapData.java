package WS;

import soap.so.*;
import java.util.*;

public class SoapData {
    public static void main(String[] args) throws Exception {
        String sv = "B23DCCN856";
        String q = "u907aZse";

        DataService service = new DataService();
        SoapDataService port = service.getSoapDataServicePort();

        List<Integer> a = port.getData(sv, q);
        System.out.println(a);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Đếm chẵn và lẻ.
        // Ví dụ  [2,5,8] → [EVEN=2, ODD=1]
        List<String> kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) port.submitDataStringArray(sv, q, kq);
    }
}
