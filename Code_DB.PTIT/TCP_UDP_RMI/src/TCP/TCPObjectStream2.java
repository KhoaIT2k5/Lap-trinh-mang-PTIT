
package TCP;
import java.util.*;
import java.io.*;
import java.net.Socket;
class Customer implements Serializable {
    private static final long serialVersionUID = 20170711L;
    private int id;
    private String code,name,dayOfBirth,userName;

    public Customer(int id, String code, String name, String dayOfBirth, String userName) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.dayOfBirth = dayOfBirth;
        this.userName = userName;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDayOfBirth() {
        return dayOfBirth;
    }

    public void setDayOfBirth(String dayOfBirth) {
        this.dayOfBirth = dayOfBirth;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }  
}
public class TCPObjectStream2 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Socket sk = new Socket("36.50.135.242",2209);
        ObjectOutputStream oos = new ObjectOutputStream(sk.getOutputStream());
        oos.writeObject("B23DCCN440;G6DYJCVZ");
        oos.flush();
        
        ObjectInputStream ois = new ObjectInputStream(sk.getInputStream());
        Customer cus = (Customer) ois.readObject();
        
        String[] name = cus.getName().trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder(name[name.length-1].toUpperCase() + ", ");
        for(String x : name) {
            if(!x.equals(name[name.length-1])) 
                sb.append(x.substring(0,1).toUpperCase())
                        .append(x.substring(1))
                        .append(" ");
        }
        cus.setName(sb.toString().trim());
        
        String[] dob = cus.getDayOfBirth().trim().split("-");
        cus.setDayOfBirth(String.format("%s/%s/%s",dob[1],dob[0],dob[2]));
        
        StringBuilder username = new StringBuilder();
        for(String x : name) 
            if(!x.equals(name[name.length-1])) username.append(x.substring(0,1));
            else username.append(x);
        cus.setUserName(username.toString().trim());
        
        oos.writeObject(cus);
        oos.flush();
        sk.close();
    } 
}
