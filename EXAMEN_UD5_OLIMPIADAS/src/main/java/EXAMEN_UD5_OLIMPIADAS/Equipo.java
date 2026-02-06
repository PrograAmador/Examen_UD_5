package EXAMEN_UD5_OLIMPIADAS;

import java.util.ArrayList;

public class Equipo {


    private String pais;
    private ArrayList<Deportista> listaDeportistas;

    public Equipo(String pais){
        this.pais = pais;
        this.listaDeportistas = new ArrayList<>();
    }

    public void inscribirDeportista(Deportista deportista){
        listaDeportistas.add(deportista);
    }
    public void verMedallero(){

        for(Deportista c: listaDeportistas){
            if(!(c.getMedallas() == 0)){
                System.out.println("Deportistas mas medallas: \n" + c +", "+ c.getMedallas());
            }

        }
    }
    public int medallasTotales(){
        int contador= 0;
        for(Deportista c: listaDeportistas){
            contador += c.getMedallas();
        }
        return contador;
    }
    public Deportista deportistaTOP(){

        Deportista auxiliar = new Deportista();
        for(Deportista c: listaDeportistas){
            for(Deportista d :listaDeportistas) {
                if (c.getMedallas() >d.getMedallas()){
                    c = auxiliar;

                }else if(c.getMedallas() == d.getMedallas()){
                    if(listaDeportistas.indexOf(c)>(listaDeportistas.indexOf(d))){
                        System.out.println("Al tener las mismas medallas el que primero estaba inscrito es " + c.getNombre());
                        return c;
                    }
                }
            }
        }
        System.out.println("El deportista de " + getPais() + " que mas medallas ha ganado es " + auxiliar.getNombre());
        return auxiliar;
    }
    public void verMedallasDeportista(Deportista deportista){
        for(Deportista c: listaDeportistas){
            if(c.getNombre().equalsIgnoreCase(deportista.getNombre())){
                if(deportista.getMedallas()> 0) {
                    System.out.println("Deportistas que han conseguido medallas para " + getPais());
                    System.out.println(deportista.getNombre() + " con " + deportista.getMedallas() + "medallas");
                }else{
                    System.out.println("El deportista " + deportista.getNombre() + " de " + getPais() + " no ha ganado ninguna medalla durante estos JJOO");
                }
            }
        }
    }
    public Deportista deportistaMasJoven(){
        Deportista auxiliar = new Deportista();

        for(Deportista c: listaDeportistas){
            for(Deportista d :listaDeportistas) {
                if (c.getFecha_nacimiento().isBefore(d.getFecha_nacimiento())){
                    c= auxiliar;
                }
            }
        }
        return auxiliar;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public ArrayList<Deportista> getListaDeportistas() {
        return listaDeportistas;
    }

    public void setListaDeportistas(ArrayList<Deportista> listaDeportistas) {
        this.listaDeportistas = listaDeportistas;
    }

    @Override
    public String toString() {
        return "Equipo{" +
                "pais='" + pais + '\'' +
                ", listaDeportistas=" + listaDeportistas +
                '}';
    }
}
