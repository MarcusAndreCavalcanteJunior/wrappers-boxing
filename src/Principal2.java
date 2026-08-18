public class Principal2 {

    public static void main(String[] args) {
        Cliente c1iente = new Cliente();
//        c1iente.idade = Integer.valueOf(20);
//      c1iente.idade = Integer.valueOf("vinte e cinco"); errado ele não
//      consegue converter. No exemplo abaixo ele consegue
        c1iente.idade = Integer.valueOf("25");
        System.out.printf("Idade %d%n", c1iente.idade);
    }
}
