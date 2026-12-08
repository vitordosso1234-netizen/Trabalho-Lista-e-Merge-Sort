import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Merge Sort genérico: serve para qualquer tipo de lista.
 * Não altera a lista original.
 * Elementos "iguais" ficam na ordem em que estavam.
 * Complexidade: O(n log n) em todos os casos.
 */
public class MergeSort {

    public static <T> List<T> ordenar(List<T> lista, Comparator<? super T> comparador) {
        if (lista.size() <= 1) {
            return new ArrayList<>(lista);
        }

        int meio = lista.size() / 2;
        List<T> esquerda = ordenar(lista.subList(0, meio), comparador);
        List<T> direita = ordenar(lista.subList(meio, lista.size()), comparador);

        return merge(esquerda, direita, comparador);
    }

    private static <T> List<T> merge(List<T> esquerda, List<T> direita, Comparator<? super T> comparador) {
        List<T> resultado = new ArrayList<>(esquerda.size() + direita.size());
        int i = 0, j = 0;

        while (i < esquerda.size() && j < direita.size()) {
            if (comparador.compare(esquerda.get(i), direita.get(j)) <= 0) {
                resultado.add(esquerda.get(i++));
            } else {
                resultado.add(direita.get(j++));
            }
        }
        while (i < esquerda.size()) {
            resultado.add(esquerda.get(i++));
        }
        while (j < direita.size()) {
            resultado.add(direita.get(j++));
        }
        return resultado;
    }
}
