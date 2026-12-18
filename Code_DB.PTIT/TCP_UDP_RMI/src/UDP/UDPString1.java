package UDP;
import java.io.*;
import java.net.*;
import java.util.*;
public class UDPString1 {
    public static void main(String[] args) throws Exception {
        DatagramSocket sk = new DatagramSocket();
        InetAddress add = InetAddress.getByName("36.50.135.242");
        byte[] req =  ";B23DCCN440;pbwsr9Qz".getBytes();
        sk.send(new DatagramPacket(req,req.length,add,2208));
        
        byte[] buf = new byte[4096];
        DatagramPacket dp = new DatagramPacket(buf,buf.length);
        sk.receive(dp);
        
        String s = new String(dp.getData(),0,dp.getLength());
        String[] a = s.trim().split(";");
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
        for(Character x : a[1].trim().toCharArray()) map.put(x,map.getOrDefault(x,0) + 1);
        int max = Integer.MIN_VALUE;
        for(Character x : a[1].toCharArray()) if(max <= map.get(x)) max = map.get(x);
        StringBuilder sb = new StringBuilder(a[0] + ";");
        Character charMax = null;
        for(int i=0 ; i<a[1].length() ; i++) {
            if(map.get(a[1].charAt(i)) == max) {
                if(charMax == null) {
                    charMax = a[1].charAt(i);
                    sb.append(charMax).append(":");
                }
                if(charMax == a[1].charAt(i)) sb.append(i+1).append(",");
            }
        }
        
        byte[] res = sb.toString().trim().getBytes();
        sk.send(new DatagramPacket(res,res.length,add,2208));
        sk.close();
    }
}