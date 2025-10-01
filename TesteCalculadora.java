import javax.swing.JOptionPane;

public class TesteCalculadora extends Calculadora {
    public static void main(String[] args) {
        
        Calculadora calc = new Calculadora();
        CalculadoraCientifica cc = new CalculadoraCientifica();

        int op = Integer.parseInt(JOptionPane.showInputDialog("Escolha a operacao: \n1 - Soma\n2 - Soma com 2 números\n3 - Subtração\n4 - Multiplicação\n5 - Divisão"));

        double operando1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro operando:"));
        double operando2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo operando:"));
       
        double resultado;

        if(op == 1){
            resultado = calc.soma(operando1, operando2);
            JOptionPane.showMessageDialog(null, "O resultado da soma e: " + resultado);
        }else if(op == 2){
            double operando3 = Integer.parseInt(JOptionPane.showInputDialog("Digite o terceiro operando:"));
            resultado = calc.soma(operando1, operando2, operando3);
            JOptionPane.showMessageDialog(null, "O resultado da soma e: " + resultado);
        } else if(op == 3){
            resultado = calc.subtracao(operando1, operando2);
            JOptionPane.showMessageDialog(null, "O resultado da subtracao e: " + resultado);
        } else if(op == 4){
            resultado = calc.multiplicacao(operando1, operando2);
            JOptionPane.showMessageDialog(null, "O resultado da multiplicacao e: " + resultado);
        } else if(op == 5){
             resultado = calc.divisao(operando1, operando2);
            JOptionPane.showMessageDialog(null, "O resultado da divisao e: " + resultado);
        } else {
            JOptionPane.showMessageDialog(null, "Operacao invalida!");
        }
    }
}



