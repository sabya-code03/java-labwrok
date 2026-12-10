import mypack.Balance;

public class AccountBalance {
    public static void main(String[] args) {
        Balance current[] = new Balance[2];
        current[0] = new Balance("K. J. Lindsay", 123.23);
        current[1] = new Balance("Will Tell", 157.02);
        for (int i = 0; i < 2; i++) {
            current[i].show();
        }
    }
}