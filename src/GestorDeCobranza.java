public class GestorDeCobranza {

    public void intentarLiquidacionMaliciosa(CreditoCorporativo c){
      
        System.out.println("[Gestor]Intentando abono negativo de -5000...");
        c.abonarCapital(-5000);
    }

    public void aplicarAlivioFinanciero(creditoCorporativo c) {
        double descuento = c.getSaldoPendiente() * 0.5;
        System.out.println("[Gestor]Aplicando descuento del 50% ($" + descuento + ")..");
        c.abonarCapital(descuento);
    }
} 

