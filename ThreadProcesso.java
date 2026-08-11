public class ThreadProcesso extends Thread{
    private int id;
    private MutexPeterson mutex;
    public ThreadProcesso (int id, MutexPeterson mutex) {
        this.id = id;
        this.mutex = mutex;
    }
    public void run() {
        System.out.println("thread "+this.id+" iniciou");
        for (int i = 0; i < 5; i++) {
            mutex.bloquear(id);
            mutex.incrementarContador();
            System.out.println("Thread "+this.id+" entrou na região crítica Contador = "+mutex.getContador());
            try{
                Thread.sleep(100);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            System.out.println("Thread "+this.id+" sair da região crítica");
            mutex.desbloquear(id);
        }
    }
}
