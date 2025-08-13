
public class Rutina {
    private int series;
    private int descansoEnSegundos;
    private int repeticiones;
    private Intensidad intensidad;
    private Ejercicio[] ejercicios;
    public Rutina(int series, int descansoEnSegundos, int repeticiones, Intensidad intensidad, Ejercicio... ejercicios){
        this.series =series;
        this.descansoEnSegundos = descansoEnSegundos;
        this.repeticiones = repeticiones;
        this.ejercicios = ejercicios;
        this.intensidad = intensidad;


    }
    public String showEjercicios(Ejercicio... ejercicios) {
        StringBuilder listaDeEjercicios = new StringBuilder();
        for (Ejercicio ejerciciosDelDia : ejercicios) {
            listaDeEjercicios.append(ejerciciosDelDia.toString());
        }
        return listaDeEjercicios.toString();
    }

    @Override
    public String toString() {
        return
                "SERIES:" + series +
                " \nDESCANSO EN SEGUNDOS:" + descansoEnSegundos +
                " \nREPETICIONES:" + repeticiones +
                " \nINTENSIDAD:" + intensidad +
                " \n"+ showEjercicios(ejercicios);

    }

    public double obtenerEjerciciosRealizados() {
        return ejercicios.length * intensidad.getPorcentajeExtra();
    }
}
