package MIXED;

import java.io.*;
import java.net.*;
import static java.nio.charset.StandardCharsets.UTF_8;

// Server dành riêng cho BaiMIXED. Chạy trước, để nguyên khi thử lại và bấm Stop khi xong.
public class ServerThu {
    public static void main(String[] args) throws Exception {
        InetAddress ip = InetAddress.getByName("127.0.0.1");
        try (ServerSocket tcp = new ServerSocket(12207, 1, ip);
             DatagramSocket udp = new DatagramSocket(12208, ip)) {
            udp.setSoTimeout(5000);
            System.out.println("Đã sẵn sàng. Mở BaiMIXED.java rồi nhấn Shift + F6.");
            while (true) {
                try (Socket s = tcp.accept()) {
                    s.setSoTimeout(5000);
                    DataInputStream in = new DataInputStream(s.getInputStream());
                    DataOutputStream out = new DataOutputStream(s.getOutputStream());
                    if (!in.readUTF().equals("SV01;DEMO")) {
                        System.out.println("Sai mã. Thử lại với SV01;DEMO.");
                        continue;
                    }
                    out.writeUTF("ID01");
                    out.writeInt(7);
                    out.writeInt(5);
                    out.flush();
                }
                DatagramPacket p = new DatagramPacket(new byte[256], 256);
                try {
                    udp.receive(p);
                    String kq = new String(p.getData(), 0, p.getLength(), UTF_8);
                    if (kq.equals("ID01;12")) System.out.println("Đúng! Đã nhận ID01;12");
                    else System.out.println("Nhận được " + kq + ". Cần gửi ID01;12.");
                } catch (SocketTimeoutException e) {
                    System.out.println("Chưa nhận đáp án. Gán kq rồi chạy lại BaiMIXED.java.");
                }
            }
        }
    }
}
