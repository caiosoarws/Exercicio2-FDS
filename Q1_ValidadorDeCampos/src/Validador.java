public class Validador{
    EstrategiaValidador estrategia;
    String  valor;
    public Validador(EstrategiaValidador estrategia, String valor){
        this.valor = valor;
        this.estrategia = estrategia;
    }

    public boolean validar(){
        return estrategia.valida(valor);
    }

}