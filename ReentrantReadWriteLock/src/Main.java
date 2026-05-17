public class Main {
    public static void main(String[] args) {
        // Initialize the account with a balance of 1000
        BankAccountWithLock account = new BankAccountWithLock(1000.0);

        // Create a Reader task
        Runnable readTask = () -> {
            for (int i = 0; i < 3; i++) {
                account.getBalance();
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        };

        // Create a Depositor task
        Runnable depositTask = () -> {
            for (int i = 0; i < 2; i++) {
                account.deposit(200.0);
                try { Thread.sleep(150); } catch (InterruptedException e) {}
            }
        };

        // Create a Withdrawer task
        Runnable withdrawTask = () -> {
            for (int i = 0; i < 2; i++) {
                account.withdraw(300.0);
                try { Thread.sleep(200); } catch (InterruptedException e) {}
            }
        };

        // I make 2 different readers, to test if the ReetrantReadWriteLock logic works
        Thread reader1 = new Thread(readTask, "Reader-1");
        Thread reader2 = new Thread(readTask, "Reader-2");
        Thread depositor = new Thread(depositTask, "Depositor-1");
        Thread withdrawer = new Thread(withdrawTask, "Withdrawer-1");

        // Start threads
        reader1.start();
        reader2.start();
        depositor.start();
        withdrawer.start();
    }
}