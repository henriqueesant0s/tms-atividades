package br.ufu.tms;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Clock;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.regex.Pattern;

public class Usuario {
    private static final Pattern REGEX_NOME = Pattern.compile("[A-Za-zÀ-ÿ]+(?: [A-Za-zÀ-ÿ]+)*");
    private static final Pattern REGEX_EMAIL = Pattern.compile("[A-Za-z0-9._]+@[A-Za-z0-9]+(?:[.-][A-Za-z0-9]+)*");

    public enum AlgoritmoHash {
        SHA_256("SHA-256"),
        SHA_1("SHA-1"),
        MD5("MD5");

        private final String nome;

        AlgoritmoHash(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return nome;
        }
    }

    private final Clock clock;
    private String nome;
    private String email;
    private String senhaHash;
    private String algoritmo = "SHA-256";
    private final List<Instant> falhas = new ArrayList<>();
    private Instant bloqueadoAte;

    public Usuario() {
        this(Clock.systemDefaultZone());
    }

    public Usuario(Clock clock) {
        this.clock = clock;
    }

    public static String gerarHash(String texto, String algoritmo) {
        if (texto == null) {
            throw new IllegalArgumentException("Texto não pode ser nulo");
        }
        try {
            MessageDigest md = MessageDigest.getInstance(algoritmo);
            byte[] bytes = md.digest(texto.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalArgumentException("Algoritmo desconhecido: " + algoritmo, e);
        }
    }

    public void setNome(String nome) {
        if (nome == null || !REGEX_NOME.matcher(nome).matches()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        this.nome = nome;
    }

    public void setEmail(String email) {
        if (email == null || !REGEX_EMAIL.matcher(email).matches()) {
            throw new IllegalArgumentException("E-mail inválido");
        }
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void setSenha(String senha) {
        setSenha(senha, this.algoritmo);
    }

    public void setSenha(String senha, String algoritmo) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Senha obrigatória");
        }
        this.senhaHash = gerarHash(senha, algoritmo);
        this.algoritmo = algoritmo;
    }

    public boolean autenticar(String senha) {
        return autenticar(senha, this.algoritmo);
    }

    public boolean autenticar(String senha, String algoritmo) {
        Instant agora = clock.instant();
        if (bloqueadoAte != null && agora.isBefore(bloqueadoAte)) {
            throw new ExceededAttemptsException();
        }
        if (bloqueadoAte != null) {
            bloqueadoAte = null;
            falhas.clear();
        }
        if (email == null || senhaHash == null) {
            throw new IllegalStateException("Usuário não configurado");
        }

        String tentativa = gerarHash(senha, algoritmo);
        if (tentativa.equals(senhaHash)) {
            falhas.clear();
            return true;
        }

        falhas.removeIf(t -> t.isBefore(agora.minusSeconds(30)));
        falhas.add(agora);
        if (falhas.size() >= 4) {
            bloqueadoAte = agora.plusSeconds(60);
            throw new ExceededAttemptsException();
        }
        return false;
    }
}
