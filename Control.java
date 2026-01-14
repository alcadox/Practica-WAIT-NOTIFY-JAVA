class Control {

    private boolean arrancar = false;

    public synchronized void esperarOrden() {
        while (!arrancar) {
            try {
                System.out.println(Thread.currentThread().getName() + " esperando inicio...");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void arrancarTodos() {
        arrancar = true;
        notifyAll();
    }
}
