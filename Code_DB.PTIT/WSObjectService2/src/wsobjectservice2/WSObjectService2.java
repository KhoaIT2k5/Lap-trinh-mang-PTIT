package wsobjectservice2;
import java.util.*;
import ptit.dblab.judge.network.server.soap.*;

public class WSObjectService2 {
    public static void main(String[] args) throws Exception {
        ObjectService sv = new ObjectService();
        String studentCode = "B23DCCN440", qCode = "ylNO6WNe";
        SoapObjectService port = sv.getSoapObjectServicePort();
        List<Customer> list = port.requestListCustomer(studentCode, qCode);
        
        List<Customer> customers = new ArrayList<>();
        for(Customer x : list) {
            if(x.getTotalSpent() > 500 && x.getPurchaseCount() >= 3) customers.add(x);
        }
        
        port.submitListCustomer(studentCode, qCode,customers);
    } 
}
