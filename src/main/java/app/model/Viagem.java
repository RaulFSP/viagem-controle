package app.model;

import app.model.enums.NaturezaViagem;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "viagens")
public class Viagem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate dataOcorrencia;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NaturezaViagem natureza;

    @ManyToOne(fetch = FetchType.LAZY,cascade = {CascadeType.MERGE},targetEntity = Pessoa.class)
    @JoinColumn(name = "destino_id", nullable = false)
    private Pessoa destino;

    @ManyToOne(fetch = FetchType.LAZY,cascade = {CascadeType.MERGE},targetEntity = Pessoa.class)
    @JoinColumn(name = "operador_id", nullable = false)
    private Pessoa operador;

    @OneToMany(targetEntity = Item.class,mappedBy = "viagem",fetch = FetchType.LAZY)
    private final List<Item> itens = new ArrayList<>();

    @Column(name = "is_concluida",nullable = false)
    private boolean isConcluida = false;

    public Viagem() {
    }

    public Viagem(LocalDate dataOcorrencia, Pessoa destino, Pessoa operador, NaturezaViagem natureza) {
        this.dataOcorrencia = dataOcorrencia;
        this.destino = destino;
        this.operador = operador;
        this.natureza = natureza;
    }


    public List<Item> getItens() {
        return itens;
    }

    public void addItem(Item item){
        this.itens.add(item);
        item.setViagem(this);
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataOcorrencia() {
        return dataOcorrencia;
    }

    public void setDataOcorrencia(LocalDate dataOcorrencia) {
        this.dataOcorrencia = dataOcorrencia;
    }

    public Pessoa getDestino() {
        return destino;
    }

    public void setDestino(Pessoa destino) {
        this.destino = destino;
    }

    public Pessoa getOperador() {
        return operador;
    }

    public void setOperador(Pessoa operador) {
        this.operador = operador;
    }

    public NaturezaViagem getNatureza() {
        return natureza;
    }

    public void setNatureza(NaturezaViagem natureza) {
        this.natureza = natureza;
    }

    public boolean isConcluida() {
        return isConcluida;
    }

    public void setConcluida(boolean concluida) {
        isConcluida = concluida;
    }
}
