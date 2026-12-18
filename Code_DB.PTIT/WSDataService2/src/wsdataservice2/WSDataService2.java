
package wsdataservice2;
import java.util.*;
import ptit.dblab.judge.network.server.soap.*;

public class WSDataService2 {

    public static void main(String[] args) {
       DataService sv = new DataService();
       SoapDataService port = sv.getSoapDataServicePort();
       List<Integer> list = port.getData("B23DCCN440", "V6bkXPfZ");
       
       int sum = 0;
       for(int x : list) sum += x;
       
       port.submitDataInt("B23DCCN440", "V6bkXPfZ", sum);
    }
}
