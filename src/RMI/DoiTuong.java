package RMI;

import java.rmi.registry.*;
import java.util.*;

public class DoiTuong {
    public static void main(String[] args) throws Exception {
        String sv = "B23DCCN856";
        String q = "hhPuotWZ";

        Registry r = LocateRegistry.getRegistry("36.50.135.242");
        ObjectService cs = (ObjectService) r.lookup("RMIObjectService");

        TicketSla x = (TicketSla) cs.requestObject(sv, q);
        System.out.println(x.getPriority() + " " + x.getOpenedHoursAgo());

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Hạn theo giờ của CRITICAL, HIGH, MEDIUM, LOW lần lượt là 2, 8, 24, 72.
        // Đúng hạn dùng MONITOR. Quá hạn dùng ESCALATE_L1, riêng CRITICAL hoặc trên 96 giờ dùng ESCALATE_L2.
        // Ví dụ  HIGH, 10 → true | ESCALATE_L1. Sửa x rồi gán kq = x.
        TicketSla kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) cs.submitObject(sv, q, kq);
    }
}
