package RMI;

import java.rmi.registry.*;
import java.util.*;

public class Data {
    public static void main(String[] args) throws Exception {
        String sv = "B23DCCN856";
        String q = "1tZP7wf0";

        Registry r = LocateRegistry.getRegistry("36.50.135.242");
        DataService cs = (DataService) r.lookup("RMIDataService");

        Object raw = cs.requestData(sv, q);
        int[] a;
        if (raw instanceof int[]) {
            a = (int[]) raw;
        } else {
            List<?> list = raw instanceof Integer[] ? Arrays.asList((Integer[]) raw) : (List<?>) raw;
            a = new int[list.size()];
            for (int i = 0; i < a.length; i++) a[i] = ((Number) list.get(i)).intValue();
        }
        System.out.println(Arrays.toString(a));

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Tìm vị trí các đỉnh cục bộ. Đánh số từ 1, hai đầu chỉ so sánh một phía.
        // Ví dụ  [3,8,5,10,7] → [2,4]
        List<Integer> kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) cs.submitData(sv, q, kq);
    }
}
