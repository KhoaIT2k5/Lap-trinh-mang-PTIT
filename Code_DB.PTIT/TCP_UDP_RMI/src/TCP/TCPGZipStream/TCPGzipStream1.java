package TCP.TCPGZipStream;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class TCPGzipStream1 {
    private static final String SERVER_IP = "36.50.135.242";
    private static final int SERVER_PORT = 2210;
    private static final String STUDENT_CODE = "B23DCCN440";
    private static final String Q_CODE = "4YntwbXk";

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_IP, SERVER_PORT)) {
            socket.setSoTimeout(5000);

            // Một luồng GZIP duy nhất với syncFlush = true trong suốt phiên kết nối
            GZIPOutputStream gzos = new GZIPOutputStream(socket.getOutputStream(), true);
            Writer writer = new OutputStreamWriter(gzos, StandardCharsets.UTF_8);

            // a. Gửi mã sinh viên và mã câu hỏi (kèm '\n')
            writer.write(STUDENT_CODE + ";" + Q_CODE + "\n");
            writer.flush(); // Chỉ flush, KHÔNG finish() ở đây
            System.out.println("Đã gửi: " + STUDENT_CODE + ";" + Q_CODE);

            // b. Nhận dữ liệu từ server (giải nén qua GZIPInputStream)
            GZIPInputStream gzis = new GZIPInputStream(socket.getInputStream());
            BufferedReader reader = new BufferedReader(new InputStreamReader(gzis, StandardCharsets.UTF_8));
            String received = reader.readLine(); // Giữ nguyên chuỗi, không trim
            if (received == null) {
                System.err.println("Server không trả về dữ liệu!");
                return;
            }
            System.out.println("Nhận được: [" + received + "]");

            // c. Đảo ngược chuỗi, mã hóa Base64 và gửi kết quả lên server
            String reversed = new StringBuilder(received).reverse().toString();
            String base64 = Base64.getEncoder().encodeToString(reversed.getBytes(StandardCharsets.UTF_8));
            String response = reversed + "|" + base64 + "\n";

            writer.write(response);
            writer.flush();
            gzos.finish(); // Hoàn tất stream GZIP để ghi trailer CRC32 sang server
            socket.getOutputStream().flush();
            System.out.println("Đã gửi kết quả: " + response.trim());

            // d. Đợi 1 giây để server đọc đủ byte và chấm điểm trước khi đóng socket
            Thread.sleep(1000);
            System.out.println("Hoàn thành bài tập!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}