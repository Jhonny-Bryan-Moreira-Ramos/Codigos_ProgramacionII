
public class PlanDeEjercicios {
    private final Rutina rutina;
    private final Horario horario;

    public PlanDeEjercicios(Rutina rutina, Horario horario) {
        this.rutina = rutina;
        this.horario = horario;
    }

    public boolean compararRutinas(Día día) {
        if(horario.verificarDía(día)){
            return true;
        }
      return false;
    }

    public boolean existeUnPlan( PlanDeEjercicios[] planesDeEjercicios, PlanDeEjercicios planDeEjercicios) {
        for(PlanDeEjercicios planLibre: planesDeEjercicios)
            if(planLibre != null) {
                if (horario.verificarDiaAsignado(planLibre.horario, planDeEjercicios.horario)) {
                    return true;
                }
            }       return false;
    }

    public String mostrarHorarioDía( PlanDeEjercicios planDeEjercicios) {
        return  horario.mostrarDía(planDeEjercicios.horario);
    }

    public boolean evaluarDiasDeDescanso(PlanDeEjercicios planDeEjercicios) {
        if(horario.verificarDiasDeDescanso(planDeEjercicios.horario)){
            return true;
        }
        return false;
    }

    public Rutina hacerRutina() {
        return  rutina;
    }

    public double obtenerEjerciciosRealizados() {
       return rutina.obtenerEjerciciosRealizados();
    }
}
