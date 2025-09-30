public class CarroEsportivo extends Carro {
    public CarroEsportivo(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void acelerar() {
        System.out.println(getModelo() + " acelerando rápido! ");
    }
}
