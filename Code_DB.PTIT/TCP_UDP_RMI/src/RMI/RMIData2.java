package RMI;

import java.rmi.*;
import java.util.*;

public class RMIData2 {
    public static void main(String[] args) throws Exception {
        DataService sv = (DataService) Naming.lookup("rmi://36.50.135.242/RMIDataService");
        String list =  (String) sv.requestData("B23DCCN440", "7SS1IoOw");
        
        String[] a =  list.trim().split(",");
        ArrayList<Double> daySo = new ArrayList<>();
        int n = a.length;
        double sum = 0, average = 0;
        for(String x : a) {
            double tmp = Double.parseDouble(x.trim());
            daySo.add(tmp);
            sum = sum + tmp;
        }
        average = sum/n;
        
        double tmp = 0;
        for(double x : daySo) tmp = tmp + (x-average)*(x-average);
        double stddev = Math.sqrt(tmp/n);
        
        Collections.sort(daySo);
        double p95 = daySo.get((int) (Math.ceil(n * 0.95) - 1));
        
        String res = String.format("average=%.2f;stddev=%.2f;p95=%.2f",average,stddev,p95);
        sv.submitData("B23DCCN440", "7SS1IoOw", res);
    }
}
