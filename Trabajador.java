class Trabajador implements Runnable {

    private final Control control;

    public Trabajador(Control control) {
        this.control = control;
    }

    @Override
    public void run() {
        control.esperarOrden();
        System.out.println(Thread.currentThread().getName() + " recibe inicio y comienza.");
    }
}
