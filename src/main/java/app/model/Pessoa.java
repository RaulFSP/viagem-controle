package app.model;

import app.model.enums.NaturezaPessoa;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pessoas")
public class Pessoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NaturezaPessoa natureza;

    @OneToMany(mappedBy = "destino", cascade = {CascadeType.MERGE,CascadeType.PERSIST},targetEntity = Viagem.class,fetch = FetchType.LAZY)
    private final List<Viagem> viagensDestino= new ArrayList<>();

    @OneToMany(mappedBy = "operador", cascade = {CascadeType.MERGE,CascadeType.PERSIST},targetEntity = Viagem.class,fetch = FetchType.LAZY)
    private final List<Viagem> viagensOperador= new ArrayList<>();

    public Pessoa() {
    }

    public Pessoa(String nome, NaturezaPessoa natureza) {
        this.nome = nome;
        this.natureza = natureza;
    }
    public void addViagemOperador(Viagem viagem){
        this.viagensOperador.add(viagem);
        viagem.setOperador(this);
    }
    public void addViagemDestino(Viagem viagem){
        this.viagensDestino.add(viagem);
        viagem.setOperador(this);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public NaturezaPessoa getNatureza() {
        return natureza;
    }

    public void setNatureza(NaturezaPessoa natureza) {
        this.natureza = natureza;
    }
}
