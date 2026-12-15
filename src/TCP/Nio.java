package TCP;

import java.io.*;
import java.net.*;
import java.nio.*;
import java.nio.channels.SocketChannel;
import static java.nio.charset.StandardCharsets.UTF_8;

public class Nio {
    public static void main(String[] args) throws Exception {
        SocketChannel s = SocketChannel.open(new InetSocketAddress("36.50.135.242", 2211));
        gui(s, "B23DCCN856;b96wFxeI");

        String data = nhan(s) + nhan(s) + nhan(s); // Đề này gửi 3 phần.
        System.out.println(data);

        // ===== XỬ LÝ TẠI ĐÂY =====
        // Tách phương thức, đường dẫn và Host từ yêu cầu HTTP.
        // Ví dụ  GET /a?b=2 và Host: a.vn → GET;/a?b=2;a.vn
        String kq = null;


        // ===== GỬI KẾT QUẢ =====
        if (kq != null) gui(s, kq);
        s.close();
    }

    // Mỗi phần bắt đầu bằng 4 byte ghi độ dài, sau đó là nội dung.
    static ByteBuffer docDu(SocketChannel s, int n) throws IOException {
        if (n < 0 || n > 1_048_576) throw new IOException("Độ dài không hợp lệ");
        ByteBuffer b = ByteBuffer.allocate(n);
        while (b.hasRemaining()) {
            if (s.read(b) < 0) throw new EOFException();
        }
        return b.flip();
    }

    static String nhan(SocketChannel s) throws IOException {
        int n = docDu(s, 4).getInt();
        return UTF_8.decode(docDu(s, n)).toString();
    }

    static void gui(SocketChannel s, String text) throws IOException {
        byte[] a = text.getBytes(UTF_8);
        ByteBuffer b = ByteBuffer.allocate(4 + a.length);
        b.putInt(a.length).put(a).flip();
        while (b.hasRemaining()) s.write(b);
    }
}
