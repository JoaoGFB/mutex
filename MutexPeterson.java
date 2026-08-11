public class MutexPeterson {
    private volatile boolean interessado0 = false;
    private volatile boolean interessado1 = false;
    private volatile int vez;
    private int contador = 0;
    public void bloquear(int id) {
        int outro = 1 - id;
        if (id == 0)
            interessado0 = true;
        else
            interessado1 = true;
        vez = outro;
        while (estaInteressado(outro) && vez == outro) {}//espera ocupada
    }
    public void desbloquear(int id) {
        if (id == 0)
            interessado0 = false;
        else
            interessado1 = false;
    }
    private boolean estaInteressado(int id) {
        if (id == 0)
            return interessado0;
        return interessado1;
    }
    public void incrementarContador() {
        contador++;
    }
    public int getContador() {
        return contador;
    }
    /*
    algumas execuções não apresentavam a saída completa das threads
    isso envolve o java e como alterações em uma thread são observadas por outras threads
    por isso foi corrigido na versão acima

    private boolean[] interessado = new boolean[2];
    private int vez;
    private int contador = 0;
    public void bloquear(int id) {
        int outro = 1-id;
        interessado[id] = true;
        vez = outro;
        while(interessado[outro] && vez == outro) {}//"sem efeito" na verdade é uma espera ocupada
    }
    public void desbloquear(int id) {
        interessado[id] = false;
    }
    public void incrrementarContador() {
        contador++;
    }
    public int getContador() {
        return contador;
    }
     */
}
