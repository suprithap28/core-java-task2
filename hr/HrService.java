//file:hr/HrService.java
package hr;

import payroll.TaxCalculator;

class HrService{
      public static void main(String[] args) {
      TaxCalculator tx = new TaxCalculator ();
       tx.calculateTax();
    }
}