package WS;

import soap.doi.*;
import java.util.*;

public class DoiTuong {
    public static void main(String[] args) throws Exception {
        String sv = "B23DCCN856";
        String q = "ii1Tl6U8";

        ObjectService service = new ObjectService();
        SoapObjectService port = service.getSoapObjectServicePort();

        List<EmployeeY> a = port.requestListEmployeeY(sv, q);
        for (EmployeeY nv : a) System.out.println(nv.getStartDate());

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Ngày vào làm sớm đứng trước.
        // Ví dụ  A 2014, B 2008, C 2008 → B 2008, C 2008, A 2014. Giữ thứ tự khi trùng ngày.
        List<EmployeeY> kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) port.submitListEmployeeY(sv, q, kq);
    }
}
