import java.util.ArrayList;
import java.util.List;

public class RecursivoArbol {

    public List<String> obtenerSubgeneros(NodoGenero nodo) {
        List<String> resultado = new ArrayList<>();

        resultado.add(nodo.getNombre());

        if (nodo.getHijos().isEmpty()) {
            return resultado;
        }

        for (NodoGenero hijo : nodo.getHijos()) {
            resultado.addAll(obtenerSubgeneros(hijo));
        }

        return resultado;
    }

    public PerfilUsuario construirPerfil(String usuarioId, int profundidad) {
        if (profundidad == 0) {
            return new PerfilUsuario(usuarioId);
        }

        PerfilUsuario base = construirPerfil(usuarioId, profundidad - 1);
        List<Interaccion> historial = obtenerHistorialNivel(usuarioId, profundidad);

        return base.enriquecerCon(historial);
    }

    private List<Interaccion> obtenerHistorialNivel(String usuarioId, int profundidad) {
        List<Interaccion> historial = new ArrayList<>();
        historial.add(new Interaccion("MOV_001", 4.5));
        historial.add(new Interaccion("MOV_002", 4.0));
        return historial;
    }
}

class NodoGenero {

    private String nombre;
    private List<NodoGenero> hijos;

    public NodoGenero(String nombre) {
        this.nombre = nombre;
        this.hijos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<NodoGenero> getHijos() {
        return hijos;
    }

    public void agregarHijo(NodoGenero hijo) {
        hijos.add(hijo);
    }
}

class PerfilUsuario {

    private String usuarioId;
    private List<Interaccion> historial;

    public PerfilUsuario(String usuarioId) {
        this.usuarioId = usuarioId;
        this.historial = new ArrayList<>();
    }

    public PerfilUsuario enriquecerCon(List<Interaccion> nuevasInteracciones) {
        historial.addAll(nuevasInteracciones);
        return this;
    }

    public String getUsuarioId() {
        return usuarioId;
    }
}

class Interaccion {

    private String peliculaId;
    private double calificacion;

    public Interaccion(String peliculaId, double calificacion) {
        this.peliculaId = peliculaId;
        this.calificacion = calificacion;
    }

    public String getPeliculaId() {
        return peliculaId;
    }

    public double getCalificacion() {
        return calificacion;
    }
}