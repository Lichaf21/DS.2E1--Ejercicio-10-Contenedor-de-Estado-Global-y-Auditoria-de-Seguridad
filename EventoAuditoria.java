import java.time.Instant;

public record EventoAuditoria(long secuencia, Instant fechaHora, String sesion, String operador, String accion) { }
