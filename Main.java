public class Main {
    public static void main(String[] args) {
        MutexPeterson mutex = new MutexPeterson();

        ThreadProcesso processo0 = new ThreadProcesso(0, mutex);
        ThreadProcesso processo1 = new ThreadProcesso(1, mutex);

        processo0.start();
        processo1.start();
        System.out.println("As duas threads foram iniciadas");
    }
}
