package br.ufu.tms;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Clock;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

/** Implementações pequenas para as atividades práticas das aulas 6 a 9. */
public final class Exercicios {
    private Exercicios() {}

    public static final class HelloJUnit {
        public String sayHello() { return "Hello, World of Tests!"; }
    }

    public static final class Calculadora {
        public double somar(double a, double b) { return a + b; }
        public double subtrair(double a, double b) { return a - b; }
        public double multiplicar(double a, double b) { return a * b; }
        public double dividir(double a, double b) {
            if (b == 0.0) throw new ArithmeticException("Divisão por zero");
            return a / b;
        }
        public double potencia(double base, double expoente) { return Math.pow(base, expoente); }
        public double raiz(double valor) {
            if (valor < 0) throw new IllegalArgumentException("Raiz real de número negativo");
            return Math.sqrt(valor);
        }
    }

    public static final class ManipuladorStrings {
        public String inverter(String texto) {
            Objects.requireNonNull(texto, "texto");
            return new StringBuilder(texto).reverse().toString();
        }
        public int contar(String texto, char caractere) {
            Objects.requireNonNull(texto, "texto");
            return (int) texto.chars().filter(c -> c == caractere).count();
        }
        public boolean palindromo(String texto) {
            Objects.requireNonNull(texto, "texto");
            String normalizado = texto.toLowerCase(Locale.ROOT).replaceAll("[^\\p{L}\\p{N}]", "");
            return normalizado.contentEquals(new StringBuilder(normalizado).reverse());
        }
        public String maiusculas(String texto) { return Objects.requireNonNull(texto).toUpperCase(Locale.ROOT); }
        public String minusculas(String texto) { return Objects.requireNonNull(texto).toLowerCase(Locale.ROOT); }
    }

    public record Tarefa(String id, String descricao, Instant criadaEm, boolean concluida) {
        public Tarefa {
            if (id == null || id.isBlank() || descricao == null || descricao.isBlank() || criadaEm == null)
                throw new IllegalArgumentException("Campos da tarefa são obrigatórios");
        }
        Tarefa concluir() { return new Tarefa(id, descricao, criadaEm, true); }
    }

    public static final class GerenciadorTarefas {
        private final Map<String, Tarefa> tarefas = new LinkedHashMap<>();
        public void adicionar(Tarefa tarefa) {
            if (tarefas.putIfAbsent(tarefa.id(), tarefa) != null) throw new IllegalArgumentException("ID duplicado");
        }
        public void remover(String id) { if (tarefas.remove(id) == null) throw new IllegalArgumentException("Tarefa ausente"); }
        public void concluir(String id) { tarefas.compute(id, (k, v) -> v == null ? null : v.concluir()); if (!tarefas.containsKey(id)) throw new IllegalArgumentException("Tarefa ausente"); }
        public void concluirTodas() { tarefas.replaceAll((id, tarefa) -> tarefa.concluir()); }
        public List<Tarefa> porStatus(boolean concluida) { return tarefas.values().stream().filter(t -> t.concluida() == concluida).toList(); }
        public List<Tarefa> ordenadasPorCriacao() { return tarefas.values().stream().sorted(Comparator.comparing(Tarefa::criadaEm)).toList(); }
        public List<Tarefa> todas() { return List.copyOf(tarefas.values()); }
        public void salvar(Path arquivo) throws IOException {
            List<String> linhas = tarefas.values().stream().map(t -> String.join("\t", t.id(),
                    java.util.Base64.getEncoder().encodeToString(t.descricao().getBytes(java.nio.charset.StandardCharsets.UTF_8)),
                    t.criadaEm().toString(), Boolean.toString(t.concluida()))).toList();
            Files.write(arquivo, linhas);
        }
        public static GerenciadorTarefas carregar(Path arquivo) throws IOException {
            GerenciadorTarefas resultado = new GerenciadorTarefas();
            for (String linha : Files.readAllLines(arquivo)) {
                String[] c = linha.split("\t", 4);
                if (c.length != 4) throw new IOException("Arquivo de tarefas inválido");
                String descricao = new String(java.util.Base64.getDecoder().decode(c[1]), java.nio.charset.StandardCharsets.UTF_8);
                resultado.adicionar(new Tarefa(c[0], descricao, Instant.parse(c[2]), Boolean.parseBoolean(c[3])));
            }
            return resultado;
        }
    }

    @FunctionalInterface public interface Hasher { String hash(String texto, String algoritmo); }

    public static final class ShaHasher implements Hasher {
        @Override public String hash(String texto, String algoritmo) {
            try {
                byte[] digest = MessageDigest.getInstance(algoritmo).digest(texto.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                return java.util.Base64.getEncoder().encodeToString(digest);
            } catch (NoSuchAlgorithmException e) { throw new IllegalArgumentException("Algoritmo desconhecido: " + algoritmo, e); }
        }
    }

    public static final class ExceededAttemptsException extends RuntimeException {
        public ExceededAttemptsException() { super("Limite de tentativas excedido; aguarde um minuto"); }
    }

    public static final class Usuario {
        private static final Pattern NOME = Pattern.compile("[\\p{L}]+(?: [\\p{L}]+)*");
        private static final Pattern EMAIL = Pattern.compile("[A-Za-z0-9._]+@[A-Za-z0-9]+(?:[.-][A-Za-z0-9]+)*");
        private final Hasher hasher;
        private final Clock clock;
        private String nome;
        private String email;
        private String senhaHash;
        private String algoritmo = "SHA-256";
        private final List<Instant> falhas = new ArrayList<>();
        private Instant bloqueadoAte;
        public Usuario(Hasher hasher, Clock clock) { this.hasher = Objects.requireNonNull(hasher); this.clock = Objects.requireNonNull(clock); }
        public void setNome(String nome) { if (nome == null || !NOME.matcher(nome).matches()) throw new IllegalArgumentException("Nome inválido"); this.nome = nome; }
        public void setEmail(String email) { if (email == null || !EMAIL.matcher(email).matches()) throw new IllegalArgumentException("E-mail inválido"); this.email = email; }
        public String getNome() { return nome; }
        public String getEmail() { return email; }
        public void setSenha(String senha) { setSenha(senha, algoritmo); }
        public void setSenha(String senha, String algoritmo) {
            if (senha == null || senha.isBlank()) throw new IllegalArgumentException("Senha obrigatória");
            senhaHash = hasher.hash(senha, algoritmo);
            this.algoritmo = algoritmo;
        }
        public boolean autenticar(String senha) { return autenticar(senha, algoritmo); }
        public boolean autenticar(String senha, String algoritmo) {
            Instant agora = clock.instant();
            if (bloqueadoAte != null && agora.isBefore(bloqueadoAte)) throw new ExceededAttemptsException();
            if (bloqueadoAte != null) { bloqueadoAte = null; falhas.clear(); }
            if (email == null || senhaHash == null) throw new IllegalStateException("Usuário não configurado");
            String tentativa;
            try { tentativa = hasher.hash(Objects.requireNonNull(senha), algoritmo); }
            catch (IllegalArgumentException ex) { throw ex; }
            if (tentativa.equals(senhaHash)) { falhas.clear(); return true; }
            falhas.removeIf(t -> t.isBefore(agora.minusSeconds(30)));
            falhas.add(agora);
            if (falhas.size() >= 4) { bloqueadoAte = agora.plusSeconds(60); throw new ExceededAttemptsException(); }
            return false;
        }
        public boolean autenticarComAlgoritmo(String senha, String algoritmo) {
            String antigo = this.algoritmo;
            this.algoritmo = algoritmo;
            try { return autenticar(senha, algoritmo); }
            finally { this.algoritmo = antigo; }
        }
    }

    public enum AlgoritmoHash { SHA_256("SHA-256"), SHA_1("SHA-1"), MD5("MD5");
        private final String nome; AlgoritmoHash(String nome) { this.nome = nome; } public String nome() { return nome; }
    }

    public static String fizzBuzz(int n) { return n % 15 == 0 ? "FizzBuzz" : n % 3 == 0 ? "Fizz" : n % 5 == 0 ? "Buzz" : Integer.toString(n); }
    public enum Jogada { PEDRA, PAPEL, TESOURA }
    public static String vencedor(Jogada a, Jogada b) {
        if (a == b) return "EMPATE";
        return switch (a) {
            case PEDRA -> b == Jogada.TESOURA ? "A" : "B";
            case PAPEL -> b == Jogada.PEDRA ? "A" : "B";
            case TESOURA -> b == Jogada.PAPEL ? "A" : "B";
        };
    }
    public static String relogioBerlim(int hora, int minuto, int segundo) {
        if (hora < 0 || hora > 23 || minuto < 0 || minuto > 59 || segundo < 0 || segundo > 59) throw new IllegalArgumentException("Horário inválido");
        String cimaHoras = "R".repeat(hora / 5) + "O".repeat(4 - hora / 5);
        String baixoHoras = "R".repeat(hora % 5) + "O".repeat(4 - hora % 5);
        StringBuilder cinco = new StringBuilder();
        for (int i = 1; i <= 11; i++) cinco.append(i <= minuto / 5 ? (i % 3 == 0 ? 'R' : 'Y') : 'O');
        String um = "Y".repeat(minuto % 5) + "O".repeat(4 - minuto % 5);
        return (segundo % 2 == 0 ? "Y" : "O") + "\n" + cimaHoras + "\n" + baixoHoras + "\n" + cinco + "\n" + um;
    }

    public static final class ConversorRomanos {
        private static final int[] VALORES = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
        private static final String[] SIMBOLOS = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        public String paraRomano(int numero) {
            if (numero < 1 || numero > 3999) throw new IllegalArgumentException("Valor deve estar entre 1 e 3999");
            StringBuilder r = new StringBuilder();
            for (int i = 0; i < VALORES.length; i++) while (numero >= VALORES[i]) { r.append(SIMBOLOS[i]); numero -= VALORES[i]; }
            return r.toString();
        }
        public int paraArabico(String romano) {
            if (romano == null || romano.isBlank()) throw new IllegalArgumentException("Romano vazio");
            int total = 0, i = 0;
            while (i < romano.length()) {
                boolean achou = false;
                for (int j = 0; j < SIMBOLOS.length; j++) if (romano.startsWith(SIMBOLOS[j], i)) { total += VALORES[j]; i += SIMBOLOS[j].length(); achou = true; break; }
                if (!achou) throw new IllegalArgumentException("Símbolo romano inválido");
            }
            if (total < 1 || total > 3999 || !paraRomano(total).equals(romano)) throw new IllegalArgumentException("Representação romana não canônica");
            return total;
        }
    }

    public static final class ConversorUnidades {
        private static final Map<String, Double> COMPRIMENTO = Map.of("m",1d,"km",1000d,"cm",.01d,"mi",1609.344,"in",.0254);
        private static final Map<String, Double> PESO = Map.of("g",.001,"kg",1d,"lb",.45359237,"oz",.028349523125);
        public double converter(double valor, String origem, String destino, String categoria) {
            if (categoria.equals("comprimento")) return converterLinear(valor, origem, destino, COMPRIMENTO);
            if (categoria.equals("peso")) return converterLinear(valor, origem, destino, PESO);
            if (categoria.equals("temperatura")) return converterTemperatura(valor, origem, destino);
            throw new IllegalArgumentException("Categoria incompatível");
        }
        private double converterLinear(double valor, String origem, String destino, Map<String, Double> fatores) {
            if (!fatores.containsKey(origem) || !fatores.containsKey(destino)) throw new IllegalArgumentException("Unidade desconhecida");
            return valor * fatores.get(origem) / fatores.get(destino);
        }
        private double converterTemperatura(double v, String o, String d) {
            double c = switch (o) { case "C" -> v; case "F" -> (v - 32) * 5 / 9; case "K" -> v - 273.15; default -> throw new IllegalArgumentException("Unidade desconhecida"); };
            return switch (d) { case "C" -> c; case "F" -> c * 9 / 5 + 32; case "K" -> c + 273.15; default -> throw new IllegalArgumentException("Unidade desconhecida"); };
        }
    }

    public static final class ValidadorSenha {
        public boolean valida(String s) {
            return s != null && s.length() >= 8 && s.chars().anyMatch(Character::isUpperCase)
                    && s.chars().anyMatch(Character::isLowerCase) && s.chars().anyMatch(Character::isDigit)
                    && s.chars().anyMatch(c -> !Character.isLetterOrDigit(c) && !Character.isWhitespace(c))
                    && s.chars().noneMatch(Character::isWhitespace);
        }
    }

    public static final class ConversorMoeda {
        private final Map<String, Double> paraUsd;
        public ConversorMoeda(Map<String, Double> paraUsd) { this.paraUsd = Map.copyOf(paraUsd); }
        public double converter(double valor, String origem, String destino) {
            Double o = paraUsd.get(origem), d = paraUsd.get(destino);
            if (o == null || d == null || o <= 0 || d <= 0) throw new IllegalArgumentException("Moeda/taxa desconhecida");
            return valor * o / d;
        }
        public static String nomeMoeda(String codigo) { return Currency.getInstance(codigo).getDisplayName(new Locale("pt", "BR")); }
    }

    public static final class JogoDaVelha {
        private final char[] casas = new char[9];
        private char vez = 'X';
        private char vencedor = ' ';
        private boolean empate;
        public char vez() { return vez; }
        public char vencedor() { return vencedor; }
        public boolean empate() { return empate; }
        public void jogar(int linha, int coluna) {
            if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2) throw new IllegalArgumentException("Posição fora do tabuleiro");
            int i = linha * 3 + coluna;
            if (casas[i] != 0 || vencedor != ' ' || empate) throw new IllegalArgumentException("Jogada inválida");
            casas[i] = vez;
            char atual = vez;
            if (ganhou(atual)) vencedor = atual;
            else if (Arrays.stream(toIntArray(casas)).noneMatch(x -> x == 0)) empate = true;
            else vez = vez == 'X' ? 'O' : 'X';
        }
        private boolean ganhou(char c) {
            int[][] linhas={{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
            for (int[] l : linhas) if (casas[l[0]]==c && casas[l[1]]==c && casas[l[2]]==c) return true;
            return false;
        }
        private static int[] toIntArray(char[] c) { int[] r=new int[c.length]; for(int i=0;i<c.length;i++) r[i]=c[i]; return r; }
    }

    public static final class Voo {
        private final String codigo;
        private final int limite;
        private final Set<String> passageiros = new HashSet<>();
        public Voo(String codigo, int limite) { if (limite <= 0) throw new IllegalArgumentException("Limite inválido"); this.codigo=codigo; this.limite=limite; }
        public void adicionar(String passageiro) {
            if (passageiro == null || passageiro.isBlank()) throw new IllegalArgumentException("Passageiro inválido");
            if (passageiros.contains(passageiro)) throw new IllegalArgumentException("Passageiro duplicado");
            if (passageiros.size() >= limite) throw new IllegalStateException("Voo lotado");
            passageiros.add(passageiro);
        }
        public int ocupacao() { return passageiros.size(); }
        public String codigo() { return codigo; }
        public boolean contem(String nome) { return passageiros.contains(nome); }
    }

    public interface Caller { int proximo(); }
    public interface Cartao { boolean marcar(int numero); boolean vencedor(); }
    public interface Anunciador { void anunciar(List<Cartao> vencedores); }
    public static final class CartaoBingo implements Cartao {
        private final Set<Integer> numeros;
        private final Set<Integer> marcados = new HashSet<>();
        public CartaoBingo(Set<Integer> numeros) { this.numeros=Set.copyOf(numeros); }
        public boolean marcar(int n) { if (!numeros.contains(n)) return false; marcados.add(n); return true; }
        public boolean vencedor() { return marcados.containsAll(numeros); }
    }
    public static final class Bingo {
        private final Caller caller;
        private final List<Cartao> cartoes;
        private final Anunciador anunciador;
        public Bingo(Caller caller, List<Cartao> cartoes, Anunciador anunciador) { this.caller=caller; this.cartoes=List.copyOf(cartoes); this.anunciador=anunciador; }
        public List<Cartao> rodada() {
            int n=caller.proximo();
            cartoes.forEach(c -> c.marcar(n));
            List<Cartao> vencedores=cartoes.stream().filter(Cartao::vencedor).toList();
            if(!vencedores.isEmpty()) anunciador.anunciar(vencedores);
            return vencedores;
        }
    }

    public static double checkout(List<String> itens, Map<String, Double> precos, int unidadesOferta, String produtoOferta, double precoOferta) {
        Map<String,Integer> contagem=new HashMap<>(); itens.forEach(i -> contagem.merge(i,1,Integer::sum));
        double total=0;
        for(var e:contagem.entrySet()) {
            if(!precos.containsKey(e.getKey())) throw new IllegalArgumentException("Produto desconhecido");
            int n=e.getValue();
            if(e.getKey().equals(produtoOferta) && unidadesOferta>0) total+=(n/unidadesOferta)*precoOferta+(n%unidadesOferta)*precos.get(e.getKey());
            else total+=n*precos.get(e.getKey());
        }
        return total;
    }
}
