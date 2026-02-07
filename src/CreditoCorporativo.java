public class CreditoCorporativo {
    private String Id;
    private double montoPrestado;
    private double saldoPendiente;
    private double tasaInteres;
    private boolean esRiesgoso;

    public CreditoCorporativo(String Id, double montoPrestado,double tasaInteres) {
        this.Id = Id;
        this.montoPrestado = montoPrestado;
        this.saldoPendiente = montoPrestado;
        this.tasaInteres = tasaInteres;
        this.esRiesgoso = false;
        }

    public CreditoCorporativo(String Id, double montoPrestado,double tasaInteres, double saldoPendiente) {
        this.Id = Id;
        this.montoPrestado = montoPrestado;
        this.saldoPendiente = montoPrestado;
        this.tasaInteres = tasaInteres;
        this.esRiesgoso = false;
        }

    public CreditoCorporativo(String Id, double montoPrestado) {
        this.Id = Id;
        this.montoPrestado = montoPrestado;
        this.saldoPendiente = montoPrestado;
        this.tasaInteres = 1.5;
        this.esRiesgoso = false;
        }
    public void setsaldoPendiente (double saldoPendiente) {
        if (saldoPendiente < 0) {
            System.out.println("Error: saldoPendiente no puede ser negativo");
        } else {
            this.saldoPendiente = saldoPendiente;
        }
    }

    public String getId() {
        return Id;
    }

    public double getmontoPrestado() {
        return montoPrestado;
    }

    public double getsaldoPendiente() {
        return saldoPendiente;
    }

    public double gettasaInteres() {
        return tasaInteres;
    }

    public boolean getesRiesgoso() {
        return esRiesgoso;
    }
}

