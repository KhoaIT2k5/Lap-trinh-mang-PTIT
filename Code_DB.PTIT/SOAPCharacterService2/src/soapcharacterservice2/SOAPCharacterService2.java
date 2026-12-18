
package soapcharacterservice2;

import java.util.*;
import ptit.dblab.judge.network.server.soap.CharacterService;
import ptit.dblab.judge.network.server.soap.SoapCharacterService;

public class SOAPCharacterService2 {

    public static int priority(String s) {
        if(s.startsWith("ERROR")) return 1;
        if(s.startsWith("WARN")) return 2;
        else return 3;
    }
    public static void main(String[] args) throws Exception {
        String studentCode = "B23DCCN440", qCode = "cjDoiFso";
        CharacterService sv = new CharacterService();
        SoapCharacterService port = sv.getSoapCharacterServicePort();
        List<String> log = port.requestStringArray(studentCode, qCode);
        for(String x : log) { System.out.println(x);}
        System.out.println();
        
        List<String> res = new ArrayList<>();
        for(String x : log) {
            StringBuilder sb = new StringBuilder();
            String[] tmp = x.trim().split("\\s+");
            for(String word : tmp) {
                if(word.startsWith("email")) sb.append("email=[EMAIL]").append(" ");
                else if(word.startsWith("token")) sb.append("token=[TOKEN]").append(" ");
                else if(word.startsWith("phone")) sb.append("phone=[PHONE]").append(" ");
                else sb.append(word).append(" ");
            }
            res.add(sb.toString().trim());
        }
        Collections.sort(res,(x,y) -> {
            return priority(x) - priority(y);
        });
        for(String x : res) {System.out.println(x);}
        
        port.submitStringArray(studentCode, qCode, res);
    }
}
