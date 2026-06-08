import weka.classifiers.trees.J48;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class ArbolDecisionRecomendador {

    private J48 arbol;
    private Instances datos;

    public void entrenar(String rutaArff) throws Exception {
        datos = DataSource.read(rutaArff);
        datos.setClassIndex(datos.numAttributes() - 1);

        arbol = new J48();
        arbol.setOptions(new String[]{"-C", "0.25", "-M", "2"});
        arbol.buildClassifier(datos);

        System.out.println(arbol);
    }

    public String clasificarUsuario(
            double edad,
            double horasSem,
            double calPromedio,
            double pctCompletado) throws Exception {

        Instance nuevo = new DenseInstance(datos.numAttributes());

        nuevo.setValue(0, edad);
        nuevo.setValue(1, horasSem);
        nuevo.setValue(2, calPromedio);
        nuevo.setValue(3, pctCompletado);

        nuevo.setDataset(datos);

        double idx = arbol.classifyInstance(nuevo);

        return datos.classAttribute().value((int) idx);
    }
}