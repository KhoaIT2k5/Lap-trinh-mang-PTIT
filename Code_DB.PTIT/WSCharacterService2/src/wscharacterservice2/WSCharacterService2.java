/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package wscharacterservice2;

import ptit.dblab.judge.network.server.soap.*;
import java.util.*;
/**
 *
 * @author TenMoi
 */
public class WSCharacterService2 {

    /**
     * @param args the command line arguments
     */
    public static int cnt(String s) {
        int count = 0;
        for(Character x : s.toLowerCase().toCharArray()) {
            if(x  == 'u' ||x == 'e' || x == 'o' || x == 'a' || x == 'i') count++;
        }
        return count;
    }
    public static void main(String[] args) {
        CharacterService sv = new CharacterService();
        SoapCharacterService port = sv.getSoapCharacterServicePort();
        List<String> list = port.requestStringArray("B23DCCN440","MmiVW96J");
        
        TreeMap<Integer,ArrayList<String>> map = new TreeMap<>();
        for(String x : list) {
            if(!map.containsKey(cnt(x))) 
                map.put(cnt(x),new ArrayList<String>());
            map.get(cnt(x)).add(x);
        }
        List<String> res = new ArrayList<>();
        for(Map.Entry<Integer,ArrayList<String>> entry : map.entrySet()) {
            List<String> tmp = entry.getValue();
            Collections.sort(tmp);
            res.addAll(tmp);
        }
        port.submitStringArray("B23DCCN440","MmiVW96J", res);
    }
}
