package RMI;

import java.rmi.*;
import java.util.*;

public class RMIByte1 {
    public static void main(String[] args) throws Exception {
        ByteService sv = (ByteService) Naming.lookup("rmi://36.50.135.242/RMIByteService");
        byte[] data = sv.requestData("B23DCCN440", "etQGWCzN");
        
        int min = Integer.MAX_VALUE;
        byte minByte = 0;
        LinkedHashMap<Byte,Integer> map = new LinkedHashMap<>();
        for(byte x : data) map.put(x,map.getOrDefault(x,0)+1);
        for(Map.Entry<Byte,Integer> entry : map.entrySet()) {
            if(min > entry.getValue()) {
                min = entry.getValue();
                minByte = entry.getKey();
            }
        }
        
        byte[] res = new byte[] {minByte, (byte)min};
        sv.submitData("B23DCCN440", "etQGWCzN",res);
    }
}