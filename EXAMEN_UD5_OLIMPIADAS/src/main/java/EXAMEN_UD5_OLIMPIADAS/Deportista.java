package EXAMEN_UD5_OLIMPIADAS;

import java.time.LocalDate;
import java.util.ArrayList;

public class Deportista {


    private String nombre;
    private LocalDate fecha_nacimiento;
    private int medallas;
    private Equipo equipo;
    private ArrayList<String> listaModalidades;

    public Deportista(String nombre, int dia, int mes, int anyo){
        this.nombre = nombre;
        this.fecha_nacimiento = LocalDate.of(anyo, mes, dia);
        this.medallas = 0;
        this.equipo = new Equipo("");
        this.listaModalidades = new ArrayList<>();
    }
    public Deportista(){

    }

    public void inscribirse(String modalidad){
        listaModalidades.add(modalidad);
    }
    public void desinscribirse(String modalidad){
        listaModalidades.remove(modalidad);
    }
    public String verModalidades(){
        return "El deportista" + getNombre() + " participa en " + listaModalidades.size() + " modalidades: \n " + listaModalidades;
    }



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public int getMedallas() {
        return medallas;
    }

    public void setMedallas(int medallas) {
        this.medallas = medallas;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public ArrayList<String> getListaModalidades() {
        return listaModalidades;
    }

    public void setListaModalidades(ArrayList<String> listaModalidades) {
        this.listaModalidades = listaModalidades;
    }

    @Override
    public String toString() {
        return "Deportista{" +
                "nombre='" + nombre + '\'' +
                ", fecha_nacimiento=" + fecha_nacimiento +
                ", medallas=" + medallas +
                ", equipo=" + equipo +
                ", listaModalidades=" + listaModalidades +
                '}';
    }
}
