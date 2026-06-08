import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import weka.classifiers.lazy.IBk;
import weka.core.Instance;
import weka.core.Instances;

public class RecomendadorColaborativo {

    private IBk knnColaborativo;
    private Instances matrizUsuarioPelicula;

    public RecomendadorColaborativo() {
        knnColaborativo = new IBk();
    }

    public List<String> obtenerVecinosCercanos(String usuarioId, int k) {
        List<String> vecinos = new ArrayList<>();

        vecinos.add("USR_002");
        vecinos.add("USR_005");
        vecinos.add("USR_010");

        return vecinos;
    }

    public List<String> recomendarPeliculas(String usuarioId, int topN) {
        List<String> vecinos = obtenerVecinosCercanos(usuarioId, 10);
        Map<String, Double> puntuaciones = new HashMap<>();

        for (String vecino : vecinos) {
            List<String> pelisVecino = obtenerPeliculasVistas(vecino);

            for (String peli : pelisVecino) {
                if (!haVisto(usuarioId, peli)) {
                    puntuaciones.merge(
                            peli,
                            getCalificacion(vecino, peli),
                            Double::sum
                    );
                }
            }
        }

        return ordenarPorPuntuacion(puntuaciones, topN);
    }

    private List<String> obtenerPeliculasVistas(String usuarioId) {
        List<String> peliculas = new ArrayList<>();

        peliculas.add("Inception");
        peliculas.add("Interstellar");
        peliculas.add("Matrix");
        peliculas.add("Avatar");

        return peliculas;
    }

    private boolean haVisto(String usuarioId, String pelicula) {
        return false;
    }

    private double getCalificacion(String usuarioId, String pelicula) {
        return 4.5;
    }

    private List<String> ordenarPorPuntuacion(Map<String, Double> puntuaciones, int topN) {
        return puntuaciones.entrySet()
                .stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .limit(topN)
                .map(Map.Entry::getKey)
                .toList();
    }
}