
public enum Día {
    LUNES, MARTES, MIÉRCOLES, JUEVES, VIERNES, SÁBADO, DOMINGO;

    public boolean excluirDíasDeDescanso( Día día) {
        if (esDiaDeDescanso(día)){
            return true;
        }
        return false;
    }

    private static boolean esDiaDeDescanso( Día día) {
        return día == SÁBADO || día == DOMINGO;
    }

}
