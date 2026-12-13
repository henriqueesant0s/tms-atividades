package br.ufu.tms;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GerenciadorTarefas {
    private final Map<String, Tarefa> tarefas = new LinkedHashMap<>();

    public void adicionar(Tarefa tarefa) {
        if (tarefas.containsKey(tarefa.getId())) {
            throw new IllegalArgumentException("ID duplicado");
        }
        tarefas.put(tarefa.getId(), tarefa);
    }

    public void remover(String id) {
        if (tarefas.remove(id) == null) {
            throw new IllegalArgumentException("Tarefa não encontrada");
        }
    }

    public void concluir(String id) {
        Tarefa atual = tarefas.get(id);
        if (atual == null) {
            throw new IllegalArgumentException("Tarefa não encontrada");
        }
        tarefas.put(id, atual.concluir());
    }

    public void concluirTodas() {
        for (String id : new ArrayList<>(tarefas.keySet())) {
            tarefas.put(id, tarefas.get(id).concluir());
        }
    }

    public List<Tarefa> porStatus(boolean concluida) {
        List<Tarefa> resultado = new ArrayList<>();
        for (Tarefa t : tarefas.values()) {
            if (t.isConcluida() == concluida) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    public List<Tarefa> ordenadasPorCriacao() {
        List<Tarefa> lista = new ArrayList<>(tarefas.values());
        lista.sort(Comparator.comparing(Tarefa::getCriadaEm));
        return lista;
    }

    public List<Tarefa> todas() {
        return new ArrayList<>(tarefas.values());
    }

    public void salvar(Path arquivo) throws IOException {
        List<String> linhas = new ArrayList<>();
        for (Tarefa t : tarefas.values()) {
            String descCodificada = Base64.getEncoder()
                    .encodeToString(t.getDescricao().getBytes(StandardCharsets.UTF_8));
            linhas.add(t.getId() + "\t" + descCodificada + "\t" + t.getCriadaEm() + "\t" + t.isConcluida());
        }
        Files.write(arquivo, linhas);
    }

    public static GerenciadorTarefas carregar(Path arquivo) throws IOException {
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();
        for (String linha : Files.readAllLines(arquivo)) {
            String[] partes = linha.split("\t", 4);
            if (partes.length != 4) {
                throw new IOException("Linha inválida no arquivo de tarefas");
            }
            String descricao = new String(Base64.getDecoder().decode(partes[1]), StandardCharsets.UTF_8);
            Tarefa t = new Tarefa(partes[0], descricao, Instant.parse(partes[2]), Boolean.parseBoolean(partes[3]));
            gerenciador.adicionar(t);
        }
        return gerenciador;
    }
}
