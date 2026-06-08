public class Main {

    public static void main(String[] args) {

        try {

            AnalizadorPreferencias modelo =
                    new AnalizadorPreferencias();

            modelo.entrenarModelo(
                    "data/usuarios.arff"
            );

            String resultado =
                    modelo.predecirSegmento(
                            28,
                            15,
                            4.5,
                            90
                    );

            System.out.println(
                    "Segmento: " + resultado
            );

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}