public class GestorDeCobranza {
    
    public void intentarLiquidacionMaliciosa(CreditoCorporativo c) {

        System.out.println("[GESTOR] Intentando abono negativo...");
        c.abonarCapital(-5000);
    }
public void aplicarAlivioFinanciero(CreditoCorporativo c) {
        double montoAlivio = c.getSaldoPendiente() * 0.5;
        c.abonarCapital(montoAlivio);
        System.out.println("[GESTOR] Alivio del 50% aplicado en el gestor.");
    }
}