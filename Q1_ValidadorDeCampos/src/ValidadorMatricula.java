public class ValidadorMatricula implements EstrategiaValidador {
    
    public boolean valida(String valor){

        ValidadorInteiro inteiro = new ValidadorInteiro();
        if (!inteiro.valida(valor)){
            return false;
        }

        for(int i=0;i<valor.length();i++){
                    if (!Character.isDigit(valor.charAt(i))){
                        return false;
                    }
                }
                return true;
    }
}