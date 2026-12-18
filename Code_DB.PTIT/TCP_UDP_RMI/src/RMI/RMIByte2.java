package RMI;
import java.rmi.*;
import java.util.*;

public class RMIByte2 {
    public static void main(String[] args) throws Exception {
       ByteService sv = (ByteService) Naming.lookup("rmi://36.50.135.242/RMIByteService");
       byte[] data = sv.requestData("B23DCCN440", "UGHvuCO6");
        
        LinkedHashMap<Byte,Integer> map = new LinkedHashMap<>();
        for(byte x : data)
            map.put(x,map.getOrDefault(x,0)+1);
        int maxCnt = Integer.MIN_VALUE;
        byte maxByte = 0;
        for(Map.Entry<Byte,Integer> entry : map.entrySet()) {
            if(maxCnt < entry.getValue()) {
                maxCnt = entry.getValue();
                maxByte = entry.getKey();
            }
        }
        
        sv.submitData("B23DCCN440", "UGHvuCO6", new byte[] {maxByte, (byte) maxCnt});    
    }
}
