public class creditoCorporativo{

    private String Id;
    private double montoPrestado;
    private double saldoPendiente;
    private double tasaInteres;
    private boolean esRiesgoso;

   /* Credito Estandar*/
    public creditoCorporativo(String _Id, double _montoPrestado, double _tasaInteres){
        Id=_Id
        montoPrestado=_montoPrestado
        saldoPendiente=_saldoPendiente
        tasaInteres=_tasaInteres
        esRiesgoso=false
    }
    /*Credito Refinancicacion*/
    public creditoCorporativo(String _Id, double _montoPrestado, double _saldoPendiente, double _tasaInteres){
        Id=_Id
        montoPrestado=_montoPrestado
        saldoPendiente=_saldoPendiente
        tasaInteres=_tasaInteres
        esRiesgoso=false
        
    }

    /*Credito VIP*/
    public creditoCorporativo(String _Id, double _montoPrestado,  double _tasaInteres){
        Id=_Id
        montoPrestado=_montoPrestado
        saldoPendiente=_saldoPendiente
        tasaInteres=1.5
        esRiesgoso=false
    }

    public void saldoPendiente(_saldoPendiente){
        if (saldoPendiente <=0){
           saldoPendiente=_saldoPendiente   
        }else {
            system.out.println("Operacion rechazada: El soldo no puede ser negativo.");
        }   
    }



    public void setsaldoPendiente(double saldoPendiente){
        this.saldoPendiente=saldoPendiente;
    }
}
