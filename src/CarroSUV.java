public class CarroSUV extends Carro {
    public CarroSUV(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void acelerar() {
        System.out.println(getModelo() + " acelerando com força! ");
    }
}
