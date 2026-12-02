import transactions.Account;
import report.transactionreport;
import report.child;

public class main {
   //  public static void main(String[] args) {
          Account a = new Account(101, 5000);
// 
//         a.deposit(2000);
//         a.withdraw(1000);
// 
//         transactionreport r =new transactionreport();
//         r.generateReport(a);
//     }


public static void main(String[] args) {

child obj = new child(101, 5000);
obj.generateReport();
obj.deposit(2000);
obj.withdraw(1000);
obj.generateReport();
}
}