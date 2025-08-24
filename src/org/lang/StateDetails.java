package org.lang;

public class StateDetails {
	
	public void southIndia() {
		System.out.println("South India: Tamil speaking state.");
	}
	
	public void northIndia() {
		System.out.println("NothIndia : Hindi speaking state.");
	}

	
	public void showDetails() {
		StateDetails stateDetails = new StateDetails();
		LanguageInfo languageInfo = new LanguageInfo ();
		
		stateDetails.displayStateName();
		languageInfo.displayLanguageInfo();
		
	}
	private void displayStateName() {
		// TODO Auto-generated method stub
		
	}

	public static void main(String[] args) {
		

	}

}
