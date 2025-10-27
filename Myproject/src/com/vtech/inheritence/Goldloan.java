package com.vtech.inheritence;

public class Goldloan extends Bankloan {
		String Quality;
		 
		public Goldloan( double loanAmount, double  interestRate, String Quality) {
			super(loanAmount,interestRate);
			this.Quality=Quality;
			
		}
		public void displayGoldloan() {
			System.out.println("Quality:"+this.Quality);
			
		}	
	}


