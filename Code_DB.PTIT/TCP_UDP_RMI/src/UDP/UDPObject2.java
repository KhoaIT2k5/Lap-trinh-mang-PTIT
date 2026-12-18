package UDP;
import java.io.*;
import java.util.*;
import java.net.*;
class Customer implements Serializable {
    private String id,code,name,dayOfBirth,userName;
    private static final long serialVersionUID = 20151107;
    public Customer(String id, String code, String name, String dayOfBirth, String userName) {
        
        this.id = id;
        this.code = code;
        this.name = name;
        this.dayOfBirth = dayOfBirth;
        this.userName = userName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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
public class UDPObject2 {
    public static void main(String[] args) throws Exception{
        DatagramSocket sk = new DatagramSocket();
        InetAddress add = InetAddress.getByName("36.50.135.242");
        byte[] req = ";B23DCCN440;CArEJ9MI".getBytes();
        sk.send(new DatagramPacket(req,req.length,add,2209));
        
        byte[] buf = new byte[4096];
        DatagramPacket dp = new DatagramPacket(buf,buf.length);
        sk.receive(dp);
        byte[] full = dp.getData();
        int total = dp.getLength();
        String requestId = new String(full,0,8);
        ByteArrayInputStream bais = new ByteArrayInputStream(full,8,total);
        ObjectInputStream ois = new ObjectInputStream(bais);
        Customer cus = (Customer) ois.readObject();
        
        StringBuilder sb1 = new StringBuilder();
        String[] name = cus.getName().trim().toLowerCase().split("\\s+");
        sb1.append(name[name.length-1].toUpperCase()).append(", ");
        for(String x : name) 
            if(!x.equals(name[name.length-1])) 
                sb1.append(x.substring(0,1).toUpperCase())
                   .append(x.substring(1))
                   .append(" ");
        cus.setName(sb1.toString().trim());
        
        String[] dob = cus.getDayOfBirth().trim().split("-");
        cus.setDayOfBirth(String.format("%s/%s/%s",dob[1],dob[0],dob[2]));
        
        StringBuilder sb2 = new StringBuilder();
        for(String x : name) {
            if(x.equals(name[name.length-1])) sb2.append(x);
            else sb2.append(x.substring(0,1));
        }
        cus.setUserName(sb2.toString().trim());
        
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        baos.write(full,0,8);
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(cus);
        byte[] res = baos.toByteArray();
        sk.send(new DatagramPacket(res,res.length,add,2209));
        sk.close();
    }
}
