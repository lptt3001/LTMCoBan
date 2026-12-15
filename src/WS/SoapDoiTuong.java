package WS;

import soap.doi.*;

public class SoapDoiTuong {
    public static void main(String[] args) throws Exception {
        String sv = "B23DCCN856";
        String q = "TGJCIJsW";

        ObjectService service = new ObjectService();
        SoapObjectService port = service.getSoapObjectServicePort();

        ProductY x = port.requestProductY(sv, q);
        System.out.println(x.getPrice() + " " + x.getTaxRate() + " " + x.getDiscount());

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Tính giá sau thuế và giảm giá, trả x.
        // Ví dụ  Giá 1000, thuế 10%, giảm 5% → finalPrice = 1045
        ProductY kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) port.submitProductY(sv, q, kq);
    }
}
