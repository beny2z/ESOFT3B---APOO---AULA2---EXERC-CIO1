public class Carro {
    private String modelo;
    private String cor;
    private int ano;

    public Carro(String modelo, String cor, int ano) {
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
    }

    public void acelerar() {
        System.out.println(modelo + " está acelerando");
    }

    public void frear() {
        System.out.println(modelo + " está freando");
    }
}
