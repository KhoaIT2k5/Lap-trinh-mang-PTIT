package TCP.TCPDataStream;

import java.net.Socket;
import java.util.*;
import java.io.*;

public class TCPDataStream2 {
    public static void main(String[] args) throws IOException {
        Socket sk = new Socket("36.50.135.242",2207);
        DataOutputStream dos = new DataOutputStream(sk.getOutputStream());
        dos.writeUTF("B23DCCN440;kRhnkuDj");
        dos.flush();
        
        DataInputStream dis = new DataInputStream(sk.getInputStream());
        String caesar = dis.readUTF();
        int s = dis.readInt();
        System.out.println(caesar + "\n" + s);
        
        StringBuilder sb = new StringBuilder();
        for(Character x : caesar.toCharArray()) {
            if(x >= 'a' && x <= 'z') sb.append((char) ('a' + (x - 'a' - s + 26) % 26));
            else if(x >= 'A' && x <= 'Z') sb.append((char) ('A' + (x - 'A' - s + 26) % 26));
            else sb.append(x);
        }
        System.out.println(sb);
        
        dos.writeUTF(sb.toString().trim());
        dos.flush();
        sk.close();
    }
}
