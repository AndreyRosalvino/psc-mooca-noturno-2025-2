public class Calculadora {
    
    public int soma(int a, int b){
        int resultado;
        resultado = a + b;
        return resultado;
    }

    public int soma(String a, int b){
        int resultado;
        resultado = Integer.parseInt(a) + b;
        return resultado;
    }

     public int soma(int a, int b, int c){
        int resultado;
        resultado = a + b;
        return resultado;
    }

    public int soma(int a, String b){
        int resultado;
        resultado = Integer.parseInt(a) + b;
        return resultado;
    }

    public int subtracao(int a, int b){
        int resultado;
        resultado = a - b;
        return resultado;
    }

    public int multiplicacao(int a, int b){
        int resultado;
        resultado = a * b;
        return resultado;
    }
}
