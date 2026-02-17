public class CreditoCorporativo {
    private final String id; 
    private double montoPrestado;
    private double saldoPendiente;
    private double tasaInteres;
    // private boolean EsRiesgoso;


    public CreditoCorporativo(String id, double montoPrestado, double tasaInteres) {
        this.id = id;
        this.montoPrestado = montoPrestado;
        this.tasaInteres = tasaInteres;
        this.saldoPendiente = montoPrestado;
    }


    public CreditoCorporativo(String id, double montoPrestado, double tasaInteres, double saldoPendiente) {
        this.id = id;
        this.montoPrestado = montoPrestado;
        this.tasaInteres = tasaInteres;
        this.saldoPendiente = saldoPendiente;
    }

    public CreditoCorporativo(String id, double monto) {
        this.id = id;
        this.montoPrestado = monto;
        this.tasaInteres = 1.5;
        this.saldoPendiente = monto;
    }


    public boolean getEsRiesgoso() {
        return this.saldoPendiente > (this.montoPrestado * 1.20);
    }

    public void abonarCapital(double cantidad) {
        if (cantidad > 0) {
            if (this.saldoPendiente - cantidad >= 0) {
                this.saldoPendiente -= cantidad;
            } else {
                System.out.println("OPERACIÓN RECHAZADA: El saldo no puede ser negativo.");
            }
        } else {
            System.out.println("ERROR: La cantidad a abonar debe ser positiva.");
        }
    }

    public void capitalizarIntereses() {
        this.saldoPendiente += (this.saldoPendiente * (this.tasaInteres / 100));
        
        if (this.getEsRiesgoso()) {
            System.out.println("[ALERTA SEGURIDAD] ¡Crédito Crítico! El saldo superó el 120% del monto inicial.");
        }
    }
    public double getSaldoPendiente() { return saldoPendiente; }
    public String getId() { return id; }
}