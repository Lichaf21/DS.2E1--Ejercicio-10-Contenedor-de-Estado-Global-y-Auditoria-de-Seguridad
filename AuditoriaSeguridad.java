import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public enum AuditoriaSeguridad {
    INSTANCIA;
    private final List<EventoAuditoria> traza = new ArrayList<>();
    private Instant ultimaMarca;

    public synchronized EventoAuditoria registrar(String sesion, String operador, String accion) {
        if (sesion == null || sesion.isBlank() || operador == null || operador.isBlank()
                || accion == null || accion.isBlank())
            throw new IllegalArgumentException("Sesión, operador y acción son obligatorios");
        Instant ahora = Instant.now();
        if (ultimaMarca != null && !ahora.isAfter(ultimaMarca)) ahora = ultimaMarca.plusNanos(1);
        EventoAuditoria evento = new EventoAuditoria(traza.size() + 1L, ahora, sesion, operador, accion);
        traza.add(evento);
        ultimaMarca = ahora;
        return evento;
    }
    public synchronized int cantidadRegistros() { return traza.size(); }
    public synchronized List<EventoAuditoria> consultarTraza() { return List.copyOf(traza); }
}
