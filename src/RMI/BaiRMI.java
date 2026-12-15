package RMI;

import java.rmi.registry.*;
import java.net.*;

public class BaiRMI {
    public static void main(String[] args) throws Exception {
        String sv = "B23DCCN856";
        String q = "PDqbrdU8";

        Registry r = LocateRegistry.getRegistry("36.50.135.242");
        CharacterService cs = (CharacterService) r.lookup("RMICharacterService");

        String data = cs.requestCharacter(sv, q);
        System.out.println(data);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Mã hóa phần đường dẫn URI theo quy tắc của đề.
        // Ví dụ  Hello World! → Hello%20World!
        String kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) cs.submitCharacter(sv, q, kq);
    }
}
