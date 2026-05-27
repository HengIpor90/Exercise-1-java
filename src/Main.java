import interfaces.EnterpriseAction;
import interfaces.impl.BankEnterprise;
import interfaces.impl.GlobalJobAgency;
import interfaces.impl.RetailCompany;
import interfaces.impl.TravelAgency;
import interfaces.impl.University;

public class Main {
    public static void main(String[] args) {
        System.out.println("============================<<Get data interfaces>>============================");
        
        EnterpriseAction retail = new RetailCompany();
        EnterpriseAction bank = new BankEnterprise();
        EnterpriseAction global = new GlobalJobAgency();
        EnterpriseAction tourist = new TravelAgency();
        EnterpriseAction university = new University();
        // System.out.println("Results All ");
        System.out.println();
        retail.processTransaction(3);
        System.out.println();
        // System.out.println("========");
        bank.processTransaction(4);
        System.out.println();
        university.processTransaction(5);
        System.out.println();
        global.processTransaction(2);
        System.out.println();
        tourist.processTransaction(5);

        System.out.println("============================<<Get data interfaces End Exercise one>>============================");
    }
}