import java.util.ArrayList;
import java.util.List;

public class RecomendadorContenido {

    public double similitudCoseno(double[] v1, double[] v2) {
        double dotProduct = 0;
        double normA = 0;
        double normB = 0;

        for (int i = 0; i < v1.length; i++) {
            dotProduct += v1[i] * v2[i];
            normA += Math.pow(v1[i], 2);
            normB += Math.pow(v2[i], 2);
        }

        if (normA == 0 || normB == 0) {
            return 0;
        }

        return dotProduct / (Math.sqrt(normA) * Math.sqrt(normB));
    }

    public List<String> obtenerPeliculasSimilares(String peliculaId, int topN) {
        List<String> peliculas = new ArrayList<>();

        peliculas.add("Inception");
        peliculas.add("Interstellar");
        peliculas.add("Matrix");
        peliculas.add("Avatar");

        return peliculas.subList(0, Math.min(topN, peliculas.size()));
    }
}