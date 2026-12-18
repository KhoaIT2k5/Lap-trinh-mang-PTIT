
package TCP.TCPByteStream;

import java.util.*;
import java.io.*;
import java.net.Socket;

public class TCPByteStream2 {
    public static void main(String[] args) throws IOException {
        Socket sk = new Socket("36.50.135.242",2206);
        OutputStream os = sk.getOutputStream();
        os.write("B23DCCN440;0oBGimK3".getBytes());
        os.flush();
        
        InputStream is = sk.getInputStream();
        byte[] buf = new byte[2048];
        int bytes = is.read(buf);
        String s = new String(buf,0,bytes);
        
        String[] a = s.trim().split(",");
        ArrayList<Integer>list = new ArrayList<>();
        for(String x : a) list.add(Integer.parseInt(x));
        StringBuilder sb = new StringBuilder();
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
        for(int x : list) {
            if(x > max1) {
                max2 = max1;
                max1 = x;
            } else if(x > max2 && x != max1 ) max2 = x; 
        }
        String res = max1 + "," + max2;
        
        os.write(res.getBytes());
        os.flush();
        sk.close();
    }
}
