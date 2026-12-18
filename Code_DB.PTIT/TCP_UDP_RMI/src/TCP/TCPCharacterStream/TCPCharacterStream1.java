package TCP.TCPCharacterStream;

import java.io.*;
import java.util.*;
import java.net.Socket;

public class TCPCharacterStream1 {
    public static void main(String[] args) throws Exception {
        Socket sk = new Socket("36.50.135.242",2208);
        BufferedWriter w = new BufferedWriter(new OutputStreamWriter(sk.getOutputStream()));
        w.write("B23DCCN440;eNHvT129\n");
        w.flush();
        
        BufferedReader r = new BufferedReader(new InputStreamReader(sk.getInputStream()));
        String[] s = r.readLine().trim().split(",");
        ArrayList<String> list = new ArrayList<>();
        for(String x : s) {
            String tmp = x.trim();
            if(tmp.endsWith(".edu")) list.add(tmp);
        }
        String res = String.join(", ", list);
        w.write(res + "\n");
        w.flush();
        sk.close();
    }
}