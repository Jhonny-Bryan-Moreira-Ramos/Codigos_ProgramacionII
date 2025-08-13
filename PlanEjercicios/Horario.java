
public class Horario {

    private String horaInicio;
    private String horaFin;
    private Día día;


    public Horario(String horaFin, String horaInicio, Día día) {
        this.día = día;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public boolean verificarDía(Día día) {
        return this.día == día;
    }

    public boolean verificarDiaAsignado (Horario horarioGeneral, Horario horarioHaAsignar) {
        return existeDia(horarioGeneral, horarioHaAsignar);
    }

    private static boolean existeDia( Horario horarioGeneral,  Horario horarioHaAsignar) {
        return horarioGeneral.día == horarioHaAsignar.día;
    }

    public String mostrarDía( Horario horarioDelPlan) {
        return String.valueOf(horarioDelPlan.día);
    }

    public boolean verificarDiasDeDescanso( Horario horario) {
        return día.excluirDíasDeDescanso(horario.día);
    }

    public boolean seHaceEnDía(Día día) {
        return día == this.día;
    }


}
