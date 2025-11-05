package escolademusica;

public class Piano extends InstrumentoAbstrato{
    private int numeroDeTeclas;
    
    public Piano (String nome, String material,int numeroDeTeclas){
        super(nome, material);   
        this.numeroDeTeclas = numeroDeTeclas;
    }
    
    @Override
    public void tocar(){
        System.out.println("Tocando o intrumento " + getNome() + " com " + numeroDeTeclas + " teclas");
        System.out.println("PlimPlimPlom\nPlimPlimPlom\nPlimPlom");
    }
    
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Ajustando a tensão das cordas.");
    }
    
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Número de teclas: " + numeroDeTeclas);
    }
}
