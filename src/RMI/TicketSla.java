package RMI;

public class TicketSla implements java.io.Serializable {
    private static final long serialVersionUID = 20260517L;
    private String ticketId, priority, action;
    private int openedHoursAgo;
    private boolean breached;

    public TicketSla() {}
    public TicketSla(String ticketId, String priority, int openedHoursAgo) {
        this.ticketId = ticketId;
        this.priority = priority;
        this.openedHoursAgo = openedHoursAgo;
    }
    public String getTicketId() { return ticketId; }
    public void setTicketId(String id) { ticketId = id; }
    public String getPriority() { return priority; }
    public void setPriority(String p) { priority = p; }
    public int getOpenedHoursAgo() { return openedHoursAgo; }
    public void setOpenedHoursAgo(int h) { openedHoursAgo = h; }
    public boolean isBreached() { return breached; }
    public void setBreached(boolean b) { breached = b; }
    public String getAction() { return action; }
    public void setAction(String a) { action = a; }
}
