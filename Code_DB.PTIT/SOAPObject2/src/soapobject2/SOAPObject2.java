package soapobject2;

import ptit.dblab.judge.network.server.soap.*;
import java.util.*;

public class SOAPObject2 {
    public static void main(String[] args) throws Exception {
        String StudentCode = "B23DCCN440", qCode = "LP9qfVpe";
        ObjectService sv = new ObjectService();
        SoapObjectService port = sv.getSoapObjectServicePort();
        List<Customer> list = port.requestListCustomer(StudentCode, qCode);
        
        List<Customer> res = new ArrayList<>();
        for(Customer x : list) 
            if(x.getPurchaseCount() >= 6 && x.getTotalSpent() >= 4000) res.add(x);
        
        Collections.sort( res,(x,y)->{
            if(x.getTotalSpent() != y.getTotalSpent()) return Double.compare(y.getTotalSpent(),x.getTotalSpent());
            else return x.getCustomerId().compareTo(y.getCustomerId());
        });
        
        port.submitListCustomer(StudentCode, qCode, res);
    }  
}
