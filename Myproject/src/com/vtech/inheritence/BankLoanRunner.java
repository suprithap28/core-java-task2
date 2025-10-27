package com.vtech.inheritence;

public class BankLoanRunner {
         public static void main(String[]args) {
        	 HomeLoan homeloan=new HomeLoan(50000,12 ,"BTM layout 2nd stage" );
        	 Educationloan education=new Educationloan(300000,50,"BCA");
        	 Goldloan goldloan=new Goldloan(10000000,23,"pure");
        	 homeloan.displayBankLoan();
        	 homeloan.displayHomeLoan();
        	 education.displayEducationloan();
        	 goldloan.displayGoldloan();
        	 
        	 Bankloan bankloan=new HomeLoan(24440,10,"BtM 2nd stage");
        	 bankloan.displayBankLoan();
        	 
        	 Bankloan loan=new Educationloan (24440,9,"BCA");
        	 loan.displayBankLoan();
        	 
        	 Bankloan gloan=new Goldloan (24440,0,"pure");
        	 gloan.displayBankLoan();
        	 
        	 
        	 
        	 
         }
}
