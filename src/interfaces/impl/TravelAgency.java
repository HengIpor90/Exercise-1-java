package interfaces.impl;
import interfaces.EnterpriseAction;

public class TravelAgency implements EnterpriseAction {
    @Override
    public void processTransaction(int limit) {
        System.out.println("5. Travel company is processing");
        int tourId = 1;
        do { 
            System.out.println("Tour Package is :" + tourId + " / Hotel and car reservations are ready");
            tourId++; // CRITICAL FIX: Prevents infinite loop
        } while (tourId <= limit);
    }
}