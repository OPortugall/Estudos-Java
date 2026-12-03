public class metodos {
    public double somar(int num1, int num2) {
        return num1 + num2;
    }

    public void main(String[] args) throws Exception {
        System.out.print(somar(1, 2));
        System.out.print(dividir(1, 0));
    }

    public double dividir(int dividendo, int divisor) throws Exception {
        return dividendo / divisor;
    }

}
