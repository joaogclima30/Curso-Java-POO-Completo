package POO.Emcapsulamento;

public class emcapsulamento {
    private String name;

    //Usado sempre para Atributos que NAO PODEM ser alterados pelo usuario ex: SALDO DO BANCO

    public void setName(String nome){
        this.name = nome;
    }

    public String getName() {
        return name;
    }
}
