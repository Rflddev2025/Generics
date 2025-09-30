public class Main {
    public static void main(String[] args) {

        Garagem<Carro> garagem = new Garagem<>();

        CarroEsportivo ferrari = new CarroEsportivo("Ferrari F8", 2022);
        CarroSUV jeep = new CarroSUV("Jeep Compass", 2021);

        garagem.adicionarCarro(ferrari);
        garagem.adicionarCarro(jeep);

        System.out.println("Carros na garagem:");
        garagem.listarCarros();

        System.out.println("\nTestando aceleração:");
        garagem.testarAceleracao();
    }
}
