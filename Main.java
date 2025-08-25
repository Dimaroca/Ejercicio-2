import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Random rnd = new Random();
        Scanner scanner = new Scanner(System.in);
        Apartar reserva = new Apartar();
        Evento evento= new Evento();
        int opcion=0;
        int contr=0;
        int conta=0;
        while(opcion!=3){
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Reservar evento");
            System.out.println("2. Gestionar reservas");
            System.out.println("3. Salir del programa");
            opcion = scanner.nextInt();
            int opc=0;

            if (opcion==1){
                System.out.println("Ingrese la fecha de su evento: ");
                String fecha = scanner.nextLine();
                System.out.println("Ingrese la hora de su evento: ");
                int hora = scanner.nextInt();
                System.out.println("Ingrese la cantidad de personas de su evento: ");
                int cant = scanner.nextInt();
                System.out.println("Ingrese el tipo de evento: ");
                String tipo = scanner.nextLine();
                reserva.Reserva(contr, fecha, cant, hora, tipo);
                contr+=1;              
            }
            if (opcion==2){
                while (opc!=3){
                    System.out.println("\n--- MENÚ ---");
                    System.out.println("1. Ver eventos pendientes");
                    System.out.println("2. Gestionar reservas");
                    System.out.println("3. Regresar");
                    opc = scanner.nextInt();

                    if (opc==1){
                        for (int i=conta; i<4; i++){
                            System.out.println("RESERVA "+conta);
                            System.out.println("Fecha: "+reserva.getFecha(i));
                            System.out.println("Cantidad de personas: "+reserva.getCantidad(i));
                            System.out.println("Tipo de evento: "+reserva.getTipo(i));
                            System.out.println("Hora: "+reserva.getHora(i));
                        }
                    }
                    if (opc==2){
                        System.out.println("INGRESE EL NUMERO DE RESERVA A ASIGNAR");
                        int num = scanner.nextInt();
                        String salon = evento.apartarSalon(num);
                        System.out.println("Se ha asignado al salón "+salon);
                        int org = rnd.nextInt(1,4);
                        String organizador = evento.getOrganizador(org);
                        System.out.println("Se ha asignado al organizador "+organizador);
                    }
                }
            }
        }
    }
}