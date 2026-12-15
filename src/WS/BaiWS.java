package WS;

import soap.chuoi.*;

public class BaiWS {
    public static void main(String[] args) throws Exception {
        String sv = "B23DCCN856";
        String q = "Y8LJFc8J";

        CharacterService service = new CharacterService();
        SoapCharacterService port = service.getSoapCharacterServicePort();

        String data = port.requestString(sv, q);
        System.out.println(data);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Đảo chuỗi.
        // Ví dụ  HelloWorld → dlroWolleH
        String kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) port.submitString(sv, q, kq);
    }
}
