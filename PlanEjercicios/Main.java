
public class Main {
    public static void main(String[] args) {
        Ejercicio[] ejercicios = {
                new Ejercicio("Borpees", "Piernas"),
                new Ejercicio("Flexion de Pecho", "Pecho y brazos"),
                new Ejercicio("Sentadilla", "Glúteos y piernas"),
                new Ejercicio("Mountain climbers", "Abdomen")
        };
        Persona kevin = new Persona("Asdrubal",11, 75.0, 1.71, new Dieta("Comida sabrosa"));

        kevin.establecerObjetivo(new Persona("KEVIN",11 ,65,1.80,new Dieta("Comida saludable")));

        kevin.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina( 4, 15, 30, Intensidad.ALTA, ejercicios[0], ejercicios[1],ejercicios[0],ejercicios[3]),
                new Horario("11:00", "12:00", Día.LUNES)
        ));
        kevin.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(4, 15, 30, Intensidad.ALTA, ejercicios[0], ejercicios[3], ejercicios[2],ejercicios[3]),
                new Horario("9:00", "12:00", Día.MARTES)
        ));
        kevin.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(4, 15, 30, Intensidad.ALTA, ejercicios[0], ejercicios[3], ejercicios[2],ejercicios[0]),
                new Horario("9:00", "12:00", Día.MIÉRCOLES)
        ));
        kevin.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(7, 19, 30, Intensidad.ALTA, ejercicios[1],ejercicios[2],ejercicios[2]),
                new Horario("9:00", "11:00", Día.JUEVES)
        ));
        kevin.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(6, 21, 30, Intensidad.BAJA, ejercicios[2]),
                new Horario("9:00", "11:00", Día.SÁBADO)
        ));
        kevin.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(9, 15, 30, Intensidad.ALTA, ejercicios[3]),
                new Horario("9:00", "11:00", Día.VIERNES)
        ));
        kevin.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(9, 15, 30, Intensidad.ALTA, ejercicios[3],ejercicios[0],ejercicios[2]),
                new Horario("9:00", "11:00", Día.DOMINGO)
        ));

        Persona miguel = new Persona("Miguel", 11, 51.3, 1.75, new Dieta("Comida chatarra"));

        miguel.establecerObjetivo(new Persona("miguel", 12, 65.3, 1.80, new Dieta("Comida saludable")));

        miguel.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(4, 15, 30, Intensidad.BAJA, ejercicios[0], ejercicios[1], ejercicios[2], ejercicios[3]),
                new Horario("8:00", "10:00", Día.LUNES)
        ));
        miguel.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(4, 15, 30, Intensidad.MEDIA, ejercicios[1]),
                new Horario("9:00", "11:00", Día.MARTES)
        ));
        miguel.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(4, 15, 30, Intensidad.MEDIA, ejercicios[2]),
                new Horario("8:00", "10:00", Día.MIÉRCOLES)
        ));
        miguel.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(4, 15, 30, Intensidad.MEDIA, ejercicios[3]),
                new Horario("8:00", "10:00", Día.JUEVES)
        ));
        miguel.asignarPlanDeEjercicios(new PlanDeEjercicios(
                new Rutina(4, 15, 30, Intensidad.MEDIA, ejercicios[3]),
                new Horario("8:00", "10:00", Día.VIERNES)
        ));
        miguel.realizarPlan(Día.LUNES);
        miguel.realizarPlan(Día.MARTES);
        miguel.realizarPlan(Día.MIÉRCOLES);
        kevin.realizarPlan(Día.LUNES);
        kevin.realizarPlan(Día.MIÉRCOLES);
        kevin.realizarPlan(Día.JUEVES);
        kevin.verificarAvances();
        miguel.verificarAvances();
        kevin.abandonarPlan();

    }
}
