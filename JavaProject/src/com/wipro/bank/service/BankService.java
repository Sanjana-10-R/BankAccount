package com.wipro.bank.service;

import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.dao.BankDAO;
import com.wipro.bank.util.InsufficientFundsException;

public class BankService {

    public String checkBalance(String accountNumber) {

        BankDAO bankdao = new BankDAO();

        if (bankdao.validateAccount(accountNumber)) {
            float balance = bankdao.findBalance(accountNumber);
            return "BALANCE IS: " + balance;
        } else {
            return "ACCOUNT NUMBER IS INVALID";
        }
    }

    public String transfer(TransferBean transferBean) {

        if (transferBean == null) {
            return "INVALID";
        }

        BankDAO dao = new BankDAO();

        if (!dao.validateAccount(transferBean.getAccountNumber()) ||
            !dao.validateAccount(transferBean.getBeneficiaryAccountNumber())) {

            return "INVALID ACCOUNT";
        }

        try {
            float fromBalance = dao.findBalance(transferBean.getAccountNumber());

            if (fromBalance < transferBean.getTransactionAmount()) {
                throw new InsufficientFundsException();
            }

            boolean debited = dao.updateBalance(
                    transferBean.getAccountNumber(),
                    fromBalance - transferBean.getTransactionAmount()
            );

            float toBalance = dao.findBalance(transferBean.getBeneficiaryAccountNumber());

            boolean credited = dao.updateBalance(
                    transferBean.getBeneficiaryAccountNumber(),
                    toBalance + transferBean.getTransactionAmount()
            );

            boolean transaction = dao.transferMoney(transferBean);

            if (debited && credited && transaction) {
                return "SUCCESS";
            }

        } catch (InsufficientFundsException e) {
            return "INSUFFICIENT FUNDS";
        }

        return "FAILED";
    }
}
