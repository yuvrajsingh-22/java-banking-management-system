import banking.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
public class PortfolioSmokeTest {
    static int passed=0;
    static void check(boolean b, String label) {
        if(!b) throw new AssertionError(label);
        System.out.println("PASS: "+label); passed++;
    }
    static boolean rejected(Runnable r) {
        try { r.run(); return false; } catch(IllegalArgumentException e){ return true; }
    }
    public static void main(String[] args) throws Exception {
        BankSystem bank = new BankSystem();
        BankAccount a = bank.createAccount("Example Person","City","5550100","example@example.com",500);
        BankAccount b = bank.createAccount("Example Two","City","5550101","two@example.com",0);
        check(a.getAccountNumber()==10001 && b.getAccountNumber()==10002,"Sequential unique account numbers");
        check(bank.findAccount(10001)==a && bank.findAccount(999)==null,"Account lookup and missing account");
        a.deposit(200); check(a.getBalance()==700,"Deposit");
        a.withdraw(100); check(a.getBalance()==600,"Withdrawal");
        check(rejected(()->a.withdraw(1000)) && a.getBalance()==600,"Insufficient balance rejected");
        check(rejected(()->a.deposit(0)) && rejected(()->a.deposit(-1)) && rejected(()->a.withdraw(0)) && rejected(()->a.withdraw(-1)),"Nonpositive transactions rejected");
        check(rejected(()->bank.createAccount("Invalid","","","",-1)),"Negative opening balance rejected");
        check(bank.closeAccount(b.getAccountNumber()) && !bank.closeAccount(b.getAccountNumber()) && bank.getAccounts().size()==1,"Account closure and missing account");
        BankStorage.save(bank);
        BankSystem loaded=BankStorage.load();
        check(loaded.findAccount(10001).getBalance()==600 && loaded.findAccount(10002)==null,"Saved balance and account removal persist");
        check(loaded.createAccount("New","City","5550102","new@example.com",1).getAccountNumber()==10003,"Next account number persists");
        JTextArea result=new JTextArea();
        JTextField number=new JTextField("bad");
        FindAccountHandler find=new FindAccountHandler(bank,number,result);
        find.actionPerformed(null);
        check(result.getText().contains("valid account number"),"Search handler rejects nonnumeric account");
        number.setText("10001");find.actionPerformed(null);
        check(result.getText().contains("Example Person"),"Search handler displays account");
        JTextField amount=new JTextField("abc"); JLabel status=new JLabel();
        TransactionHandler tx=new TransactionHandler(bank,"Deposit Money",number,amount,status,null);
        tx.actionPerformed(null);
        check(status.getText().contains("valid amount") && a.getBalance()==600,"Transaction handler rejects nonnumeric amount");
        BankAccount edge=bank.createAccount("Edge","City","5550103","edge@example.com",100);
        edge.deposit(Double.NaN);
        System.out.println("KNOWN ISSUE: NaN deposit accepted: "+Double.isNaN(edge.getBalance()));
        BankAccount edge2=bank.createAccount("Edge","City","5550104","edge@example.com",Double.POSITIVE_INFINITY);
        System.out.println("KNOWN ISSUE: infinite initial balance accepted: "+Double.isInfinite(edge2.getBalance()));
        System.out.println("Total checks passed: "+passed);
    }
}
