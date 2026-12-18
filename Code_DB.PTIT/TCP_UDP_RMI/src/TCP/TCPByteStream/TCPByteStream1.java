package TCP.TCPByteStream;

import java.io.*;
import java.net.Socket;
import java.util.*;

public class TCPByteStream1 {
    public static void main(String[] args) throws IOException {
        Socket sk = new Socket("36.50.135.242",2206);
        OutputStream os = sk.getOutputStream();
        os.write("B23DCCN440;d8tdc4Ol".getBytes());
        os.flush();
        
        InputStream is = sk.getInputStream();
        byte[] buf = new byte[4096];
        int bytes = is.read(buf);
        String s = new String(buf,0,bytes).trim();
        
        String[] arr = s.split(",");
        ArrayList<Integer> list = new ArrayList<>();
        for(String x : arr) list.add(Integer.parseInt(x));
        Collections.sort(list);
        int min = Integer.MAX_VALUE, a = 0, b = 0;
        for(int i=0 ; i<list.size()-1 ; i++) {
            if(list.get(i+1) - list.get(i) <= min) {
                min = list.get(i+1) - list.get(i);
                a = list.get(i);
                b = list.get(i+1);
            }
        }
        String res = min + "," +  a + "," + b;
        
        os.write(res.getBytes());
        os.flush();
        sk.close();
    }
}