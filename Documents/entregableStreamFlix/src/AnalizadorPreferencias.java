import weka.classifiers.lazy.IBk;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class AnalizadorPreferencias {

    private IBk knnModelo;
    private Instances datosEntrenamiento;

    public void entrenarModelo(String rutaArff) throws Exception {
        datosEntrenamiento = DataSource.read(rutaArff);
        datosEntrenamiento.setClassIndex(datosEntrenamiento.numAttributes() - 1);

        knnModelo = new IBk();
        knnModelo.setKNN(5);
        knnModelo.buildClassifier(datosEntrenamiento);

        System.out.println("Modelo KNN entrenado correctamente.");
    }

    public String predecirSegmento(
            double edad,
            double horasSem,
            double calificacionMedia,
            double pctCompletado) throws Exception {

        Instance usuario = new DenseInstance(datosEntrenamiento.numAttributes());

        usuario.setValue(0, edad);
        usuario.setValue(1, horasSem);
        usuario.setValue(2, calificacionMedia);
        usuario.setValue(3, pctCompletado);

        usuario.setDataset(datosEntrenamiento);

        double idx = knnModelo.classifyInstance(usuario);

        return datosEntrenamiento.classAttribute().value((int) idx);
    }
}