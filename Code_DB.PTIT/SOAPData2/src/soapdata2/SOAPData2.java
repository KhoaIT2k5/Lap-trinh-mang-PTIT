
package soapdata2;

import ptit.dblab.judge.network.server.soap.*;
import java.util.*;
public class SOAPData2 {
    public static int nt(int n) {
        if(n < 2) return 0;
        for(int i=2 ; i*i<=n ; i++) if(n%i == 0) return 0;
        return 1;
    }
    public static void main(String[] args) throws Exception {
        String studentCode = "B23DCCN440", qCode = "PIWZCEjq";
        DataService sv = new DataService();
        SoapDataService port = sv.getSoapDataServicePort();
        List<Integer> data = port.getData(studentCode, qCode);
        
        int cnt = 0, sum = 0;
        for(int i=0 ; i < data.size() ; i++) {
            if(nt(data.get(i)) == 1) cnt++;              
            sum = (sum % 100000 + (i+1) * data.get(i));           
        }
        String res = String.format("primeCount=%d;checksum=%d",cnt,sum);
        
        port.submitDataString(studentCode, qCode, res);
    }
}

