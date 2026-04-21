public class GranTurismo extends CocheDeCarreras {
    private int pesoExtraLastre ;
    public GranTurismo (int pesoExtraLastre, String marca, String modelo, int velocidadMaxima){
        super(marca, modelo, velocidadMaxima);
        this.pesoExtraLastre=pesoExtraLastre;
    }
    @Override
    public void competir(){
        if (pesoExtraLastre<100){
            System.out.println("conduce bien ");
        }else{
            System.out.println( "conduce mal ");
        }
    }
}
