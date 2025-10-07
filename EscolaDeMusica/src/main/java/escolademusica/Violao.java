package escolademusica;

public class Violao extends InstrumentoAbstrato{
    private int numeroDeCordas;
    
    public Violao (String nome, String material, int numeroDeCordas){
        super(nome, material);   
        this.numeroDeCordas = numeroDeCordas;
    }
    
    @Override
    public void tocar(){
        System.out.println("Tocando o intrumento " + getNome() + " com " + numeroDeCordas + " cordas");
        System.out.println("Plim-plim strim tcharaaaan");
    }
    
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Afinando as cordas do violão");
    }
    
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Número de cordas: " + numeroDeCordas);
    }
            
}