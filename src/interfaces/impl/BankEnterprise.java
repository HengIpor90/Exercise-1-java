package interfaces.impl;

import interfaces.EnterpriseAction;


public class BankEnterprise implements EnterpriseAction{

    @Override
    
    public void processTransaction(int limit){
        System.out.println("2 Bank National : Checking bill out-in account User");
        int count = 1;
        while(count <= limit){
            if (count % 2== 0){
                System.out.println("Clients above Count : " + count + " make up money");
            }else{
                System.out.println("Clients Above Count : " + count + " Get Down Money");
            }
            count ++;
        }
    }
}