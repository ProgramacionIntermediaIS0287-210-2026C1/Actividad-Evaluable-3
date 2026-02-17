public class SistemaBancario {
    public static void main(String[] args) {
        CreditoCorporativo miCredito = new CreditoCorporativo("CORP-99", 10000, 5.0);

        System.out.println("Capitalizar intereses");
        for (int i = 1; i <= 5; i++) {
            miCredito.capitalizarIntereses();
            System.out.printf("Mes credito", i, miCredito.getSaldoPendiente());
        }

        System.out.println("Auditoria");
        System.out.println("¿Es riesgoso?: " + (miCredito.getEsRiesgoso() ? "Si" : "No"));

        System.out.println("Prueba de Referencia");
        System.out.printf("Saldo antes del alivio", miCredito.getSaldoPendiente());

        GestorDeCobranza gestor = new GestorDeCobranza();
        gestor.aplicarAlivioFinanciero(miCredito);

        System.out.printf("Saldo después del alivio", miCredito.getSaldoPendiente());
    }
}
    