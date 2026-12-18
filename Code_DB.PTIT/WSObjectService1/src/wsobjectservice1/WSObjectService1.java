package wsobjectservice1;

import ptit.dblab.judge.network.server.soap.*;
import java.util.*;

public class WSObjectService1 {
    public static void main(String[] args) {
        ObjectService sv = new ObjectService();
        SoapObjectService port = sv.getSoapObjectServicePort();
        String studentCode = "B23DCCN440", qCode = "UBYHGq5y";
        List<EmployeeY> list = port.requestListEmployeeY(studentCode, qCode);
        
        Collections.sort( list,(x,y) -> {
            int yearx = x.getStartDate().getYear(), yeary = y.getStartDate().getYear()
                    , dayx = x.getStartDate().getDay(), dayy = y.getStartDate().getDay()
                    , monthx = x.getStartDate().getMonth(), monthy = y.getStartDate().getMonth();
            if(yearx == yeary) {
                if(monthx == monthy) return dayx- dayy;
                else return monthx - monthy;
            }
            return yearx - yeary;
        });
        
        port.submitListEmployeeY(studentCode, qCode, list);
    }
    
}
