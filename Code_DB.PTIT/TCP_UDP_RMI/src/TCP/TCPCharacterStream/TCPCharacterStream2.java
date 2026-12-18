package TCP.TCPCharacterStream;

import java.io.*;
import java.net.Socket;
import java.util.*;
public class TCPCharacterStream2 {
    public static void main(String[] args) throws Exception {
        Socket sk = new Socket("36.50.135.242",2208);
        BufferedWriter w = new BufferedWriter(new OutputStreamWriter(sk.getOutputStream()));
        w.write("B23DCCN440;0SaWssYr\n");
        w.flush();
        
        BufferedReader r = new BufferedReader(new InputStreamReader(sk.getInputStream()));
        String s = r.readLine().trim();
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
        for(Character x : s.toCharArray()) 
            if((x >= '0' && x <= '9') || (x >= 'a' && x <= 'z') || (x >= 'A' && x <= 'Z') ) 
                map.put(x,map.getOrDefault(x,0)+1);
            else map.put(x,0);
        StringBuilder sb = new StringBuilder();
        for(Character x : s.toCharArray()) 
            if(map.get(x) > 1) {
                sb.append(x).append(":").append(map.get(x)).append(",");
                map.put(x,0);
            }
        
        w.write(sb.toString().trim() + "\n");
        w.flush();
        sk.close();
    }
}
