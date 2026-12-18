package UDP;

import java.io.*;
import java.net.*;
import java.util.*;

public class UDPDataType1 {
    public static void main(String[] args) throws IOException {
        DatagramSocket sk = new DatagramSocket();
        InetAddress add = InetAddress.getByName("36.50.135.242");
        byte[] req = ";B23DCCN440;68vXINOE".getBytes();
        sk.send(new DatagramPacket(req,req.length,add,2207));
        
        byte[] buffer = new byte[4096];
        DatagramPacket dp = new DatagramPacket(buffer,buffer.length);
        sk.receive(dp);
        
        String s = new String(dp.getData(),0,dp.getLength());
        String[] arr = s.trim().split(";");
        String requestId = arr[0],n = arr[1];
        String[] listNum = arr[2].trim().split(",");
        TreeSet<Integer> set = new TreeSet<>();
        StringBuilder sb = new StringBuilder(requestId + ";");
        for(String x : listNum) set.add(Integer.parseInt(x));
        for(int i=1 ; i<=Integer.parseInt(n); i++) if(!set.contains(i)) sb.append(i).append(",");
        sb.deleteCharAt(sb.length()-1);
        
        byte[] res = (sb.toString().trim()).getBytes();
        sk.send(new DatagramPacket(res,res.length,add,2207));
        sk.close();
    }
}