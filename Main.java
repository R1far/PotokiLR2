public class Main {
    public static class ThreadExtends extends Thread{
        int id;
        int iteration;

        ThreadExtends(int id, int iteration){
            this.id = id;
            this.iteration = iteration;
        }

        @Override
        public void run(){
            System.out.println("Поток запущен: " + id + " (итерация " + iteration + ")");

            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                    System.out.println("Ошибка:" + id + " (итерация " + iteration + ")");
                Thread.currentThread().interrupt();
            }
                System.out.println("-Поток завершен: " + id + " (итерация " + iteration + ")");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[10];
        for(int i = 0; i < 10; i++){
            threads[i] = new ThreadExtends(i+1, i);
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }
        System.out.println("Все.");
    }
}