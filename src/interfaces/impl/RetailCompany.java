package interfaces.impl;

import interfaces.EnterpriseAction;

public class RetailCompany implements EnterpriseAction {
    @Override
    public void processTransaction(int limit) {
        
        System.out.println("1 Manage invoice data");
        for (int Rec = 1; Rec <= limit; Rec++) {
            double sales = Rec * 120.50;
            System.out.println("-->Get Invoice #" + Rec + " | Total Price $" + sales);
        }
    }
}