package RMI;
import java.rmi.*;

public class RMICharacter2 {
    public static void main(String[] args) throws Exception {
        CharacterService sv = (CharacterService) Naming.lookup("rmi://36.50.135.242/RMICharacterService");
        int n = Integer.parseInt(sv.requestCharacter("B23DCCN440", "rDqy2FWc"));
        
        int[] val = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] laMa = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder sb = new StringBuilder();
        for(int i=0 ; i<val.length ; i++) {
            while(n >= val[i]) {
                n = n - val[i];
                sb.append(laMa[i]);
            }
        }
        
        sv.submitCharacter("B23DCCN440", "rDqy2FWc", sb.toString().trim());
    }
}
