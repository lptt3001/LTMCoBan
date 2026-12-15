package WS;

import soap.chuoi.*;
import java.util.*;

public class KyTu {
    public static void main(String[] args) throws Exception {
        String sv = "B23DCCN856";
        String q = "anFUt72d";

        CharacterService service = new CharacterService();
        SoapCharacterService port = service.getSoapCharacterServicePort();

        List<Integer> a = port.requestCharacter(sv, q);
        System.out.println(a);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Xoay phải theo a.get(0).
        // Ví dụ  [97,98,99,100] → [100,97,98,99]
        List<Integer> kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) port.submitCharacterCharArray(sv, q, kq);
    }
}
