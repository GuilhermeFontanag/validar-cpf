
import java.util.regex.Pattern;


public class validadorCpf{
    void main(String[] args) {
        IO.println("insira seu cpf");
        cpf();
    }

    static void  cpf() {
        //entrada
        IO.print("informe o cpf (apenas numeros)");
        String teclado = IO.readln().trim();
        // numeros repetidos
        Pattern repetiu = Pattern.compile("(\\d)\\1{10,}");
        if (repetiu.matcher(teclado).find()) {
            IO.println("sem repetição, escreva certo");
            return;
        }
        //definir se possui espaços em branco
        if (teclado.isBlank()) {
            IO.println("escreva por favor");
            return;
        }
        //verificar se foi digitado literalmente 11 digitos
        if (teclado.length() != 11) {
            IO.println("escreva o numero correto");
            return;
        }
        //calculo do cpf
        //calculo digito verificador 1
        int soma1 = 0;
        for (int i = 0 ; i<9; i++){
            int digito1 = (teclado.charAt(i)-'0');
            soma1 +=digito1*(10-i);
        }
        int resto1 = soma1 % 11;
        int resultado = (resto1 < 2) ? 0 : 11 - resto1;
        //calculo digito verificador 2
        int soma2 = 0;
        for (int i = 0 ; i<10; i++){
            int digito2 = (teclado.charAt(i)-'0');
            soma2 +=digito2*(11-i);
        }
        int resto2 = soma2 % 11;
        int resultado2 = (resto2 < 2) ? 0 : 11 - resto2;
        //o valor desejado;
        if (resultado == (teclado.charAt(9) - '0') &&
                resultado2 == teclado.charAt(10) - '0')
        {
            IO.println("cpf valido");
        }else{
            IO.println("cpf invalido");
        }

    }
}