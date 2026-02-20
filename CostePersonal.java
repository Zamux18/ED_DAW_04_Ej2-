public class CostePersonal {

    private static final int VALOR_HORA_EXTRA = 20;

    static float costeDelPersonal(Trabajador[] trabajadores) {
        float costeFinal = 0;

        for (Trabajador trabajador : trabajadores) {
            costeFinal += calcularCosteTrabajador(trabajador);
        }

        return costeFinal;
    }

    private static float calcularCosteTrabajador(Trabajador trabajador) {
        int tipo = trabajador.getTipoTrabajador();

        if (tipo == Trabajador.DIRECTOR || tipo == Trabajador.SUBDIRECTOR) {
            return trabajador.getNomina();
        }

        return trabajador.getNomina() + (trabajador.getHorasExtras() * VALOR_HORA_EXTRA);
    }
}