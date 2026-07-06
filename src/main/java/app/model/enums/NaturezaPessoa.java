package app.model.enums;

public enum NaturezaPessoa {
    FISICA("física"),JURIDICA("jurídica");
    private String valor;

    private NaturezaPessoa(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
