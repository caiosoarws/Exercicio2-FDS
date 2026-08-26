public class App {
    public static void main(String[] args) throws Exception {
        String email = "bernardo.copstein@pucrs.br";
        EstrategiaValidador validar = new ValidadorEmail();

        Validador validador = new Validador(validar, email);

        if (validador.validar()){
            System.out.println(email+" é um email válido!");
        }else{
            System.out.println(email+" não é um email válido!");
        }
    }
}
