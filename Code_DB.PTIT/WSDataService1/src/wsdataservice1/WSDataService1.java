package wsdataservice1;

import ptit.dblab.judge.network.server.soap.*;
import java.util.*;
public class WSDataService1 {
    public static void main(String[] args) throws Exception {
        DataService sv = new DataService();
        SoapDataService port = sv.getSoapDataServicePort();
        String studentCode = "B23DCCN440", qCode = "YUTMgysd";
        List<Integer> list = port.getData(studentCode, qCode);
        
        Collections.sort(list,(x,y) -> {
           return ("" + y + x).compareTo("" + x + y);
        });
        StringBuilder res = new StringBuilder();
        for(int x : list) res.append(x);
        
        port.submitDataString(studentCode, qCode, res.toString().trim());
    }    
}
