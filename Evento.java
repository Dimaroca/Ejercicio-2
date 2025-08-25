public class Evento{
    private Apartar reserva;
    Salones salon = new Salones();
    String[] organizador = {"Gomez", "Zepeda", "Carrillo"};

    public String apartarSalon(int g){
        if (reserva.getCantidad(g)<=30){
            if (salon.pequeño[0]!=0){
                salon.pequeño[0]=0;
            }
            else if (salon.pequeño[1]!=0){
                salon.pequeño[1]=0;
            }  
            else if (salon.pequeño[2]!=0){
                salon.pequeño[2]=0;
            }  
            else if (salon.pequeño[3]!=0){
                salon.pequeño[3]=0;
            }   
            return "Pequeño";       
        }
        else if (reserva.getCantidad(g)<=50){
            if (salon.mediano[0]!=0){
                salon.mediano[0]=0;
            }
            else if (salon.mediano[1]!=0){
                salon.mediano[1]=0;
            }  
            else if (salon.mediano[2]!=0){
                salon.mediano[2]=0;
            }  
            else if (salon.mediano[3]!=0){
                salon.mediano[3]=0;
            }    
            return "Mediano";      
        }
        else{
            if (salon.grande[0]!=0){
                salon.grande[0]=0;
            }
            else if (salon.grande[1]!=0){
                salon.grande[1]=0;
            }  
            else if (salon.grande[2]!=0){
                salon.grande[2]=0;
            }  
            else if (salon.grande[3]!=0){
                salon.grande[3]=0;
            }     
            return "Grande";     
        }
    }

    public String getOrganizador(int n){
        return organizador[n-1];
    }
}