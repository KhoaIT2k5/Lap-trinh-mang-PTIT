
package wscharacterservice1;
import java.util.*;
import ptit.dblab.judge.network.server.soap.*;

public class WSCharacterService1 {

    public static void main(String[] args) throws Exception {
        CharacterService sv = new CharacterService();
        SoapCharacterService port = sv.getSoapCharacterServicePort();
        List<Integer> list = port.requestCharacter("B23DCCN440", "MPPQKZV0");
        
        int n = list.size();
        int k = list.get(0) % n;
        List<Integer> res = new ArrayList<>();
        for(int i=0 ; i<n ; i++) res.add(list.get((i-k+n)%n));
        
        port.submitCharacterCharArray("B23DCCN440", "MPPQKZV0", res);
        
    }
}