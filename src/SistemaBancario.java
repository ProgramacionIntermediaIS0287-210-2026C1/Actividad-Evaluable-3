public class SistemaBancario{
    public static void main(String[] args){
        creditoCorporativo miCredito = new creditoCorporativo("CORP-99", 10000, 5.0);
        System.out.println("Crédito creado: " + miCredito.getId() + " | Saldo: " + miCredito.getSaldoPendiente());

        /* simulacion del tiempo */ 
        System.out.println(" intereses");
        for (int i = 1; i <= 5; i++) {
            miCredito.capitalizarIntereses();
            System.out.println("mes " + i + ": Saldo = " + String.format(" miCredito.getSaldoPendiente()"));
        }

        /* Auditoria de Estado */
        System.out.println("Es el crédito riesgoso" + (miCredito.isEsRiesgoso() ? "SÍ" : "NO"));

        /* Prueba de Referencia*/
        System.out.println("Prueba de Gestor ");
        System.out.println("Saldo antes descuento : " + miCredito.getSaldoPendiente());
        
        GestorDeCobranza gestor = new GestorDeCobranza();
        gestor.aplicarAlivioFinanciero(miCredito);

        System.out.println("Saldo después del descuento  (en Main): " + miCredito.getSaldoPendiente());

    }
}
