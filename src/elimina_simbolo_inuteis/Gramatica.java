package elimina_simbolo_inuteis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Gramatica {
    private Set<String> vn;
    private Set<String> vt;
    private List<Regra> regras;
    private final String simboloInicial;

    public Gramatica(Set<String> vn, Set<String> vt, List<Regra> regras, String simboloInicial) {
        this.vn = new LinkedHashSet<>(vn);
        this.vt = new LinkedHashSet<>(vt);
        this.regras = new ArrayList<>(regras);
        this.simboloInicial = simboloInicial.trim();
    }

    public String analisar() {
        StringBuilder saida = new StringBuilder();

        saida.append("=== GRAMATICA ORIGINAL ===\n");
        saida.append(formatarGramatica());
        saida.append("\n");

        eliminarInferteis(saida);
        eliminarInalcancaveis(saida);

        saida.append("\n=== GRAMATICA SIMPLIFICADA ===\n");
        saida.append(formatarGramatica());
        return saida.toString();
    }

    private void eliminarInferteis(StringBuilder saida) {
        saida.append("\n=== ETAPA 1: ELIMINACAO DE SIMBOLOS INFERTEIS ===\n");
        Set<String> ferteis = new LinkedHashSet<>();
        boolean mudou;
        int iteracao = 1;

        do {
            mudou = false;
            Set<String> encontradosNestaIteracao = new LinkedHashSet<>();

            for (Regra regra : regras) {
                String nt = regra.getNaoTerminal();
                if (ferteis.contains(nt)) {
                    continue;
                }

                for (List<String> alternativa : regra.getAlternativas()) {
                    if (alternativaEhFertil(alternativa, ferteis)) {
                        ferteis.add(nt);
                        encontradosNestaIteracao.add(nt);
                        mudou = true;
                        break;
                    }
                }
            }

            saida.append("Iteracao ").append(iteracao).append(":\n");
            saida.append("Novos ferteis: ").append(formatarConjunto(encontradosNestaIteracao)).append("\n");
            saida.append("Ferteis acumulados: ").append(formatarConjunto(ferteis)).append("\n\n");
            iteracao++;
        } while (mudou);

        Set<String> infertis = new LinkedHashSet<>(vn);
        infertis.removeAll(ferteis);
        saida.append("Simbolos inferteis removidos: ").append(formatarConjunto(infertis)).append("\n");

        List<String> producoesRemovidas = new ArrayList<>();
        List<Regra> novasRegras = new ArrayList<>();

        for (Regra regra : regras) {
            if (!ferteis.contains(regra.getNaoTerminal())) {
                for (List<String> alternativa : regra.getAlternativas()) {
                    producoesRemovidas.add(regra.getNaoTerminal() + " -> " + Regra.formatarAlternativa(alternativa));
                }
                continue;
            }

            List<List<String>> alternativasValidas = new ArrayList<>();
            for (List<String> alternativa : regra.getAlternativas()) {
                if (alternativaEhFertil(alternativa, ferteis)) {
                    alternativasValidas.add(alternativa);
                } else {
                    producoesRemovidas.add(regra.getNaoTerminal() + " -> " + Regra.formatarAlternativa(alternativa));
                }
            }

            if (!alternativasValidas.isEmpty()) {
                novasRegras.add(new Regra(regra.getNaoTerminal(), alternativasValidas));
            }
        }

        vn.retainAll(ferteis);
        regras = novasRegras;
        recalcularTerminais();

        saida.append("Producoes removidas nesta etapa:\n");
        anexarListaOuVazio(saida, producoesRemovidas);
        saida.append("\nGramatica apos remover inferteis:\n");
        saida.append(formatarGramatica()).append("\n");
    }

    private void eliminarInalcancaveis(StringBuilder saida) {
        saida.append("\n=== ETAPA 2: ELIMINACAO DE SIMBOLOS INALCANCAVEIS ===\n");
        Set<String> vnAlcancaveis = new LinkedHashSet<>();
        Set<String> vtAlcancaveis = new LinkedHashSet<>();
        vnAlcancaveis.add(simboloInicial);

        boolean mudou;
        int iteracao = 1;
        do {
            mudou = false;
            Set<String> novosVN = new LinkedHashSet<>();
            Set<String> novosVT = new LinkedHashSet<>();

            for (Regra regra : regras) {
                if (!vnAlcancaveis.contains(regra.getNaoTerminal())) {
                    continue;
                }

                for (List<String> alternativa : regra.getAlternativas()) {
                    for (String simbolo : alternativa) {
                        if (simbolo.equals("ε")) {
                            continue;
                        }
                        if (vn.contains(simbolo) && !vnAlcancaveis.contains(simbolo)) {
                            vnAlcancaveis.add(simbolo);
                            novosVN.add(simbolo);
                            mudou = true;
                        } else if (vt.contains(simbolo) && !vtAlcancaveis.contains(simbolo)) {
                            vtAlcancaveis.add(simbolo);
                            novosVT.add(simbolo);
                            mudou = true;
                        }
                    }
                }
            }

            saida.append("Iteracao ").append(iteracao).append(":\n");
            saida.append("Novos nao-terminais alcancaveis: ").append(formatarConjunto(novosVN)).append("\n");
            saida.append("Novos terminais alcancaveis: ").append(formatarConjunto(novosVT)).append("\n");
            saida.append("VN alcancaveis acumulados: ").append(formatarConjunto(vnAlcancaveis)).append("\n");
            saida.append("VT alcancaveis acumulados: ").append(formatarConjunto(vtAlcancaveis)).append("\n\n");
            iteracao++;
        } while (mudou);

        Set<String> vnInalcancaveis = new LinkedHashSet<>(vn);
        vnInalcancaveis.removeAll(vnAlcancaveis);

        saida.append("Simbolos inalcancaveis removidos: ").append(formatarConjunto(vnInalcancaveis)).append("\n");

        List<String> producoesRemovidas = new ArrayList<>();
        List<Regra> novasRegras = new ArrayList<>();

        for (Regra regra : regras) {
            if (vnAlcancaveis.contains(regra.getNaoTerminal())) {
                novasRegras.add(regra);
            } else {
                for (List<String> alternativa : regra.getAlternativas()) {
                    producoesRemovidas.add(regra.getNaoTerminal() + " -> " + Regra.formatarAlternativa(alternativa));
                }
            }
        }

        vn.retainAll(vnAlcancaveis);
        regras = novasRegras;
        recalcularTerminais();

        saida.append("Producoes removidas nesta etapa:\n");
        anexarListaOuVazio(saida, producoesRemovidas);
    }

    private boolean alternativaEhFertil(List<String> alternativa, Set<String> ferteis) {
        if (alternativa.isEmpty()) {
            return true;
        }
        if (alternativa.size() == 1 && alternativa.get(0).equals("ε")) {
            return true;
        }
        for (String simbolo : alternativa) {
            if (simbolo.equals("ε")) {
                continue;
            }
            if (!vt.contains(simbolo) && !ferteis.contains(simbolo)) {
                return false;
            }
        }
        return true;
    }

    private void recalcularTerminais() {
        Set<String> novosTerminais = new LinkedHashSet<>();
        for (Regra regra : regras) {
            for (List<String> alternativa : regra.getAlternativas()) {
                for (String simbolo : alternativa) {
                    if (!simbolo.equals("ε") && !vn.contains(simbolo)) {
                        novosTerminais.add(simbolo);
                    }
                }
            }
        }
        vt = novosTerminais;
    }

    public String formatarGramatica() {
        StringBuilder sb = new StringBuilder();
        sb.append("Simbolo inicial = ").append(simboloInicial).append("\n");
        sb.append("VN = ").append(formatarConjunto(vn)).append("\n");
        sb.append("VT = ").append(formatarConjunto(vt)).append("\n");
        sb.append("Producoes:\n");
        if (regras.isEmpty()) {
            sb.append("[nenhuma producao]\n");
        } else {
            for (Regra regra : regras) {
                sb.append(regra.formatar()).append("\n");
            }
        }
        return sb.toString();
    }

    private static void anexarListaOuVazio(StringBuilder saida, List<String> itens) {
        if (itens.isEmpty()) {
            saida.append("[nenhuma producao removida]\n");
            return;
        }
        for (String item : itens) {
            saida.append("- ").append(item).append("\n");
        }
    }

    private static String formatarConjunto(Set<String> conjunto) {
        if (conjunto.isEmpty()) {
            return "{}";
        }
        TreeSet<String> ordenado = new TreeSet<>(conjunto);
        return "{" + String.join(", ", ordenado) + "}";
    }

    public static Gramatica parse(String entrada) {
        if (entrada == null || entrada.trim().isEmpty()) {
            throw new IllegalArgumentException("Digite o simbolo inicial e as producões da gramatica.");
        }

        String[] linhas = entrada.split("\\R");
        String simboloInicial = null;
        List<String> linhasProducao = new ArrayList<>();

        for (String linhaBruta : linhas) {
            String linha = linhaBruta.trim();
            if (linha.isEmpty() || linha.equalsIgnoreCase("Producoes") || linha.equalsIgnoreCase("Producoes")) {
                continue;
            }

            String linhaMinuscula = linha.toLowerCase();
            if (linhaMinuscula.contains("inicial") && linha.contains("=")) {
                String[] partes = linha.split("=", 2);
                if (partes.length == 2) {
                    simboloInicial = partes[1].trim();
                }
            } else if (linha.contains("->")) {
                linhasProducao.add(linha);
            } else if (simboloInicial == null && !linha.contains("->")) {
                simboloInicial = linha;
            }
        }

        if (simboloInicial == null || simboloInicial.isEmpty()) {
            throw new IllegalArgumentException("O simbolo inicial nao foi informado.");
        }
        if (linhasProducao.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma producao foi informada. Use o formato: S -> A B | c");
        }

        Set<String> vn = new LinkedHashSet<>();
        for (String linha : linhasProducao) {
            String[] partes = linha.split("->", 2);
            if (partes.length != 2 || partes[0].trim().isEmpty()) {
                throw new IllegalArgumentException("Producao invalida: " + linha);
            }
            vn.add(partes[0].trim());
        }
        vn.add(simboloInicial);

        List<Regra> regras = new ArrayList<>();
        Set<String> vt = new LinkedHashSet<>();

        for (String linha : linhasProducao) {
            String[] partes = linha.split("->", 2);
            String esquerda = partes[0].trim();
            String direita = partes[1].trim();
            String[] alternativasTexto = direita.split("\\|");
            List<List<String>> alternativas = new ArrayList<>();

            for (String alternativaTexto : alternativasTexto) {
                List<String> simbolos = tokenizarAlternativa(alternativaTexto.trim(), vn);
                alternativas.add(simbolos);
                for (String simbolo : simbolos) {
                    if (!simbolo.equals("ε") && !vn.contains(simbolo)) {
                        vt.add(simbolo);
                    }
                }
            }
            regras.add(new Regra(esquerda, alternativas));
        }

        return new Gramatica(vn, vt, regras, simboloInicial);
    }

    private static List<String> tokenizarAlternativa(String texto, Set<String> vn) {
        if (texto == null || texto.trim().isEmpty() || texto.trim().equals("ε")) {
            return Collections.singletonList("ε");
        }

        String limpo = texto.trim();
        List<String> tokens = new ArrayList<>();

        if (limpo.contains(" ")) {
            for (String parte : limpo.split("\\s+")) {
                if (!parte.isEmpty()) {
                    tokens.add(parte);
                }
            }
            return tokens;
        }

        int indice = 0;
        while (indice < limpo.length()) {
            String melhor = null;
            for (String naoTerminal : vn) {
                if (limpo.startsWith(naoTerminal, indice)) {
                    if (melhor == null || naoTerminal.length() > melhor.length()) {
                        melhor = naoTerminal;
                    }
                }
            }

            if (melhor != null) {
                tokens.add(melhor);
                indice += melhor.length();
            } else {
                tokens.add(String.valueOf(limpo.charAt(indice)));
                indice++;
            }
        }

        return tokens;
    }
}
