package UDP;
import java.util.*;
import java.io.*;
import java.net.*;

public class UDPString2 {
    public static void main(String[] args) throws Exception {
        DatagramSocket sk = new DatagramSocket();
        InetAddress add = InetAddress.getByName("36.50.135.242");
        byte[] req = ";B23DCCN440;T2FGmk69".getBytes();
        sk.send(new DatagramPacket(req,req.length,add,2208));
        
        byte[] nhan = new byte[4096];
        DatagramPacket dp = new DatagramPacket(nhan,nhan.length);
        sk.receive(dp);
        
        String s = new String(dp.getData(),0,dp.getLength());
        String[] a = s.trim().split(";");
        String[] data = a[1].toLowerCase().trim().split("\\s+");
        StringBuilder sb = new StringBuilder(a[0] + ";");
        for(String x : data) {
            sb.append(x.substring(0,1).toUpperCase())
                    .append(x.substring(1)).append(" ");
        }
        System.out.println(sb);
        
        byte[] res = sb.toString().trim().getBytes();
        sk.send(new DatagramPacket(res,res.length,add,2208));
        sk.close();
    }
}
