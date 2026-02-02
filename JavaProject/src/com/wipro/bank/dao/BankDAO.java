package com.wipro.bank.dao;

import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.util.DBUtil;

import java.sql.*;
import java.time.LocalDate;

public class BankDAO {

    public int generateSequenceNumber() {
        int seq = 0;
        try {
            Connection con = DBUtil.getDBConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT transaction_ID_seq.NEXTVAL FROM dual");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                seq = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return seq;
    }

    public boolean validateAccount(String accountNumber) {
        try {
            Connection con = DBUtil.getDBConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM ACCOUNT_TBL2 WHERE Account_Number=?");
            ps.setString(1, accountNumber);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public float findBalance(String accountNumber) {
        float balance = -1;
        try {
            Connection con = DBUtil.getDBConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT Balance FROM ACCOUNT_TBL2 WHERE Account_Number=?");
            ps.setString(1, accountNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                balance = rs.getFloat(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return balance;
    }

    public boolean updateBalance(String accountNumber, float newBalance) {
        try {
            Connection con = DBUtil.getDBConnection();
            PreparedStatement ps =
                    con.prepareStatement("UPDATE ACCOUNT_TBL2 SET Balance=? WHERE Account_Number=?");
            ps.setFloat(1, newBalance);
            ps.setString(2, accountNumber);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean transferMoney(TransferBean tb) {

        try {
            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps =
                    con.prepareStatement("INSERT INTO TRANSFER_TBL2 VALUES (?,?,?,?,?)");

            ps.setInt(1, generateSequenceNumber());
            ps.setString(2, tb.getAccountNumber());
            ps.setString(3, tb.getBeneficiaryAccountNumber());
            ps.setDate(4, new java.sql.Date(tb.getTransactionDate().getTime()));
            ps.setFloat(5, tb.getTransactionAmount());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


}
