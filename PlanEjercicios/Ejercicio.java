public class Ejercicio {

    private String movimientoCorporal;
    private String grupoMuscular;

    public Ejercicio(String movimientoCorporal, String grupoMuscular) {

        this.movimientoCorporal = movimientoCorporal;
        this.grupoMuscular = grupoMuscular;
    }

    @Override
    public String toString() {
        return "MOVIMIENTO CORPORAL: " + movimientoCorporal + '\n';
//                "GRUPO MUSCULAR: " + grupoMuscular + '\n';
    }
}
