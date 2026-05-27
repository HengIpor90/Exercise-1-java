package interfaces.impl;

import interfaces.EnterpriseAction;

public class University implements EnterpriseAction{
    @Override
    public void processTransaction(int limit){
        System.out.println("3/ University info students register ...");
        // Todo worten about for loop s= 1 -s<=limit
        for(int stu = 1 ;stu<=limit ;stu++){
            System.out.println("New Students # id: STU-AS-2026-" + stu + "Registered successfully");
        }
    }
}