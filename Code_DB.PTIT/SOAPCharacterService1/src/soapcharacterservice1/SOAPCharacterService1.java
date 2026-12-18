package soapcharacterservice1;
import ptit.dblab.judge.network.server.soap.*;

public class SOAPCharacterService1 {

    public static void main(String[] args) throws Exception {
        CharacterService sv = new CharacterService();
        String studentCode = "B23DCCN440", qCode = "MZmi3dsQ";
        SoapCharacterService port = sv.getSoapCharacterServicePort();
        String data = port.requestString(studentCode, qCode).trim();
        
        StringBuilder res = new StringBuilder(data).reverse();
        
        port.submitString(studentCode, qCode, res.toString());
        
    }
}
