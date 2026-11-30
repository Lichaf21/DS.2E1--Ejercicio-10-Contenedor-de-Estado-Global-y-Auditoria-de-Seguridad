import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        AuditoriaSeguridad auditoria = AuditoriaSeguridad.INSTANCIA;
        List<Thread> operadores = new ArrayList<>();
        for (int hilo = 1; hilo <= 4; hilo++) {
            final int operador = hilo;
            Thread worker = new Thread(() -> {
                for (int accion = 1; accion <= 10; accion++)
                    auditoria.registrar("SES-" + operador, "operador-" + operador,
                            "Cambio de privilegio " + accion);
            });
            operadores.add(worker);
            worker.start();
        }
        for (Thread operador : operadores) operador.join();
        List<EventoAuditoria> traza = auditoria.consultarTraza();
        boolean ordenEstricto = true;
        for (int i = 1; i < traza.size(); i++) {
            EventoAuditoria anterior = traza.get(i - 1);
            EventoAuditoria actual = traza.get(i);
            ordenEstricto &= actual.secuencia() == anterior.secuencia() + 1
                    && actual.fechaHora().isAfter(anterior.fechaHora());
        }
        System.out.println("Traza inmutable de " + auditoria.cantidadRegistros() + " eventos");
        System.out.println("Secuencias y marcas cronológicas estrictas: " + ordenEstricto);
        System.out.println("Primer evento: " + traza.get(0));
        System.out.println("último evento: " + traza.get(traza.size() - 1));
    }
}
