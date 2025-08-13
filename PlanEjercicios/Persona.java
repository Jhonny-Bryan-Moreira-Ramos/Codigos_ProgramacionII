import java.text.DecimalFormat;

public class Persona {
    public static final int NUMERO_MAXIMO_DE_PLANES = 5;
    public static final int EJERCICIOS_POR_KILO_DE_PESO = 7;
    private Persona objetivoDeseado;
    private final String nombre;
    private final int edad;
    private double peso;
    private final double pesoInicial;
    private double estatura;
    private final double estaturaInicial;
    private double contabilidad;
    private final Dieta descripción;
    private int numeroDePlanes = 0;
    private boolean planActivo = true;
    private PlanDeEjercicios[] planesDeEjercicios = new PlanDeEjercicios[NUMERO_MAXIMO_DE_PLANES];

    public Persona(String nombre, int edad, double peso, double estatura, Dieta descripción) {

        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.estatura = estatura;
        this.descripción = descripción;
        this.pesoInicial = peso;
        this.estaturaInicial = estatura;

    }

    public void asignarPlanDeEjercicios(PlanDeEjercicios planDeEjercicios) {
        if (objetivoDeseado == null) {
            System.out.println(nombre.toUpperCase());
            System.out.println("NO PUEDES AGENDAR TUS PLANES DE EJERCICIOS SI NO PLANTEAS TU OBJETIVO\n");
            return;
        }
        if (planesMaximosAlcanzados()) {
            System.out.println(nombre.toUpperCase() + "\nDescansa, que ya tienes muchas PLANES para la semana\n");
            return;
        } else if (planDeEjercicios.evaluarDiasDeDescanso(planDeEjercicios)) {
            System.out.println(nombre.toUpperCase() + "\nNo puedes asignar un plan para el día : "
                    + planDeEjercicios.mostrarHorarioDía(planDeEjercicios) + "\nDescansa un día\n");
            return;
        } else if (numeroDePlanes >= 1) {
            if (planDeEjercicios.existeUnPlan(planesDeEjercicios, planDeEjercicios)) {
                System.out.println(nombre.toUpperCase() + "\nNo puedes asignar otro plan para el dia (" +
                        planDeEjercicios.mostrarHorarioDía(planDeEjercicios) + ")\nPorque ya existe\n");
                return;
            }
        }
        planesDeEjercicios[numeroDePlanes++] = planDeEjercicios;
        System.out.println(nombre.toUpperCase() + "\nHas agregado con éxito el " + numeroDePlanes + " plan de la semana.\n" +
                "Para el día: " + planDeEjercicios.mostrarHorarioDía(planDeEjercicios) + "\n");
    }

    private boolean planesMaximosAlcanzados() {
        return numeroDePlanes == Persona.NUMERO_MAXIMO_DE_PLANES;
    }

    public void realizarPlan(Día día) {
        boolean seEncontroPlan = false;
        for (PlanDeEjercicios planDeEjercicio : planesDeEjercicios) {
            if (planDeEjercicio != null && planDeEjercicio.compararRutinas(día)) {
                System.out.println("RUTINA DE " + nombre.toUpperCase() + " ( "
                        + planDeEjercicio.mostrarHorarioDía(planDeEjercicio) + ")");
                contabilidad += planDeEjercicio.obtenerEjerciciosRealizados();
                System.out.println(planDeEjercicio.hacerRutina());
                seEncontroPlan = true;
            }
        }
        if (!seEncontroPlan) {
            System.out.println(nombre.toUpperCase());
            System.out.println("NO HAY PLANES PARA EL DIA: " + día.toString() + "\n");
        }
        // Modificar el peso de la persona según el número de ejercicios y su intensidad
        double pesoGeneradoEnPlanDelDía = Math.floor(contabilidad / EJERCICIOS_POR_KILO_DE_PESO);
        if (contabilidad >= EJERCICIOS_POR_KILO_DE_PESO && estaGanandoPeso()) {
            peso -= pesoGeneradoEnPlanDelDía;
        } else {
            peso += pesoGeneradoEnPlanDelDía;
        }
        // crece 01 % del peso que genera en cada plan diario.
        estatura += 0.01 * pesoGeneradoEnPlanDelDía;
        //Calcula el resto del peso generado
        contabilidad = Math.IEEEremainder(contabilidad, EJERCICIOS_POR_KILO_DE_PESO);
    }

    private boolean estaGanandoPeso() {
        return pesoInicial > objetivoDeseado.pesoInicial;
    }

    public void establecerObjetivo(Persona objetivoDeseado) {
        this.objetivoDeseado = objetivoDeseado;
        System.out.println(nombre.toUpperCase());
        System.out.println("Se ha guardado exitosamente el objetivo deseado\n");
    }

    @Override
    public String toString() {
        return "-----------OBJETIVO-----------" +
                "\nEDAD: " + edad +
                "\nPESO: " + peso +
                "\nESTATURA: " + estatura +
                "\nDESCRIPCIÓN: " + descripción;
    }

    public void verificarAvances() {
        if (planSigueEnPie() && objetivoDeseado != null) {
            System.out.println("----------VERIFICACIÓN DE AVANCES DE " + nombre.toUpperCase() +
                    "\nEDAD: " + edad +
                    "\nPESO INICIAL: " + pesoInicial +
                    "\nPESO ACTUAL: " + peso +
                    "\nESTATURA INICIAL: " + estaturaInicial +
                    "\nESTATURA ACTUAL: " + estatura);
            System.out.println(objetivoDeseado.toString());
            System.out.println(compararConObjetivo());
        }
    }

    private boolean planSigueEnPie() {
        return planActivo;
    }

    private String compararConObjetivo() {
        DecimalFormat formato = new DecimalFormat("#.##");
        String objetivo = (objetivoDeseado.peso > peso) ? "ganar " : "perder ";
        double pesoHaAlcanzar = peso - objetivoDeseado.pesoInicial;
        double estaturaHaAlcanzar = objetivoDeseado.estaturaInicial - estatura;
        return "-----------AVANCES RESPECTO A OBJETIVO-----------" +
                "\nEDAD: " + edad +
                "\nPESO: Te falta " + objetivo + Math.abs(pesoHaAlcanzar) + " kg de peso para cumplir con el objetivo" +
                "\nESTATURA: Te falta " + formato.format(estaturaHaAlcanzar) + " m para cumplir con tu objetivo";
    }

    public void abandonarPlan() {
        System.out.println("---------------------------------------------------------------------------");
        System.out.println("--- " + nombre.toUpperCase() + " HAZ ABANDONADO TU PLAN DE EJERCICIOS------");
        System.out.println("---------------------------------------------------------------------------");
        planesDeEjercicios = new PlanDeEjercicios[NUMERO_MAXIMO_DE_PLANES];
        planActivo = false;
    }
}


