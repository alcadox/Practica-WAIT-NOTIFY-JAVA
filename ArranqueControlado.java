public class ArranqueControlado {

    public static void main(String[] args) {

        Control control = new Control();

        // crear y lanzar 5 hilos trabajadores
        for (int i = 1; i <= 5; i++) {
            new Thread(new Trabajador(control), "Trabajador - " + i).start();
        }

        // el hilo principal espera 2 segundos
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // da la orden de arranque
        System.out.println("MAIN: señal de inicio para todos.");
        control.arrancarTodos();
    }
}
