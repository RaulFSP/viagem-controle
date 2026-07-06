package app.model.enums;

public enum NaturezaViagem {
    ENTREGA("entrega"),COLETA("coleta"),ENTREGA_COLETA("entrega-coleta");
    private String valor;

    private NaturezaViagem(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
