public class Apartar{
    String[] fecha = new String[4];
    int[] cantidad = new int[4];
    int[] hora = new int[4];
    String[] tipo = new String[4];

    public void Reserva(int n, String date, int cant, int time, String type){
        fecha[n-1] = date;
        cantidad[n-1] = cant;
        hora[n-1] = time;
        tipo[n-1] = type;
    }

    public String getFecha(int n){
        return fecha[n-1];
    }

    public int getCantidad(int n){
        return cantidad[n-1];
    }

    public int getHora(int n){
        return hora[n-1];
    }

    public String getTipo(int n){
        return tipo[n-1];
    }
}