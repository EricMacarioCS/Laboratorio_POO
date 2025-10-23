import Tickets.BilleteraParque;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        int elec = 0, a;
        int x=150,y = 350,z = 600;
        Scanner s = new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
        BilleteraParque wallet1 = new BilleteraParque(100);
        
        do {
            System.out.print("== Administrador de billeteras para parques temáticos == " +
            "\n1. Agregar tickets" +
            "\n2. Establecer tickets" +
            "\n3. Comprar premio" +
            "\n4. Establecer festivo" +
            "\n5. Salir" +
            "\nTu billetera tiene: ");
            System.out.println(wallet1.getTickets());
            //System.out.println("Ingresa la opcion");
            elec = s.nextInt();

            switch (elec){
                case 1: System.out.println("Cuantos tickets desean agregar");wallet1.agregarTickets(s.nextInt()); break;

                case 2: System.out.println("Ingresa la cantidad de tickets a establecer: ");  wallet1.setTickets(s.nextInt()); break;

                case 3: {

                    if (wallet1.getFestivo() == false) System.out.println("Que objeto deseas comprar\n1. Camiseta ("+ x +" tickets)\n2. Sobrero ("+ y +" tickets)\n3. tenis ("+ z +" tickets)\n4. salir");
                    else System.out.println("Que objeto deseas comprar\n1. Camiseta ("+ x/2 +" tickets)\n2. Sobrero("+ y/2 +")\n3. tenis("+ z/2 +")\n4. salir");
                                                                        
                    a = sc.nextInt();
                    switch (a){
                        
                        case 1: if (wallet1.getFestivo() == false && wallet1.removerTicket(x) == true){
                            //wallet1.removerTicket(150);
                            System.out.println("Has comprado una camiseta por " + x + " tickets");
                            break;
                        }
                        else if(wallet1.getFestivo() == true && wallet1.removerTicket(x/2) == true){
                            System.out.println("has comprado una camiseta por " + x/2 + " tickets");
                            break;
                        }
                        else break;


                        case 2: if (wallet1.getFestivo() == false && wallet1.removerTicket(y) == true){
                            //wallet1.removerTicket(150);
                            System.out.println("Has comprado un sombrero por " + y + " tickets");
                            break;
                        }
                        else if(wallet1.getFestivo() == true && wallet1.removerTicket(y/2) == true){
                            System.out.println("has comprado un sombrero por " + y/2 + " tickets");
                            break;
                        }
                        else break;

                        case 3: if (wallet1.getFestivo() == false && wallet1.removerTicket(z) == true){
                            //wallet1.removerTicket(150);
                            System.out.println("Has comprado unos tenis por " + z + " tickets");
                            break;
                        }
                        else if(wallet1.getFestivo() == true && wallet1.removerTicket(z/2) == true){
                            System.out.println("has comprado una camiseta por " + z/2 + "tickets");
                            break;
                        }
                        else break;

                        
                        case 4:  break;
                    }
                    
                    break;
                }
                case 4: wallet1.setFestivo();
                if (wallet1.getFestivo() == true) System.out.println("ahora es un dia festivo");
                else {
                    System.out.println("Ahora es un dia normal");
                    break;
                }
            }

        }
        while(elec != 5);
    }
}
