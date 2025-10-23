package Tickets;

public class BilleteraParque {
    private int tickets;
    private static boolean festivo = false;

    public BilleteraParque(){
        tickets = 0;
    }

    public BilleteraParque(int tickets){
        if (tickets > 0) this.tickets = tickets;
        else tickets = 0;
    }

    public void setTickets(int tickets){
        if (tickets > 0) this.tickets = tickets;
        else tickets = 0;
    }

    public int getTickets(){
        return tickets;
    }
    public void agregarTickets(int incremento){
        tickets += incremento;
    }

    public static void setFestivo(){
        if (festivo == false) festivo = true;
        else festivo = false;
    }

    public static boolean getFestivo(){
        return festivo;
    }
    public boolean removerTicket(int remove){
        if (remove > 0 && tickets >= remove) {
            tickets -= remove;
            return true;
        }
        else System.out.println("no hay suficientes tickets"); return false;
    }
        
    

}
