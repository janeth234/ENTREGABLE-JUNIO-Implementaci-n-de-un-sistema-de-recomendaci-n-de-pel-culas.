import java.util.Random;

import weka.classifiers.AbstractClassifier;
import weka.classifiers.Evaluation;
import weka.core.Instances;

public class ValidacionCruzada {

    public static void evaluar(AbstractClassifier modelo, Instances datos) throws Exception {

        Evaluation eval = new Evaluation(datos);

        eval.crossValidateModel(modelo, datos, 10, new Random(1));

        System.out.println("=== RESULTADOS VALIDACIÓN CRUZADA ===");
        System.out.println("Precisión: " + eval.pctCorrect() + "%");
        System.out.println("Kappa: " + eval.kappa());
        System.out.println("MAE: " + eval.meanAbsoluteError());
        System.out.println("RMSE: " + eval.rootMeanSquaredError());
        System.out.println("F-Measure: " + eval.weightedFMeasure());
        System.out.println(eval.toMatrixString("Matriz de Confusión:"));
    }
}