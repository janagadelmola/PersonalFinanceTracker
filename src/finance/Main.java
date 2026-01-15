package PersonalFinanceTracker.src.finance;
import PersonalFinanceTracker.src.finance.service.FinanceManager;
import PersonalFinanceTracker.src.finance.util.Menu;
public class Main {
    public static void main(String[] args) {
        FinanceManager manager = new FinanceManager();
        Menu menu = new Menu(manager);
        menu.start();
    }
}
