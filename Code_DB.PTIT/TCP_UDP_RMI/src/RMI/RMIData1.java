    package RMI;
    import java.rmi.*;
    import java.util.*;

    public class RMIData1 {
        public static void main(String[] args) throws Exception {
            DataService sv = (DataService) Naming.lookup("rmi://36.50.135.242/RMIDataService");
            String studentCode = "B23DCCN440", qCode = "DvBJZiCv";
            
            int[] arr = (int[]) (sv.requestData(studentCode, qCode));
            List<Integer> result = new ArrayList<>();
            for (int i = 0; i < arr.length; i++) {
                if (i == 0) {
                    if (arr[i] > arr[i + 1]) result.add(i + 1);   
                } else if (i == arr.length - 1) {
                    if (arr[i] > arr[i - 1]) result.add(i + 1);
                }  else {
                    if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) result.add(i + 1);
                }
            }
            
            sv.submitData(studentCode, qCode, result);
        }
    }
