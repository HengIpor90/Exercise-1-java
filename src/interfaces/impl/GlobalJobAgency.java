package interfaces.impl;

import interfaces.EnterpriseAction;


public class GlobalJobAgency implements EnterpriseAction{
    @Override
    public void processTransaction(int limit){
        System.out.println("4 . foregin companies are interviewing and recruiting employees.");
        for (int c = 1; c <= limit; c++) {
            if (c == 2) {
                System.out.println("Employee count is : " + c + ". Interviewed");
            } else {
                System.out.println("Employee count is " + c + ". Not available for Interview");
            }
        }
    }
    
}