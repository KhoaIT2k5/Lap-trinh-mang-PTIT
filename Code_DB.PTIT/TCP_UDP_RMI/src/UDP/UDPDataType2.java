package UDP;

import java.io.IOException;
import java.net.*;
import java.util.*;

public class UDPDataType2  {
    public static void main(String[] args) throws Exception {
        DatagramSocket sk = new DatagramSocket();
        InetAddress add = InetAddress.getByName("36.50.135.242");
        byte[] req = ";B23DCCN440;qJp6ahHn".getBytes();
        sk.send(new DatagramPacket(req,req.length,add,2207));
        
        byte[] buf = new byte[4096];
        DatagramPacket dp = new DatagramPacket(buf,buf.length);
        sk.receive(dp);
        
        String s = new String(dp.getData(),0,dp.getLength());
        String[] arr = s.trim().split(";");
        String requestId = arr[0];
        String[] listNum = arr[1].trim().split(",");
        TreeSet<Integer> set = new TreeSet<>();
        for(String x : listNum) set.add(Integer.parseInt(x));
        byte[] res = String.format("%s;%d,%d",requestId,set.last(),set.first()).getBytes();
        sk.send(new DatagramPacket(res,res.length,add,2207));
        sk.close();
    }
}