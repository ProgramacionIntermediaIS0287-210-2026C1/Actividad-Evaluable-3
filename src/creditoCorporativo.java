public class creditoCorporativo{
    private String Id;
    private double montoPrestado;
    private double saldoPendiente;
    private double tasaInteres;
    private boolean esRiesgoso;

   /* Credito Estandar*/
    public creditoCorporativo(String Id, double montoPrestado, double tasaInteres){
         this.Id = Id;
         this.montoPrestado =montoPrestado;
         this.saldoPendiente=montoPrestado;
         this.tasaInteres=tasaInteres;
         this.esRiesgoso = false;
    }

    /*Credito Refinancicacion*/
    public creditoCorporativo(String Id, double montoPrestado, double saldoPendiente, double tasaInteres){
         this.Id=Id;
         this.montoPrestado=montoPrestado;
         this.saldoPendiente=saldoPendiente;
         this.tasaInteres=tasaInteres;
         this.esRiesgoso=false;
        
    }

    /*Credito VIP*/
    public creditoCorporativo(String Id, double montoPrestado){
         this.Id=Id;
        this.montoPrestado=montoPrestado;
        this.saldoPendiente=montoPrestado;
        this.tasaInteres=1.5;
        this.esRiesgoso = false;
    }

 /* Regla de Riesgo */
    
    public boolean isEsRiesgoso() {
        return this.saldoPendiente > (this.montoPrestado * 1.20);
    }
    public void abandonarCapital(double cantidad) {
        if(cantidad <=0){
            System.out.println("la cantidad debe ser positiva.");
            return;
        }

    /*Regla de Integridad*/
   
        if (this.saldoPendiente - cantidad < 0){
           System.out.println("RECHAZADA el abono excedio el saldo pendiente.");
        }else{
            this.saldoPendiente = cantidad;
        }
    }

/*capitalizarIntereses */
    public void capitalizarIntereses(){
        double interesesCalculo = this.saldoPendiente *(this.tasaInteres/100);
        this.saldoPendiente = tasaInteres + interesesCalculo;

        /*verificacion de alerta */
        if(isEsRiesgoso()){
            System.out.println("alerta credito" + Id + "ha pasado a estado Riesgoso.");
        }
    }
    
public String getId() { return Id; }
    public double getSaldoPendiente() { return saldoPendiente; }

  }