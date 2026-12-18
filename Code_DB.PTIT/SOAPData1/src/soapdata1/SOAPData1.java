package soapdata1;

import java.util.*;
import ptit.dblab.judge.network.server.soap.*;

public class SOAPData1 {
    public static void main(String[] args) throws Exception {
        DataService sv = new DataService();
        String studentCode = "B23DCCN440"; String qCode = "6TwAJRiU";
        SoapDataService port = sv.getSoapDataServicePort();
        List<Integer> list = port.getData(studentCode, qCode);
        
        int EVEN = 0, ODD = 0;
        for(int x : list) if(x % 2 == 0) EVEN++; else ODD++;
        List<String> res = new ArrayList<>();
        res.add("EVEN=" + EVEN);
        res.add("ODD=" + ODD);
        
        port.submitDataStringArray(studentCode, qCode, res);
    }
}
