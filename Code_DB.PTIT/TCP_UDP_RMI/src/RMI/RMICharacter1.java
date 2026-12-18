package RMI;
import java.rmi.*;

public class RMICharacter1 {
    public static void main(String[] args) throws Exception {
        CharacterService sv = (CharacterService) Naming.lookup("rmi://36.50.135.242/RMICharacterService");
        String s = sv.requestCharacter("B23DCCN440","F02tiVs0");
        
        String res = new java.net.URI(null, null, s, null).toASCIIString();
        
        sv.submitCharacter("B23DCCN440","F02tiVs0", res);
    }
}
