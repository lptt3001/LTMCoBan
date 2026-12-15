package WS;

import soap.so.*;
import java.util.*;

public class Data {
    public static void main(String[] args) throws Exception {
        String sv = "B23DCCN856";
        String q = "lgOSxPgv";

        DataService service = new DataService();
        SoapDataService port = service.getSoapDataServicePort();

        List<Integer> a = port.getData(sv, q);
        System.out.println(a);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Ghép thành số lớn nhất.
        // Ví dụ  [3,30,34,5,9] → 9534330
        String kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) port.submitDataString(sv, q, kq);
    }
}
