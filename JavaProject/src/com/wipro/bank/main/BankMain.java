package com.wipro.bank.main;

import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.service.BankService;

public class BankMain {

    public static void main(String[] args) {
        BankService bankService = new BankService();
      System.out.println(bankService.checkBalance("ACC1001"));
        TransferBean transferBean = new TransferBean();
        transferBean.setAccountNumber("ACC1001");
        transferBean.setBeneficiaryAccountNumber("ACC1002");
        transferBean.setTransactionAmount(10400);
        transferBean.setTransactionDate(new java.util.Date());
     

        System.out.println(bankService.transfer(transferBean));
    }
}
