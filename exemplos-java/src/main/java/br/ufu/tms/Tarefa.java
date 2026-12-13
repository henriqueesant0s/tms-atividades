package br.ufu.tms;

import java.time.Instant;
import java.util.Objects;

public class Tarefa {
    private final String id;
    private final String descricao;
    private final Instant criadaEm;
    private final boolean concluida;

    public Tarefa(String id, String descricao, Instant criadaEm, boolean concluida) {
        if (id == null || id.isBlank() || descricao == null || descricao.isBlank() || criadaEm == null) {
            throw new IllegalArgumentException("Campos da tarefa são obrigatórios");
        }
        this.id = id;
        this.descricao = descricao;
        this.criadaEm = criadaEm;
        this.concluida = concluida;
    }

    public String getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public Instant getCriadaEm() {
        return criadaEm;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public Tarefa concluir() {
        return new Tarefa(id, descricao, criadaEm, true);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tarefa outra)) return false;
        return concluida == outra.concluida
                && id.equals(outra.id)
                && descricao.equals(outra.descricao)
                && criadaEm.equals(outra.criadaEm);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, descricao, criadaEm, concluida);
    }
}
