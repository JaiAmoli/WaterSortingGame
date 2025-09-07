/*\
 * Jai Amoli
 * ICS3U
 * June 13, 2024
 * A box sorting game with a story mode and free play mode
*/

import java.util.Scanner;
import java.util.Random;
public class ICS3U_FP {
	//This method runs the menu method which gives it the placeholder value, depending on the placeholder value it calls other methods
	//It takes in no conditions, but calls the menu method
	//It calls other methods depending on user input
	public static void main(String[] args) {
		int placeholder = 10;
		//This while loop causes the menu method to be continuously called if the user does not enter a valid response
		while (placeholder != 5) {
			placeholder = menu();
			if (placeholder == 1) {
				storyGame();
			}
			else if (placeholder == 2) {
				freePlay();
			}
			else if (placeholder == 3) {
				tutorial();
			}
			else if (placeholder == 4) {
				rules();
			}
		}
		System.out.println("Goodbye!");		
	}
	//This method gives the users options and takes in user inputs 
	//It is not taking in any conditions
	//It returns the users input to the main
	public static int menu() {
		Scanner input = new Scanner(System.in);
		System.out.println("\n\nHello user, welcome to the box sorting game! What do you want to do?"
				+ "\n1. Story game\n"
				+ "2. Free play mode\n"
				+ "3. Tutorial \n"
				+ "4. Rules\n"
				+ "5. Exit\n");
		return input.nextInt();
	}


	//This method tells the user the theme and calls methods four, five, and six rows as they are used in the story mode
	//It takes in no conditions
	//After this method is called the story mode starts where methods fourRows, fiveRows, and sixRows are called and the user is told about the theme
	public static void storyGame() {
		Scanner input = new Scanner (System.in);
		System.out.println("\r\n"
				+ "Hired! You just got a job at automatedFood! \nThis is a futuristic restaurant that only includes robots\nThey serve people food in boxes\nSort the boxes in groups so Jimmy can serve the customers\nYou have 3 tries\nTo restart a round press 5\nGood luck on your first day! \r\n"
				+ "\r\n"
				+ "---------------------------------------------------------\r\n"
				+ "*Press enter to continue*\r\n"
				+ "");
		int c = 10;
		String enter = input.nextLine();
		System.out.println("Its your first day, sort the boxes!\nGood luck! If you need more help check out the rules and tutorial");
		System.out.println("\nPress 8 to restart the round with a new arrangment");
		System.out.println("\nPress 9 to restart the round with the same arrangment (One per level)");
		System.out.println("\nPress 7 to skip the level\n");

		fourRows();
		System.out.println("Great Job!");
		System.out.println("Now get ready for day 2!\nPress enter to continue \n-------------------------");
		enter = input.nextLine();
		fourRows();
		System.out.println("Great Job!");
		System.out.println("Day 3 is a rush hour!\nComplete this round to get a promotion\nGood luck");
		System.out.println("Now get ready for day 3!\nPress enter to continue \n-------------------------");
		enter = input.nextLine();
		fourRows();
		System.out.println("Great Job!\nDay 4 has an extra ingredient!\nGood luck");
		System.out.println("Note: For these rounds you only need to fill the boxes up to 3");
		System.out.println("\nPress 8 to restart the round with a new arrangment");
		System.out.println("\nPress 9 to restart the round with the same arrangment (One per level)" + "\nPress enter to continue \n-------------------------");
		System.out.println("\nPress 7 to skip the level\n");
		enter = input.nextLine();
		fiveRows();
		System.out.println("Great Job!\nDay 5!" + "\nPress enter to continue \n-------------------------");
		enter = input.nextLine();
		fiveRows();
		System.out.println("Great Job!\nDay 6 is a rush day!\nYou will get promoted if you complete this round!" + "\nPress enter to continue \n-------------------------");
		enter = input.nextLine();
		fiveRows();
		System.out.println("Wonderful work!\nNow there will be another ingredient you have to sort\nGood luck! This is the last level!\nGet ready for day 7");
		System.out.println("\nPress 8 to restart the round with a new arrangment");
		System.out.println("\nPress 9 to restart the round with the same arrangment (One per level)" + "\nPress enter to continue \n-------------------------");
		System.out.println("\nPress 7 to skip the level\n");
		enter = input.nextLine();
		sixRows();
		System.out.println("Great Job! Day 8" + "\nPress enter to continue \n-------------------------");
		enter = input.nextLine();
		sixRows();
		System.out.println("Great Job! This is the last day of the story mode!\nGood luck!" + "\nPress enter to continue \n-------------------------");
		enter = input.nextLine();
		sixRows();
		System.out.println("Wow you did it!\nYou are a pro at this now!\n Try out the free play mode for more sorting!");
		System.out.println("Going back to the main menu now!" + "\nPress enter to continue \n-------------------------");
		enter = input.nextLine();
		}
	//This method randomly chooses from 3 methods, fourRows, fiveRows, and sixRows and continuously calls these for the user until they don't want to play anymore
	//It takes in no conditions
	//It calls methods fourRows, fiveRows, and sixRows randomly
	public static void freePlay() {
		
		System.out.println("In freeplay mode each level is 10 points!");
		System.out.println("\n9 - replay level with same arrangement");
		System.out.println("8 - replay level with different arrangement");
		System.out.println("7 - Skip level\n");

		Random rand = new Random();
		Scanner input = new Scanner (System.in);
		int plays = 0;
		int game = 1;
		int points = 0;
		//This while loop continues randomly generating levels as long as game != 0, which means as long as the user does not want to
		while (game != 0 ) {
		int num = rand.nextInt(1);
		if (num == 0) {
			points = points + 10;
			fourRows();
		}
		else if (num == 1) {
			points = points + 10;
			sixRows();
		}
		else if (num == 2) {
			points = points + 10;
			fiveRows();
		}
		plays ++;
		System.out.println("Great Job!\n");
		System.out.println("Would you like to play another?: (1-Yes, 0-No)");
		game = input.nextInt();
		//This while loop asks the user the question again if they inputed an invalid response  
		while (game != 0 && game != 1) {
			System.out.println("Would you like to play another?: (1-Yes, 0-No)");
			game = input.nextInt();
		}
		}
		System.out.println("You played " + plays + " times!");
		System.out.println("You got " + points + " points!");
		System.out.println("Going back to the main menu now!\n");
	}
	//This method is the tutorial, gives the user an understanding of the game
	//It takes in no conditions
	//This method tells the user how to play the game
	public static void tutorial() {
		Scanner input = new Scanner (System.in);
		System.out.println("This is the tutorial\nThe game will ask you questions on which box you want to move\nThen which row you want to move that box\nYour goal is to sort the boxes correctly\nHere's an example");
		
		System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
				         + " *       *    *       *    *       *    *       *\n"
				         + " *   Y   *    *   O   *    *       *    *   R   *\n" 
				         + " *       *    *       *    *       *    *       *\n"
			          	 + " * * * * *    * * * * *    * * * * *    * * * * *\n"
				         + "");
		System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
		                 + " *       *    *       *    *       *    *       *\n"
		                 + " *   O   *    *   Y   *    *       *    *   R   *\n" 
		                 + " *       *    *       *    *       *    *       *\n"
	                  	 + " * * * * *    * * * * *    * * * * *    * * * * *\n"
		           + "");
		System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
		                 + " *       *    *       *    *       *    *       *\n"
		                 + " *   O   *    *   Y   *    *       *    *   R   *\n" 
		                 + " *       *    *       *    *       *    *       *\n"
		                 + " * * * * *    * * * * *    * * * * *    * * * * *\n"
		                 + "");
		System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
		         	     + " *       *    *       *    *       *    *       *\n"
		         	     + " *   O   *    *   Y   *    *       *    *   R   *\n" 
		         	     + " *       *    *       *    *       *    *       *\n"
		         	     + " * * * * *    * * * * *    * * * * *    * * * * *\n"
		         + "");
		
		System.out.println("What box do you want to move (1 , 2 , 3 , 4):\n1");
		System.out.println("What row do you want to move it to (1 , 2 , 3 , 4):\n3");
		System.out.println("\n----------------------------------------\n"
				+ "*Press enter to continue*");
		
		String a = input.nextLine();
		
		System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
		         + " *       *    *       *    *       *    *       *\n"
		         + " *       *    *   O   *    *       *    *   R   *\n" 
		         + " *       *    *       *    *       *    *       *\n"
	          	 + " * * * * *    * * * * *    * * * * *    * * * * *\n"
		         + "");
System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
               + " *       *    *       *    *       *    *       *\n"
               + " *   O   *    *   Y   *    *       *    *   R   *\n" 
               + " *       *    *       *    *       *    *       *\n"
            	 + " * * * * *    * * * * *    * * * * *    * * * * *\n"
         + "");
System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
               + " *       *    *       *    *       *    *       *\n"
               + " *   O   *    *   Y   *    *       *    *   R   *\n" 
               + " *       *    *       *    *       *    *       *\n"
               + " * * * * *    * * * * *    * * * * *    * * * * *\n"
               + "");
System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
       	     + " *       *    *       *    *       *    *       *\n"
       	     + " *   O   *    *   Y   *    *   Y   *    *   R   *\n" 
       	     + " *       *    *       *    *       *    *       *\n"
       	     + " * * * * *    * * * * *    * * * * *    * * * * *\n"
       + "");
System.out.println("What box do you want to move (1 , 2 , 3 , 4):\n2");
System.out.println("What row do you want to move it to (1 , 2 , 3 , 4):\n1");
System.out.println("\n----------------------------------------\n"
		+ "*Type enter to continue*");
a = input.nextLine();
	System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
	         + " *       *    *       *    *       *    *       *\n"
	         + " *   O   *    *       *    *       *    *   R   *\n" 
	         + " *       *    *       *    *       *    *       *\n"
        	 + " * * * * *    * * * * *    * * * * *    * * * * *\n"
	         + "");
System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
           + " *       *    *       *    *       *    *       *\n"
           + " *   O   *    *   Y   *    *       *    *   R   *\n" 
           + " *       *    *       *    *       *    *       *\n"
        	 + " * * * * *    * * * * *    * * * * *    * * * * *\n"
     + "");
System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
           + " *       *    *       *    *       *    *       *\n"
           + " *   O   *    *   Y   *    *       *    *   R   *\n" 
           + " *       *    *       *    *       *    *       *\n"
           + " * * * * *    * * * * *    * * * * *    * * * * *\n"
           + "");
System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
   	     + " *       *    *       *    *       *    *       *\n"
   	     + " *   O   *    *   Y   *    *   Y   *    *   R   *\n" 
   	     + " *       *    *       *    *       *    *       *\n"
   	     + " * * * * *    * * * * *    * * * * *    * * * * *\n"
   + "");
System.out.println("What box do you want to move (1 , 2 , 3 , 4):\n3");
System.out.println("What row do you want to move it to (1 , 2 , 3 , 4):\n2");
System.out.println("\n----------------------------------------\n"
		+ "*Press enter to continue*");
a = input.nextLine();
	System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
	         + " *       *    *       *    *       *    *       *\n"
	         + " *   O   *    *   Y   *    *       *    *   R   *\n" 
	         + " *       *    *       *    *       *    *       *\n"
        	 + " * * * * *    * * * * *    * * * * *    * * * * *\n"
	         + "");
System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
           + " *       *    *       *    *       *    *       *\n"
           + " *   O   *    *   Y   *    *       *    *   R   *\n" 
           + " *       *    *       *    *       *    *       *\n"
        	 + " * * * * *    * * * * *    * * * * *    * * * * *\n"
     + "");
System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
           + " *       *    *       *    *       *    *       *\n"
           + " *   O   *    *   Y   *    *       *    *   R   *\n" 
           + " *       *    *       *    *       *    *       *\n"
           + " * * * * *    * * * * *    * * * * *    * * * * *\n"
           + "");
System.out.println(" * * * * *    * * * * *    * * * * *    * * * * *\n"
   	     + " *       *    *       *    *       *    *       *\n"
   	     + " *   O   *    *   Y   *    *       *    *   R   *\n" 
   	     + " *       *    *       *    *       *    *       *\n"
   	     + " * * * * *    * * * * *    * * * * *    * * * * *\n"
   + "");
System.out.println("Great, the boxes are all sorted.");
System.out.println("\n----------------------------------------\n"
		+ "*Press enter to continue*");
a = input.nextLine();
	}
	//This method generates 4 rows of boxes with random characters in 3 of them, the user then is prompted to sort the boxes
	//It is taking no conditions
	//After this method is called the user has to sort the boxes into order and the method will only end once the user does so
	public static void fourRows () {
		
		Random rand = new Random();
		int rCounter = 0;
		int yCounter = 0;
		int cCounter = 0;
		int temp = 0;
		int x;
	
		char [] row1 = new char [4];
		char [] row2 = new char [4];
		char [] row3 = new char [4];
		row3[0] = ' ';
		row3[1] = ' ';
		row3[2] = ' ';
		row3[3] = ' ';
		char [] row4 = new char [4];
		char list[] = {'R', 'Y', 'C'};
		boolean sucess = false;
		//This while loop makes the program randomly generate numbers until it successfully generates 4 of each number (primarily to prevent any errors)
		while (sucess == false) {
		rCounter = 0;
		yCounter = 0;
		cCounter = 0;
		temp = 0;
		//Generates 4 random numbers in row1 
		while (temp < 4) {
			x = rand.nextInt(3);
			row1[temp] = list[x];
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			temp ++;
		}
	    temp = 0;
	    //Generates 4 random numbers in row2
		while (temp < 4) {
			x = rand.nextInt(3);
			row2[temp] = list[x];
			//If rCounter >= 4 that means that we cannot have another r to be displayed. So the code continues until another x value is chosen, which basically means another character is chosen for row2[counter]
			while (rCounter >=4 && x == 0) {
					x = rand.nextInt(3);
					row2[temp] = list[x];
				}
			//Same thing as the while loop above but for y
			while (yCounter >=4 && x == 1) {
				x = rand.nextInt(3);
				row2[temp] = list[x];
			}
			//Same thing as the while loop above but for c
			while (cCounter >=4 && x ==2) {
				x = rand.nextInt(3);
				row2[temp] = list[x];
			}
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			temp ++;
			}
	    temp = 0;
	    //Generates 4 random numbers for row4
		while (temp < 4) {
			x = rand.nextInt(3);
			row4[temp] = list[x];
			//Same thing as previous methods but for row4 instead of row2
			while (rCounter >=4 && x ==0) {
				x = rand.nextInt(3);
				row4[temp] = list[x];
			}
			while (yCounter >=4 && x ==1) {
				x = rand.nextInt(3);
				row4[temp] = list[x];
			}
			while (cCounter >=4 && x ==2) {
				x = rand.nextInt(3);
				row4[temp] = list[x];
			}
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			
			temp ++;
			}
			
		if (rCounter == 4 && yCounter == 4 && cCounter == 4) {
			sucess = true;
		}
		}
		Scanner input = new Scanner (System.in);
		char[] saveRow1 = new char [4];
		//These for loops are used to save the value of the arrays at the beginning so that the user can restart from the beginning if they chose to 
		for (int i = 0; i < 4; i ++) {
			saveRow1[i] = row1[i];
		}
		char[] saveRow2 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow2[i] = row2[i];
		}
		char[] saveRow3 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow3[i] = row3[i];
		}
		char[] saveRow4 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow4[i] = row4[i];
		}
		int counter = 3;
		//Used to display the boxes
		while (counter >= 0) {
			System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *\n"
			         + " *       *      *       *      *       *      *       *\n"
			         + " *   " + row1[counter] +"   *      *   "+ row2[counter]+"   *      *   "+row3[counter]+"   *      *   "+row4[counter]+"   *\n"
			         + " *       *      *       *      *       *      *       *\n"
		          	 + " * * * * *      * * * * *      * * * * *      * * * * *\n"
			         + "");
			counter --;
		}
		
		int counter2 = 3;
		char tempMover [] = new char [4]; 
		char tempMoviee [] = new char [4]; 

		//The code continues until the boxes are correctly sorted
		while (!(row1[0] == row1[1] && row1[1] == row1[2] && row1[2] == row1[3] && row2[0] == row2[1] && row2[1] == row2[2] && row2[2] == row2[3] && row3[0] == row3[1] && row3[1] == row3[2] && row3[2] == row3[3] && row4[0] == row4[1] && row4[1] == row4[2] && row4[2] == row4[3])) {
			System.out.println("What box do you want to move (1 , 2 , 3 , 4):");
			int a = input.nextInt();
			System.out.println("What row do you want to move it to (1 , 2 , 3 , 4):");
			int b = input.nextInt();
			//If a == b there was an error so this is used to prevent that, I added a<6 because to replay a level users may input two 8's or 9's which would not work if a<6 was not added to this loop condition 
			while (a == b && a < 6) {
				counter = 3;
				//Used to display boxes
				while (counter >= 0) {
					System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + " *       *      *       *      *       *      *       *\n"
					         + " *   " + row1[counter] +"   *      *   "+ row2[counter]+"   *      *   "+row3[counter]+"   *      *   "+row4[counter]+"   *\n"
					         + " *       *      *       *      *       *      *       *\n"
				          	 + " * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + "");
					counter --;
				}
			System.out.println("What box do you want to move (1 , 2 , 3 , 4):");
			a = input.nextInt();
			System.out.println("What row do you want to move it to (1 , 2 , 3 , 4):");
			b = input.nextInt();
			}
			counter = 3;
			counter2 = 3;	
			if (a == 1) {
				tempMover = row1;
			}
			else if (a == 2) {
				tempMover = row2;
			}
			else if (a == 3) {
				tempMover = row3;
			}
			else if (a == 4) {
				tempMover = row4;
			}
			if (b == 1) {
				tempMoviee = row1;
			}
			else if (b == 2) {
				tempMoviee = row2;
			}
			else if (b == 3) {
				tempMoviee = row3;
			}
			else if (b == 4) {
				tempMoviee = row4;
			}
			//This loop is used to find the highest index where the first real character is in
			while (tempMover[counter] == ' ' && counter > 0) {
				counter --;
			}
			//This loop is used to find the highest index where the first real character is in
			while (counter2 > 0 && tempMoviee[counter2] == ' ') {
				counter2 --;
			}
			if (tempMover[counter] == tempMoviee[counter2] && counter2 != 3) {
				char c = tempMover[counter];
				tempMover[counter] = ' ';
				tempMoviee[counter2 + 1] = c;
			}
			else if (tempMoviee[counter2] == ' ' && counter2 != 3) {
				char c = tempMover[counter];
				tempMover[counter] = ' ';
				tempMoviee[counter2] = c;
			}else {
				if ( counter2 == 3) {
					System.out.println("Cannot move this box to that row (Row is full)");
				}else {
					System.out.println("Cannot move this box to that row (boxes don't match)");
				}
			}
				
			counter = 3;
			//Used to display boxes
			while (counter >= 0) {
				System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *\n"
				         + " *       *      *       *      *       *      *       *\n"
				         + " *   " + row1[counter] +"   *      *   "+ row2[counter]+"   *      *   "+row3[counter]+"   *      *   "+row4[counter]+"   *\n"
				         + " *       *      *       *      *       *      *       *\n"
			          	 + " * * * * *      * * * * *      * * * * *      * * * * *\n"
				         + "");
				counter --;
			}
			if (a == 8 || b == 8) {
				System.out.println("New arrangement: ");
				fourRows();
				counter = 0;
				//These four loops make all the arrays equal nothing so the code is solved which solves an error for when the code comes back from the fourrows array that was called
				for (int i = 0; 4 > i; i ++) {
					row1[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row2[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row3[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row4[counter] = ' ';
					counter ++;
				}
			}
			else if (a == 9 || b == 9) {
				System.out.println("Starting from the beginning");
				row1 = saveRow1;
				row2 = saveRow2;
				row3 = saveRow3;
				row4 = saveRow4;
				counter = 3;
				//Used to display boxes
				while (counter >= 0) {
					System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + " *       *      *       *      *       *      *       *\n"
					         + " *   " + row1[counter] +"   *      *   "+ row2[counter]+"   *      *   "+row3[counter]+"   *      *   "+row4[counter]+"   *\n"
					         + " *       *      *       *      *       *      *       *\n"
				          	 + " * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + "");
					counter --;
				}
				}
			counter = 0;
			 if (a == 7 && b == 7) {
				for (int i = 0; 4 > i; i ++) {
					row1[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row2[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row3[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row4[counter] = ' ';
					counter ++;
				}
			}
			}}
	//This method generates 6 rows of boxes with random characters in 4 of them, the user then is prompted to sort the boxes
	//It is taking no conditions
	//After this method is called the user has to sort the boxes into order and the method will only end once the user does so
	public static void sixRows () {
		Scanner input = new Scanner (System.in);
		Random rand = new Random();
		int rCounter = 0;
		int yCounter = 0;
		int cCounter = 0;
		int wCounter = 0;
		int temp = 0;
		int x;
	
		char [] row1 = new char [4];
		char [] row2 = new char [4];
		char [] row3 = new char [4];
		row3[0] = ' ';
		row3[1] = ' ';
		row3[2] = ' ';
		row3[3] = ' ';
		char [] row4 = new char [4];
		char [] row5 = new char [4];
		char [] row6 = new char [4];
		row6[0] = ' ';
		row6[1] = ' ';
		row6[2] = ' ';
		row6[3] = ' ';
		char list[] = {'R', 'Y', 'C', 'W'};
		boolean sucess = false;
		//Same thing use as the one for fourRows but this loop fills in 4 rows with 3 characters 
		while (sucess == false) {
		rCounter = 0;
		yCounter = 0;
		cCounter = 0;
		wCounter = 0;
	
		
		temp = 0;
		//Generates 4 random characters for row1
		while (temp < 4) {
			x = rand.nextInt(4);
			row1[temp] = list[x];
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			else if (x == 3) {
				wCounter ++;
			}
			temp ++;
		}
	    temp = 0;
		//Generates 4 random characters for row2
		while (temp < 4) {
			x = rand.nextInt(4);
			row2[temp] = list[x];
			//Makes sure more than 4 of r are not chosen
			while (rCounter >=4 && x == 0) {
					x = rand.nextInt(4);
					row2[temp] = list[x];
				}
			//Makes sure more than 4 of y are not chosen
			while (yCounter >=4 && x == 1) {
				x = rand.nextInt(4);
				row2[temp] = list[x];
			}
			//Makes sure more than 4 of c are not chosen
			while (cCounter >=4 && x ==2) {
				x = rand.nextInt(4);
				row2[temp] = list[x];
			}
			//Makes sure more than 4 of w are not chosen
			while (wCounter >=4 && x == 3) {
				x = rand.nextInt(4);
				row2[temp] = list[x];
			}
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			else if (x == 3) {
				wCounter ++;
			}
			temp ++;
			}
	    temp = 0;
		//Generates 4 random numbers for row4
		while (temp < 4) {
			x = rand.nextInt(4);
			row4[temp] = list[x];
			//Makes sure more than 4 of r are not chosen
			while (rCounter >=4 && x ==0) {
				x = rand.nextInt(4);
				row4[temp] = list[x];
			}
			//Makes sure more than 4 of y are not chosen
			while (yCounter >=4 && x ==1) {
				x = rand.nextInt(4);
				row4[temp] = list[x];
			}
			//Makes sure more than 4 of c are not chosen
			while (cCounter >=4 && x ==2) {
				x = rand.nextInt(4);
				row4[temp] = list[x];
			}
			//Makes sure more than 4 of w are not chosen
			while (wCounter >=4 && x ==3) {
				x = rand.nextInt(4);
				row4[temp] = list[x];
			}
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			else if (x == 3) {
				wCounter ++;
			}
			
			temp ++;
			}
	    temp = 0;
	    //generates 4 random numbers for row5
		while (temp < 4) {
			x = rand.nextInt(4);
			row5[temp] = list[x];
			//Makes sure more than 4 of r are not chosen
				while (rCounter >=4 && x == 0) {
					x = rand.nextInt(4);
					row5[temp] = list[x];
				}
			//Makes sure more than 4 of y are not chosen
			while (yCounter >=4 && x == 1) {
				x = rand.nextInt(4);
				row5[temp] = list[x];
			}
			//Makes sure more than 4 of w are not chosen
			while (wCounter >=4 && x == 3) {
				x = rand.nextInt(4);
				row5[temp] = list[x];
			}
			//Makes sure more than 4 of c are not chosen
			while (cCounter >=4 && x ==2) {
				x = rand.nextInt(4);
				row5[temp] = list[x];
			}
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			else if (x == 3) {
				wCounter ++;
			}
			temp ++;
			}
		if (rCounter == 4 && yCounter == 4 && cCounter == 4 && wCounter == 4) {
			sucess = true;
		}
		}
		int counter = 3;
		//Displays boxes
		while (counter >= 0) {
			System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
			         + " *       *      *       *      *       *      *       *      *       *      *       *\n"
			         + " *   " + row1[counter] +"   *      *   "+ row2[counter] +"   *      *   " +row3[counter]+ "   *      *   " +row4[counter]+ "   *      *   "  +row5[counter]+"   *      *   "+row6[counter]+"   *\n"
			         + " *       *      *       *      *       *      *       *      *       *      *       *\n"
		          	 + " * * * * *      * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
			         + "");
			counter --;
		}
	char[] saveRow1 = new char [4];
		
		for (int i = 0; i < 4; i ++) {
			//Save the value so that the user can restart from the beginning 
			saveRow1[i] = row1[i];
		}
		char[] saveRow2 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow2[i] = row2[i];
		}
		char[] saveRow3 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow3[i] = row3[i];
		}
		char[] saveRow4 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow4[i] = row4[i];
		}
		char[] saveRow5 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow5[i] = row5[i];
		}
		char[] saveRow6 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow6[i] = row6[i];
		}
		
		int counter2 = 3;
		
		char tempMover [] = new char [4]; 
		char tempMoviee [] = new char [4]; 
		//Asks user to sort boxes until they are correctly sorted
		while (!(row1[0] == row1[1] && row1[1] == row1[2] && row1[2] == row1[3] && row2[0] == row2[1] && row2[1] == row2[2] && row2[2] == row2[3] && row3[0] == row3[1] && row3[1] == row3[2] && row3[2] == row3[3] && row4[0] == row4[1] && row4[1] == row4[2] && row4[2] == row4[3] && row5[0] == row5[1] && row5[1] == row5[2] && row5[2] == row5[3] && row6[0] == row6[1] && row6[1] == row6[2] && row6[2] == row6[3])) {
			System.out.println("What box do you want to move (1 , 2 , 3 , 4):");
			int a = input.nextInt();
			System.out.println("What row do you want to move it to (1 , 2 , 3 , 4):");
			int b = input.nextInt();
			//Same reason for fourRows
			while (a == b && a < 6) {
				counter = 3;
				//Display boxes
				while (counter >= 0) {
					System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + " *       *      *       *      *       *      *       *      *       *      *       *\n"
					         + " *   " + row1[counter] +"   *      *   "+ row2[counter] +"   *      *   " +row3[counter]+ "   *      *   " +row4[counter]+ "   *      *   "  +row5[counter]+"   *      *   "+row6[counter]+"   *\n"
					         + " *       *      *       *      *       *      *       *      *       *      *       *\n"
				          	 + " * * * * *      * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + "");
					counter --;
				}
			System.out.println("What box do you want to move (1 , 2 , 3 , 4):");
			a = input.nextInt();
			System.out.println("What row do you want to move it to (1 , 2 , 3 , 4):");
			b = input.nextInt();
			}
			counter = 3;
			counter2 = 3;				
			if (a == 1) {
				tempMover = row1;
			}
			else if (a == 2) {
				tempMover = row2;
			}
			else if (a == 3) {
				tempMover = row3;
			}
			else if (a == 4) {
				tempMover = row4;
			}
			else if (a == 5) {
				tempMover = row5;
			}
			else if (a == 6) {
				tempMover = row6;
			}
			if (b == 1) {
				tempMoviee = row1;
			}
			else if (b == 2) {
				tempMoviee = row2;
			}
			else if (b == 3) {
				tempMoviee = row3;
			}
			else if (b == 4) {
				tempMoviee = row4;
			}
			else if (b == 5) {
				tempMoviee = row5;
			}
			else if (b == 6) {
				tempMoviee = row6;
			}
			//Same reason for fourRows
			while (tempMover[counter] == ' ' && counter > 0) {
				counter --;
			}
			while (counter2 > 0 && tempMoviee[counter2] == ' ') {
				counter2 --;
			}
			if (tempMover[counter] == tempMoviee[counter2] && counter2 != 3) {
				char c = tempMover[counter];
				tempMover[counter] = ' ';
				tempMoviee[counter2 + 1] = c;
			}
			else if (tempMoviee[counter2] == ' ' && counter2 != 3) {
				char c = tempMover[counter];
				tempMover[counter] = ' ';
				tempMoviee[counter2] = c;
			}else {
				if ( counter2 == 3) {
					System.out.println("Cannot move this box to that row (Row is full)");
				}else {
					System.out.println("Cannot move this box to that row (boxes don't match)");
				}			}
			
			counter = 3;
			//Displays boxes
			while (counter >= 0) {
				System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
				         + " *       *      *       *      *       *      *       *      *       *      *       *\n"
				         + " *   " + row1[counter] +"   *      *   "+ row2[counter] +"   *      *   " +row3[counter]+ "   *      *   " +row4[counter]+ "   *      *   "  +row5[counter]+"   *      *   "+row6[counter]+"   *\n"
				         + " *       *      *       *      *       *      *       *      *       *      *       *\n"
			          	 + " * * * * *      * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
				         + "");
				counter --;
			}
			if (a == 8 || b == 8) {
				System.out.println("New arrangement: ");
				sixRows();
				counter = 0;
				//Sort the boxes to prevent an error
				for (int i = 0; 4 > i; i ++) {
					row1[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row2[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row3[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row4[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row5[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row6[counter] = ' ';
					counter ++;
				}
			}
			else if (a == 9 || b == 9) {
				System.out.println("Starting from the beginning");
				row1 = saveRow1;
				row2 = saveRow2;
				row3 = saveRow3;
				row4 = saveRow4;
				row5 = saveRow5;
				row6 = saveRow6;
				counter = 3;
				//Displays boxes
				while (counter >= 0) {
					System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + " *       *      *       *      *       *      *       *      *       *      *       *\n"
					         + " *   " + row1[counter] +"   *      *   "+ row2[counter] +"   *      *   " +row3[counter]+ "   *      *   " +row4[counter]+ "   *      *   "  +row5[counter]+"   *      *   "+row6[counter]+"   *\n"
					         + " *       *      *       *      *       *      *       *      *       *      *       *\n"
				          	 + " * * * * *      * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + "");
					counter --;
				}
	}
	counter = 0;
	if (a == 7 && b == 7) {
		//These while loops are used to sort the boxes immediately and allow the user to skip the level
		for (int i = 0; 4 > i; i ++) {
			row1[counter] = ' ';
			counter ++;
		}
		counter = 0;
		for (int i = 0; 4 > i; i ++) {
			row2[counter] = ' ';
			counter ++;
		}
		counter = 0;
		for (int i = 0; 4 > i; i ++) {
			row3[counter] = ' ';
			counter ++;
		}
		counter = 0;
		for (int i = 0; 4 > i; i ++) {
			row4[counter] = ' ';
			counter ++;
		}
		counter = 0;
		for (int i = 0; 4 > i; i ++) {
			row5[counter] = ' ';
			counter ++;
		}
		counter = 0;
		for (int i = 0; 4 > i; i ++) {
			row6[counter] = ' ';
			counter ++;
		}
			}
}
	}
	//This method generates 5 rows of boxes with random characters in 4 of them, the user then is prompted to sort the boxes
	//It is taking no conditions
	//After this method is called the user has to sort the boxes into order and the method will only end once the user does so
	public static void fiveRows () {
		Scanner input = new Scanner (System.in);
		Random rand = new Random();
		int rCounter = 0;
		int yCounter = 0;
		int cCounter = 0;
		int wCounter = 0;
		int temp = 0;
		int x;
	
		char [] row1 = new char [4];
		char [] row2 = new char [4];
		char [] row3 = new char [4];
		row3[0] = ' ';
		row3[1] = ' ';
		row3[2] = ' ';
		row3[3] = ' ';
		char [] row4 = new char [4];
		char [] row5 = new char [4];
		char list[] = {'R', 'Y', 'C', 'W'};
		boolean sucess = false;
		while (sucess == false) {
		rCounter = 0;
		yCounter = 0;
		cCounter = 0;
		wCounter = 0;
		row1[3] = ' ';
		row2[3] = ' ';
		row4[3] = ' ';
		row5[3] = ' ';
		
		temp = 0;
		//Generates 3 numbers for row1
		while (temp < 3) {
			x = rand.nextInt(4);
			row1[temp] = list[x];
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			else if (x == 3) {
				wCounter ++;
			}
			temp ++;
		}
	    temp = 0;
		//Generates 3 numbers for row2
		while (temp < 3) {
			x = rand.nextInt(4);
			row2[temp] = list[x];
			
			//Makes sure that more than 3 r's are not chosen
				while (rCounter >=3 && x == 0) {
					x = rand.nextInt(4);
					row2[temp] = list[x];
				}
				//Makes sure that more than 3 y's are not chosen
			while (yCounter >=3 && x == 1) {
				x = rand.nextInt(4);
				row2[temp] = list[x];
			}
			//Makes sure that more than 3 c's are not chosen
			while (cCounter >=3 && x ==2) {
				x = rand.nextInt(4);
				row2[temp] = list[x];
			}
			//Makes sure that more than 3 w's are not chosen
			while (wCounter >=3 && x == 3) {
				x = rand.nextInt(4);
				row2[temp] = list[x];
			}
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			else if (x == 3) {
				wCounter ++;
			}
			temp ++;
			}
	    temp = 0;
		//Generates 3 random numbers for row4
		while (temp < 3) {
			x = rand.nextInt(4);
			row4[temp] = list[x];
			//Same reason as above
			while (rCounter >=3 && x ==0) {
				x = rand.nextInt(4);
				row4[temp] = list[x];
			}
			//Same reason as above
			while (yCounter >=3 && x ==1) {
				x = rand.nextInt(4);
				row4[temp] = list[x];
			}
			//Same reason as above
			while (cCounter >=3 && x ==2) {
				x = rand.nextInt(4);
				row4[temp] = list[x];
			}
			//Same reason as above
			while (wCounter >=3 && x ==3) {
				x = rand.nextInt(4);
				row4[temp] = list[x];
			}
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			else if (x == 3) {
				wCounter ++;
			}
			
			temp ++;
			}
	    temp = 0;
	    //Same reason
		while (temp < 3) {
			x = rand.nextInt(4);
			row5[temp] = list[x];
				while (rCounter >=3 && x == 0) {
					x = rand.nextInt(4);
					row5[temp] = list[x];
				}
			
			while (yCounter >=3 && x == 1) {
				x = rand.nextInt(4);
				row5[temp] = list[x];
			}
			while (wCounter >=3 && x == 3) {
				x = rand.nextInt(4);
				row5[temp] = list[x];
			}
			while (cCounter >=3 && x ==2) {
				x = rand.nextInt(4);
				row5[temp] = list[x];
			}
			if (x == 0) {
				rCounter ++;
				}
			else if (x == 1) {
				yCounter ++;
			}
			else if (x == 2) {
				cCounter ++;
			}
			else if (x == 3) {
				wCounter ++;
			}
			temp ++;
			}
		if (rCounter == 3 && yCounter == 3 && cCounter == 3 && wCounter == 3) {
			sucess = true;
		}
		}
		int counter = 3;
		while (counter >= 0) {
			System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
			         + " *       *      *       *      *       *      *       *      *       *\n"
			         + " *   " + row1[counter] +"   *      *   "+ row2[counter] +"   *      *   " +row3[counter]+ "   *      *   " +row4[counter]+ "   *      *   "  +row5[counter] + "\n"
			         + " *       *      *       *      *       *      *       *      *       *\n"
		          	 + " * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
			         + "");
			counter --;
		}
	
	char[] saveRow1 = new char [4];
		//Same reason as before
		for (int i = 0; i < 4; i ++) {
			saveRow1[i] = row1[i];
		}
		char[] saveRow2 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow2[i] = row2[i];
		}
		char[] saveRow3 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow3[i] = row3[i];
		}
		char[] saveRow4 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow4[i] = row4[i];
		}
		char[] saveRow5 = new char [4];
		for (int i = 0; i < 4; i ++) {
			saveRow5[i] = row5[i];
		}
		int counter2 = 3;
		char tempMover [] = new char [4]; 
		char tempMoviee [] = new char [4]; 
		//Continues asking the user to sort the boxes until they are correctly sorted
		while (!(row1[0] == row1[1] && row1[1] == row1[2] && row2[0] == row2[1] && row2[1] == row2[2] && row3[0] == row3[1] && row3[1] == row3[2] && row4[0] == row4[1] && row4[1] == row4[2] && row5[0] == row5[1] && row5[1] == row5[2])) {
			System.out.println("What box do you want to move (1 , 2 , 3 , 4):");
			int a = input.nextInt();
			System.out.println("What row do you want to move it to (1 , 2 , 3 , 4):");
			int b = input.nextInt();
			while (a == b && a < 6) {
				counter = 3;
				while (counter >= 0) {
					System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + " *       *      *       *      *       *      *       *      *       *\n"
					         + " *   " + row1[counter] +"   *      *   "+ row2[counter] +"   *      *   " +row3[counter]+ "   *      *   " +row4[counter]+ "   *      *   "  +row5[counter] + "\n"
					         + " *       *      *       *      *       *      *       *      *       *\n"
				          	 + " * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + "");
					counter --;
				}
			System.out.println("What box do you want to move (1 , 2 , 3 , 4):");
			a = input.nextInt();
			System.out.println("What row do you want to move it to (1 , 2 , 3 , 4):");
			b = input.nextInt();
			}
			counter = 3;
			counter2 = 3;			
			if (a == 1) {
				tempMover = row1;
			}
			else if (a == 2) {
				tempMover = row2;
			}
			else if (a == 3) {
				tempMover = row3;
			}
			else if (a == 4) {
				tempMover = row4;
			}
			else if (a == 5) {
				tempMover = row5;
			}
			if (b == 1) {
				tempMoviee = row1;
			}
			else if (b == 2) {
				tempMoviee = row2;
			}
			else if (b == 3) {
				tempMoviee = row3;
			}
			else if (b == 4) {
				tempMoviee = row4;
			}
			else if (b == 5) {
				tempMoviee = row5;
			}
			
			while (tempMover[counter] == ' ' && counter > 0) {
				counter --;
			}
			while (counter2 > 0 && tempMoviee[counter2] == ' ') {
				counter2 --;
			}
			if (tempMover[counter] == tempMoviee[counter2] && counter2 != 3) {
				char c = tempMover[counter];
				tempMover[counter] = ' ';
				tempMoviee[counter2 + 1] = c;
			}
			else if (tempMoviee[counter2] == ' ' && counter2 != 3) {
				char c = tempMover[counter];
				tempMover[counter] = ' ';
				tempMoviee[counter2] = c;
			}else {
				if ( counter2 == 3) {
					System.out.println("Cannot move this box to that row (Row is full)");
				}else {
					System.out.println("Cannot move this box to that row (boxes don't match)");
				}			}
			counter = 3;
			while (counter >= 0) {
				System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
				         + " *       *      *       *      *       *      *       *      *       *\n"
				         + " *   " + row1[counter] +"   *      *   "+ row2[counter] +"   *      *   " +row3[counter]+ "   *      *   " +row4[counter]+ "   *      *   "  +row5[counter] + "\n"
				         + " *       *      *       *      *       *      *       *      *       *\n"
			          	 + " * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
				         + "");
				counter --;
			}
		
			if (a == 8 || b == 8) {
				System.out.println("New arrangement: ");
				fiveRows();
				counter = 0;
				//Same reason as before
				for (int i = 0; 4 > i; i ++) {
					row1[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row2[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row3[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row4[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row5[counter] = ' ';
					counter ++;
				}
			}
			else if (a == 9 || b == 9) {
				System.out.println("Starting from the beginning");
				row1 = saveRow1;
				row2 = saveRow2;
				row3 = saveRow3;
				row4 = saveRow4;
				row5 = saveRow5;
				counter = 3;
				while (counter >= 0) {
					System.out.println(" * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + " *       *      *       *      *       *      *       *      *       *\n"
					         + " *   " + row1[counter] +"   *      *   "+ row2[counter] +"   *      *   " +row3[counter]+ "   *      *   " +row4[counter]+ "   *      *   "  +row5[counter]+ "\n"
					         + " *       *      *       *      *       *      *       *      *       *\n"
				          	 + " * * * * *      * * * * *      * * * * *      * * * * *      * * * * *\n"
					         + "");
					counter --;
				}
	}
	counter = 0;
	if (a == 7 && b == 7) {
				for (int i = 0; 4 > i; i ++) {
					row1[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row2[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row3[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row4[counter] = ' ';
					counter ++;
				}
				counter = 0;
				for (int i = 0; 4 > i; i ++) {
					row5[counter] = ' ';
					counter ++;
				}
			}
}
	}
	//This method tells the user the instructions
	//It is taking no conditions
	//After this method is called the user should know the rules of the game
	public static void rules() {
		Scanner input = new Scanner(System.in);
		System.out.println("The rules of this game are simple!:\n\n-The goal of this game is to stack the boxes in order\n-You can only move the boxes that are at the top of the stack\n-You can only stack up to 4 boxes in a pile\n-You can only stack boxes of the same kind on top of each other\n-That's all the rules for now, if you need more help try the tutorial\nYou are going back to the main menu now");
		System.out.println("\n----------------------------------------\n"
				+ "*Press enter to continue*");
		String a = input.nextLine();
}	
}



