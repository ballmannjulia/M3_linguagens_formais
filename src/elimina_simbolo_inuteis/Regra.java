package elimina_simbolo_inuteis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Regra {
    private final String naoTerminal;
    private final List<List<String>> alternativas;

    public Regra(String naoTerminal, List<List<String>> alternativas) {
        this.naoTerminal = naoTerminal.trim();
        this.alternativas = new ArrayList<>();
        for (List<String> alternativa : alternativas) {
            this.alternativas.add(new ArrayList<>(alternativa));
        }
    }

    public String getNaoTerminal() {
        return naoTerminal;
    }

    public List<List<String>> getAlternativas() {
        List<List<String>> copia = new ArrayList<>();
        for (List<String> alternativa : alternativas) {
            copia.add(Collections.unmodifiableList(alternativa));
        }
        return Collections.unmodifiableList(copia);
    }

    public boolean possuiAlternativas() {
        return !alternativas.isEmpty();
    }

    public String formatar() {
        List<String> partes = new ArrayList<>();
        for (List<String> alternativa : alternativas) {
            partes.add(formatarAlternativa(alternativa));
        }
        return naoTerminal + " -> " + String.join(" | ", partes);
    }

    public static String formatarAlternativa(List<String> alternativa) {
        if (alternativa.isEmpty()) {
            return "ε";
        }
        if (alternativa.size() == 1 && alternativa.get(0).equals("ε")) {
            return "ε";
        }
        return String.join(" ", alternativa);
    }

    @Override
    public String toString() {
        return formatar();
    }
}
