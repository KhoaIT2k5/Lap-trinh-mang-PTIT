package RMI;
import java.io.*;
import java.rmi.*;

class TicketSla implements Serializable {
    private static final long serialVersionUID = 20260517L;
    private String ticketId;
    private String priority;      // LOW, MEDIUM, HIGH, CRITICAL
    private int openedHoursAgo;
    private boolean breached;
    private String action;

    public TicketSla() { }

    public TicketSla(String ticketId, String priority, int openedHoursAgo) {
        this.ticketId = ticketId;
        this.priority = priority;
        this.openedHoursAgo = openedHoursAgo;
    }
    

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public int getOpenedHoursAgo() {
        return openedHoursAgo;
    }

    public void setOpenedHoursAgo(int openedHoursAgo) {
        this.openedHoursAgo = openedHoursAgo;
    }

    public boolean isBreached() {
        return breached;
    }

    public void setBreached(boolean breached) {
        this.breached = breached;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
    
}
public class RMIObject {
    public static void main(String[] args) throws Exception {
        ObjectService sv = (ObjectService) Naming.lookup("rmi://36.50.135.242/RMIObjectService");
        TicketSla ticketSla = (TicketSla) sv.requestObject("B23DCCN440", "CwZZTqJw");
        
        int openedHoursAgo = ticketSla.getOpenedHoursAgo();
        ticketSla.setBreached(true);
        if(openedHoursAgo > 2 && openedHoursAgo <= 8 ) ticketSla.setPriority("CRITICAL");
        else if(openedHoursAgo > 8 && openedHoursAgo <= 24) ticketSla.setPriority("HIGH");
        else if(openedHoursAgo > 24 && openedHoursAgo <= 72) ticketSla.setPriority("MEDIUM");
        else if(openedHoursAgo > 72) ticketSla.setPriority("LOW");
        else ticketSla.setBreached(false);
        
        boolean breached = ticketSla.isBreached();
        if(breached == false) ticketSla.setAction("MONITOR");
        else {
            if(breached == true && (ticketSla.getPriority().equals("CRITICAL") || ticketSla.getOpenedHoursAgo() > 96))
                ticketSla.setAction("ESCALATE_L2");
            else ticketSla.setAction("ESCALATE_L1");
        }
        
        sv.submitObject("B23DCCN440","CwZZTqJw", ticketSla);
    }
}
