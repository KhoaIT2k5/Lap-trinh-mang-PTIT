package TCP.TCPNIOStream;

import java.io.EOFException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TCPNIOStream2 {
    private static final String SERVER_IP = "36.50.135.242";
    private static final int SERVER_PORT = 2211;
    private static final String STUDENT_CODE = "B23DCCN440";
    
    // Lưu ý: Hãy bấm nút Copy bên cạnh mã câu hỏi trên web để lấy mã chính xác nhất
    // Ký tự kế cuối thường là chữ 'l' thường (như trong ayHzDIl1), không phải số 1
    private static final String Q_CODE = "ayHzDIll";

    public static void main(String[] args) {
        try (SocketChannel channel = SocketChannel.open()) {
            channel.connect(new InetSocketAddress(SERVER_IP, SERVER_PORT));
            System.out.println("Kết nối server thành công!");

            // a. Gửi mã sinh viên và mã câu hỏi theo frame: 4 byte độ dài + payload UTF-8
            String request = STUDENT_CODE + ";" + Q_CODE;
            sendFrame(channel, request);
            System.out.println("Đã gửi yêu cầu (Frame): " + request);

            // b. Nhận đúng 2 frame liên tiếp và nối lại thành chuỗi JSON hoàn chỉnh
            String frame1 = readFrame(channel);
            System.out.println("Frame 1: " + frame1);
            String frame2 = readFrame(channel);
            System.out.println("Frame 2: " + frame2);

            String jsonStr = frame1 + frame2;
            System.out.println("JSON hoàn chỉnh: " + jsonStr);

            // c. Trích xuất các trường event, user, ok
            String event = extractJsonField(jsonStr, "event");
            String user = extractJsonField(jsonStr, "user");
            String okRaw = extractJsonField(jsonStr, "ok");

            // Chuẩn hóa ok: true -> 1, false -> 0
            String ok = ("true".equalsIgnoreCase(okRaw) || "1".equals(okRaw)) ? "1" : "0";

            // Tạo chuỗi kết quả: event=<event>;user=<user>;ok=<0|1>
            String response = "event=" + event + ";user=" + user + ";ok=" + ok;
            sendFrame(channel, response);
            System.out.println("Đã gửi kết quả: " + response);

            System.out.println("Hoàn thành bài tập!");
        } catch (EOFException e) {
            System.err.println("\n[LỖI EOF] Server đã ngắt kết nối ngay khi nhận mã!");
            System.err.println("Nguyên nhân chính thường là:");
            System.err.println("1. Mã câu hỏi (qCode) bị sai ký tự (chữ 'l' thường vs số '1'). Bạn hãy bấm nút copy icon trên web và dán vào Q_CODE.");
            System.err.println("2. Phiên làm việc của câu hỏi đã hết hạn trên server -> Hãy F5 lại trang đề thi để lấy mã mới.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Gửi một Frame: 4 byte int32 (độ dài) + payload UTF-8
    private static void sendFrame(SocketChannel channel, String text) throws Exception {
        byte[] payload = text.getBytes(StandardCharsets.UTF_8);
        ByteBuffer buffer = ByteBuffer.allocate(4 + payload.length);
        buffer.putInt(payload.length);
        buffer.put(payload);
        buffer.flip();

        while (buffer.hasRemaining()) {
            channel.write(buffer);
        }
    }

    // Đọc một Frame hoàn chỉnh: đọc đủ 4 byte length, sau đó đọc đủ payload
    private static String readFrame(SocketChannel channel) throws Exception {
        ByteBuffer lenBuffer = ByteBuffer.allocate(4);
        readFully(channel, lenBuffer);
        lenBuffer.flip();
        int length = lenBuffer.getInt();

        ByteBuffer payloadBuffer = ByteBuffer.allocate(length);
        readFully(channel, payloadBuffer);
        payloadBuffer.flip();

        return StandardCharsets.UTF_8.decode(payloadBuffer).toString();
    }

    // Vòng lặp đảm bảo đọc đủ dữ liệu vào buffer (readFully)
    private static void readFully(SocketChannel channel, ByteBuffer buffer) throws Exception {
        while (buffer.hasRemaining()) {
            int bytesRead = channel.read(buffer);
            if (bytesRead == -1) {
                throw new EOFException("Server đóng kết nối trước khi đọc đủ frame");
            }
        }
    }

    // Trích xuất trường từ chuỗi JSON đơn giản
    private static String extractJsonField(String json, String key) {
        Pattern pattern = Pattern.compile("\"" + key + "\"\\s*:\\s*(?:\"([^\"]*)\"|([^,}\\s]+))");
        Matcher matcher = pattern.matcher(json);
        if (matcher.find()) {
            return matcher.group(1) != null ? matcher.group(1) : matcher.group(2).trim();
        }
        return "";
    }
}
