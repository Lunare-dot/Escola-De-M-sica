package escolademusica;

public class Bateria extends InstrumentoAbstrato{
    private int numeroDePeças;
    
    public Bateria (String nome, String material,int numeroDePeças){
        super(nome, material);   
        this.numeroDePeças = numeroDePeças;
    }
    
    @Override
    public void tocar(){
        System.out.println("Tocando o intrumento " + getNome() + " com " + numeroDePeças + " pratos");
        System.out.println("TUM TUM TSS TUM TSS");
    }
    
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Ajustando tensão das peles.");
    }
    
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Numero de peças:" + numeroDePeças);
    }
}
