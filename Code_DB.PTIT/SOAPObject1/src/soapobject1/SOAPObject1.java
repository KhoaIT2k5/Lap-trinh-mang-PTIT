package soapobject1;
import ptit.dblab.judge.network.server.soap.*;

public class SOAPObject1 {

    public static void main(String[] args) throws Exception {
       ObjectService sv = new ObjectService();
       String studentCode = "B23DCCN440", qCode = "FBwrfOkZ"; 
       SoapObjectService port = sv.getSoapObjectServicePort();
       ProductY pro = port.requestProductY(studentCode, qCode);
       
       pro.setFinalPrice((pro.getPrice() * (1 + pro.getTaxRate()/100) * (1 - pro.getDiscount()/100)));
       
       port.submitProductY(studentCode, qCode, pro);
    }   
}
