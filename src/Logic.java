
public class Logic {

	final int[][] winningComps = {
	        {0, 1, 2},
	        {3, 4, 5},
	        {6, 7, 8},
	        {0, 3, 6},
	        {1, 4, 7},
	        {2, 5, 8},
	        {0, 4, 8},
	        {2, 4, 6}
	    };
	
	public  int[] winnerChecker(String[] board){
	for(int i=0; i<winningComps.length; i++) {
			
		int[] combination = winningComps[i]; // stores the current winning combination to be checked
			
		String value = board[combination[0]]; // board value at the first position of the current winning combination
		
		//check if position 0, 1 and 2 have the same value
		if(!value.isEmpty() && value.equals(board[combination[1]]) && value.equals(board[combination[2]]) ) {
			return combination;	
		}
	}
	
		return null;
	}
}
