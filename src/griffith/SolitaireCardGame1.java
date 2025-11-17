package griffith;
import java.util.Random;
import java.util.Scanner;

//			Student Name: Paakhi Agrawala 		Student Number: 3167352			Course: Computer Science BSc.(Hons)

public class SolitaireCardGame1 {
	
	//Declaring global variables and global constants
	
    private static final Scanner myScanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static int languageChoice = 1;  // Default: 1 (English)
    
    //Constants
    
    //ANSI CODES for color
    public static final String RED = "\u001B[1;31m";
    public static final String YELLOW = "\u001B[1;33m";
    public static final String CYAN = "\u001B[1;36m";
    public static final String GREEN = "\u001B[1;32m";
    public static final String MAGENTA = "\u001B[1;35m";
    public static final String BLUE = "\u001B[1;34m";
    public static final String WHITE = "\u001B[1;37m";
    public static final String RESET = "\u001B[0m";
    
    
    private static final String[] SUITS = {"Hearts", "Diamonds", "Clubs", "Spades"};
    private static final String[] RANKS = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};
    private static final int[] VALUES = {2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 11};

    //HIGHER OR LOWER
    private static int gamesPlayedHL = 0;
    private static int gamesWonHL = 0;
    private static int gamesLostHL = 0;
    private static int creditsHL = 100;
    
    //BLACKJACK
	private static int gamesPlayedBj = 0;
    private static int gamesWonBj = 0;
    private static int gamesLostBj = 0;
    private static int creditsBj = 100;
    
    
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	
		String[] languages = {"English", "Español", "हिंदी"};							//Creating Array for Languages
        String[][] messages = {
                {"Welcome to Solitaire!", "Choose your language:", "Choose a game:", "1. Higher or Lower \n2. Blackjack", "You have chosen to play", "Goodbye!"},
                {"¡Bienvenido a Solitaire!", "Elija su idioma:", "Elija un juego:", "1. Más alto o más bajo \n2. Blackjack", "Has elegido jugar", "¡Adiós!"},
                {"सोलिटेयर में आपका स्वागत है!", "अपनी भाषा चुनें:", "एक खेल चुनें:", "1. ऊँचा या नीचा  \n2. ब्लैकजैक", "आपने खेलने के लिए चुना है", "अलविदा!"}
            };																		//Creating Array for Messages in different languages
        
        String[] games = {"Higher or Lower", "Blackjack"};							//Game options
		
      

        while(true) {
        	//Animated banner
        	printBanner();
        	
            //Exception handling: if user inputs non integer value

        	try {
                Thread.sleep(500);		//for smooth animation
            	System.out.println(MAGENTA+ "Choose your language:" + RESET);
                Thread.sleep(500);		//for smooth animation
                System.out.println("1. English\n2. Español\n3. हिंदी");
                
                int languageChoice = myScanner.nextInt();								//Accepting input from user; (-1) because index starts from zero
                myScanner.nextLine();		// consume newline; it consumes the newline character (\n) that is generated when the user presses "Enter" after entering the input
                
                if (languageChoice-1 < 0 || languageChoice-1>=languages.length) {		//checking if the user has inputed an acceptable input
                    System.out.println("Invalid choice. Exiting...");
                    continue;		//Restarting loop
                }

                // Messages in selected languages (traversing through the array)
                String[] selectedMessages = messages[languageChoice-1];
                
                //Exception handling: If user inputs a non integer value when choosing a game
                
                try {
                	System.out.println(MAGENTA+ selectedMessages[2] +RESET);		//Choose a game:
                    System.out.println(CYAN+ selectedMessages[3]+ RESET);		//1.Higher or Lower		2.Blackjack
            		
                    
            		int gameChoice = myScanner.nextInt();
                    myScanner.nextLine(); // consume newline

            		if (gameChoice < 0 || gameChoice>=games.length+1) {					//If user has inputed an invalid choice
                        System.out.println("Invalid choice. Exiting...");
                        continue;		//Restarting loop
                    }
            		
            		switch (gameChoice) {
            		case 1:																//If user selected option 1
            			System.out.println(selectedMessages[4] + " Higher or Lower");	//You have chosen to play Higher or Lower
            			higherOrLower(languageChoice);									//Calling the function
            			
            			System.out.println(GREEN + messages[23] + RESET);		//Asking the user if they wish to play another game
            			String playChoice = myScanner.nextLine().toLowerCase();			//Accepting input from user
            			if (playChoice.equals("yes")|| playChoice.equals("y")) {		//If yes
            				continue;													//Restart loop
            			}
            			else {															//If no
            		        System.out.println(CYAN+ messages[1]+ RESET); 				// "Goodbye!"
            				break;														//End loop
            			}
            		case 2:																//If user selected option 2
            			System.out.println(selectedMessages[4] + " Blackjack");			//You have chosen to play Blackjack
            			blackjack(languageChoice);										//Calling the function
            			
            			System.out.println(GREEN+ messages[23] + RESET);				//Asking the user if they wish to play another game
            			String playChoiceBJ = myScanner.nextLine().toLowerCase();		//Accepting input from user
            			if (playChoiceBJ.equals("yes")|| playChoiceBJ.equals("y")) {	//If yes
            				continue;													//Restart loop
            			}
            			else {															//If no
            		        System.out.println(CYAN+ messages[1]+ RESET); 				// "Goodbye!
            				break;														//End loop
            			}
            		}
                }
                catch (Exception e) {													//Exception for choosing game
                	//System.out.println("Please enter a valid number!");
                }
            }
        	
            catch (Exception e) {														//Exception for choosing language
            	System.out.println("Enter a valid numnber");
                myScanner.nextLine();		//consume new line
            }
        	
        }
        
}
	
	//Declaring functions
	
	//Banner function
	
	public static void printBanner()throws InterruptedException {
    	System.out.println(MAGENTA + "************************************");	//border
        Thread.sleep(500);														//Delays, giving it a animation effect
        System.out.println(RED + "*                                  *");		// side border
        Thread.sleep(500);														//Delays, giving animation effect

        System.out.print(YELLOW);
        for (char c : "		WELCOME TO SOLITAIRE".toCharArray()) {
            System.out.print(c);
            Thread.sleep(100);  // Adding a delay between each character for animation effect
        }
        System.out.println();
        Thread.sleep(500);			//delay
        
        System.out.println(GREEN + "*                                  *");		//border
        Thread.sleep(500);						//delay for animation effect
        System.out.println(CYAN + "************************************");		//border
        
        // Reset color after the message is printed
        System.out.print(RESET);
    	}
	
	//Higher or Lower Card Game
	public static void higherOrLower(int languageChoice) {							//Defining the function		
		
        String[] messages = getMessages(languageChoice);							//Specifying language (calling function)
        
        while(true) {																//Conditional loop
        	playGameHL(messages);													//calling the function
	        System.out.println(messages[0]); // Play again?	
	        String playAgain = myScanner.nextLine().toLowerCase();					//Accepting input from the user
	        if (!playAgain.equals("yes") && !playAgain.equals("y")) {				//If user does not want to continue
	        	break;																//End loop
	        }
        }
	    System.out.printf(MAGENTA+ messages[14], gamesPlayedHL, gamesWonHL, gamesLostHL, creditsHL + RESET); 	//Displaying the Users Statistics
	}
	
	//Game play for Higher or Lower Card Game 
    public static void playGameHL(String[] messages) {
    	
    	gamesPlayedHL++;																//increasing the number of higher-lower games played by 1
    	
	    // Generating a random starting card
        int card1 = random.nextInt(52);													//Any card between 0 and 51
        int card11 = VALUES[card1 % 13];												//Getting the cards value
	    System.out.println(GREEN + messages[21] + card11 + RESET); 						// Your card is: (initial card)
        displayCard(card1);				//ASCII display of card
        
        // Betting system
	    System.out.println(YELLOW + messages[22] + creditsHL + RESET); 					// Your current credit is: 
        System.out.println(CYAN + messages[11] + RESET); 								// Place your bet         		
        int bet = myScanner.nextInt();													//Accept input from user	
        myScanner.nextLine(); 															// Consume newline
        
        if (bet > creditsBj) {
            System.out.println(RED + messages[12] + RESET); 							// Not enough credits      
            bet = creditsBj;
        } 
        else if (bet <= 0) {
            System.out.println(RED + messages[16] + RESET); 							// Invalid bet             
            return;
        }

	    System.out.println(CYAN + messages[17] + RESET); 								// Higher or lower? (DISPLAYING)	  		
	    
	    String userChoice = myScanner.nextLine().toLowerCase(); 						// Accepting the user's guess: higher or lower		
	    
	    // Generate the next card
	    int card2 = random.nextInt(52); 												// Next card between 0 and 51
	    int card22 = VALUES[card2 % 13];	    										//Getting the value of the card

	    System.out.println(YELLOW + messages[18] + card22 + RESET); 					// The next card is:
	    displayCard(card2);			//ASCII Card
	    
	    
	    // Compare the two cards
	    
	    //if user is correct
	    if ((userChoice.equals("higher") && card22 > card11) || (userChoice.equals("lower") && card22 < card11) || (userChoice.equals("h") && card22 > card11) || (userChoice.equals("l") && card22 < card11) || (userChoice.equals("Higher") && card22 > card11) || (userChoice.equals("Lower") && card22 < card11)) {
	        System.out.println(GREEN + messages[19] + RESET); 				// You win!
	        gamesWonHL++;													//Add 1 to games won in higher or lower
	        creditsHL+=bet;													//Adding the amount of money  earned by betting to total credit
		    System.out.println(YELLOW + messages[22] + creditsHL + RESET);  // Your current credit is:
	    } 
	    //if user is wrong
	    else if ((userChoice.equals("lower") && card22 > card11) || (userChoice.equals("higher") && card22 < card11) || (userChoice.equals("l") && card22 > card11) || (userChoice.equals("h") && card22 < card11) || (userChoice.equals("Lower") && card22 > card11) || (userChoice.equals("Higher") && card22 < card11)) {
	        System.out.println(RED + messages[20] + RESET); 				// You lose!
	        gamesLostHL++;													//Add 1 to games lost in higher or lower
	        creditsHL-=bet;													//Subtracting the amount of money lost in betting from the total credit
		    System.out.println(YELLOW + messages[22] + creditsHL + RESET);  // Your current credit is:

	    }
	    //if it's a draw 
	    else {
	    	System.out.println("DRAW!");
	    }
	}

	// Blackjack Card Game
	public static void blackjack(int languageChoice) {											//Defining the function
        String[] messages = getMessages(languageChoice);
        System.out.println(languageChoice);
        
        try {
        	System.out.println(messages[10]); 													// "Choose difficulty"
            System.out.println("1. Easy\n2. Normal\n3. Hard");
            int difficulty = myScanner.nextInt();												//Accepting input from user
            myScanner.nextLine(); // consume newline
            
            while (true) {																		//Conditional loop
            	playGame(messages, difficulty);													//Calling the function
    	        System.out.println(messages[0]); // "Play again?"
    	        String playAgain = myScanner.nextLine().toLowerCase();							//Accepting input from user and converting it to lower case
    	        if (!playAgain.equals("yes") && !playAgain.equals("y")) {						//If user does not wish to continue
    	        	break;																		//End loop
    	        }
            }
    	    System.out.printf(MAGENTA + messages[14], gamesPlayedBj, gamesWonBj, gamesLostBj, creditsBj+RESET); // Statistics
    	}			
        //If user did not input correct integer when choosing difficulty
        catch(Exception e) {
        	System.out.println("Enter valid number please");
        }
	}
        
	
	//Blackjack Card Game Working
	public static void playGame(String[] messages, int difficulty) {						//Defining the function
        gamesPlayedBj++;																	//Adding 1 to the number of blackjack games played

        int playerScore = 0;
        int dealerScore = 0;

        System.out.println(GREEN + messages[2] + RESET); // "Your cards:"
        for (int i = 0; i < 2; i++) {														//loop runs two times, giving two random cards from the deck
            int card = random.nextInt(52);
            playerScore += VALUES[card % 13];												//calculating the score; We take the number of the card (randomly generated between 0 and 51) and modulus by 13 to get its rank (index) in the array of values, from there we get the actual value of the card and can add it to the players score (index 0 is 2, index 9, 10, 11 have value of 10 and signify jack, queen and king, index 12 is ace and has a value of 11)
            displayCard(card);																//Calling the function (ASCII Cards)
        }
        
        System.out.println(YELLOW + messages[3] + playerScore + RESET); 					// "Your score:"
        
        try {																				//In case user inputs invalid value for betting
        	// Betting system
            System.out.println(CYAN + messages[11] + RESET);					 			// "Place your bet"
            int bet = myScanner.nextInt();													//Accepting input from the user
            myScanner.nextLine(); // consume newline
            
            if (bet > creditsBj) {															//If amount bet is more than users credit
                System.out.println(RED + messages[12] + RESET); 							// "Not enough credits"
                bet = creditsBj;															//Bet = all the amount in credit
            } 
            else if (bet <= 0) {															//If amount bet is less than or equal to 0
                System.out.println(RED + messages[16] + RESET); 							// Invalid bet	
                return;
            }
            
            // Dealer's turn (adjusted for difficulty)
            while (dealerScore < (difficulty == 3 ? 19 : 17)) {								//Dealer will keep drawing cards until they reach their target score. target score = 19 if difficulty = 3, else target score = 17
                int card = random.nextInt(52);
                dealerScore += VALUES[card % 13];
            }
            
            // Player's turn
            while (playerScore < 21) {																		//While players score is less than 21
                System.out.println( MAGENTA + messages[4] + RESET); 										// "Hint, Cheat, Hit or stay?"
                String choice = myScanner.nextLine().toLowerCase();											//Accepting users input and converting it to lower case

                if (choice.equals("hint") || choice.equals("pista") || choice.equals("हिंट")) {				// if user chooses hint
                    System.out.println(CYAN + messages[13] + (playerScore < 17 ? "hit" : "stay") + RESET);  // if players score is less than 17, display "hit:, else display "stay"
                    continue;
                } 
                else if (choice.equals("cheat")|| choice.equals("hacer trampa") || choice.equals("चीट")) {	//if user chooses cheat
                    System.out.println(YELLOW + messages[15] + RESET); 										// "Cheat mode activated"
                    System.out.println(BLUE + messages[6] + dealerScore + RESET); 							// "Dealer's score:"
                    continue;
                }
                else if (choice.equals("stay") || choice.equals("s") || choice.equals("रुकना")) {				//if user chooses stay
                    break;																					//End loop
                } 
                else {																						//if user inputs invalid value
                	System.out.println("Please enter a valid choice");
                }
                
                int card = random.nextInt(52);																//Generating random card between 0 and 51
                playerScore += VALUES[card % 13];															//Adding the value of the card to the score of the player
                displayCard(card);																			//calling function; ASCII card
                System.out.println(YELLOW + messages[3] + playerScore + RESET); 							// "Your score:"
            }

            if (playerScore > 21) {																			//If players score is more than 21
            	System.out.println(BLUE + messages[6] + dealerScore + RESET); 								// "Dealer's score:"
                System.out.println(RED + messages[5] + RESET);												// "Bust!"
                gamesLostBj++;																				//Add 1 to blackjack games lost
                creditsBj -= bet;																			//Minus bet amount from total credit
                return;
            }

            // Determine winner
            if (dealerScore > 21 || playerScore > dealerScore) {											//If dealers score is more than 21 or players score is more than dealers score
            	System.out.println(BLUE + messages[6] + dealerScore + RESET); 								// "Dealer's score:"
                System.out.println(GREEN + messages[7] + RESET); 											// "You win!"
                gamesWonBj++;																				//Add 1 to blackjack games won
                creditsBj += bet;																			//Add bet amount to total credit
            } 
            else if (playerScore == dealerScore) {															//If dealers score is equal to players score
            	System.out.println(BLUE + messages[6] + dealerScore + RESET);				 				// "Dealer's score:"
                System.out.println(YELLOW + messages[8] + RESET); 											// "Draw!"
            } 
            else {																							//If player loses, player score is more than 21 or player score is less than dealers score
            	System.out.println(BLUE + messages[6] + dealerScore + RESET);							 	// "Dealer's score:	"
                System.out.println(RED + messages[9] + RESET); 												// "Dealer wins!"
                gamesLostBj++;																				//Add 1 to blackjack games lost
                creditsBj -= bet;																			//Minus bet amount from total credit
            }
        }
        catch (Exception e) {																				//If user inputs an invalid betting value
        	System.out.println("Please enter a valid numerical value.");
        }
        
    }
	
	
	//Displaying Cards in console
	public static void displayCard(int cardIndex) {										//Defining the function
	
		//Defining variables
		String suit = SUITS[cardIndex / 13];
	    String rank = RANKS[cardIndex % 13];
	    
	    // Using Unicode symbols for the suits
	    String suitSymbol = "";
	    String suitColor = WHITE;  // Default color 
	    
	    if (suit.equals("Hearts")) {							//If suit is Heart			
	    	suitSymbol = "♥";									//Assigning symbol
	        suitColor = RED;  									//Red color
	    } 
	    else if (suit.equals("Diamonds")) {						//If suit is Diamonds
	    	suitSymbol = "♦";									//Assigning symbol
	        suitColor = RED;    								//Red color
	    } 
	    else if (suit.equals("Clubs")) {						//If suit is CLubs
	    	suitSymbol = "♣";									//Assigning symbol
	    	suitColor = GREEN;  								//Green color
	    } 			
	    else if (suit.equals("Spades")) {						//If suit is Spades
	    	suitSymbol = "♠";									//Assigning symbol
	        suitColor = BLUE;  									//Blue color
	    }
	      
	    if (rank.equals("Queen")) {								//If rank is Queen
	    	rank = "Q";	 										//On the card it will show "Q"
	    }
	    else if (rank.equals("King")) {							//If rank is King
	    	rank = "K";	 										//On the card it will show "K"
	    }
	    else if (rank.equals("Jack")) {							//If rank is Jack
	    	rank = "J";											//On the card it will show "J"
	    }
	    
	    String topBottomBorder = "\u001B[1;37m+--------------+\u001B[0m";		//white 
	    String middleBorder = "\u001B[1;37m|              |\u001B[0m";			//white
	    
	    // Create a visually appealing card design
	    System.out.println(topBottomBorder);
	    System.out.println("| " + suitColor + rank + (rank.length() == 1 ? "   " : "  ") + "      "  + suitSymbol + "  |"); // Top row with rank and suit symbol
	    System.out.println(middleBorder);
	    System.out.println(middleBorder);
	    System.out.println(middleBorder);
	    System.out.println(middleBorder);
	    System.out.println("|  " + suitColor+ suitSymbol + "      " + rank + (rank.length() == 1 ? "   " : "  ") + " |"); // Bottom row with rank
	    System.out.println(topBottomBorder);    
	    
	}
	

	//Output messages in different languages
	public static String[] getMessages(int languageChoice) {
        switch (languageChoice) {
            case 2: // Spanish
                return new String[] {
                    "¿Jugar de nuevo? (sí/no) (yes/no)",				// [0]
                    "¡Adiós!",											// [1]
                    "Tus cartas son:",									// [2]
                    "Tu puntaje es: ",									// [3]
                    "Pista, Hacer trampa, ¿Pedir o quedarse?",			// [4]
                    "¡Te pasaste!",										// [5]
                    "El puntaje del crupier es: ",						// [6]
                    "¡Ganaste!",										// [7]
                    "¡Empate!",											// [8]
                    "¡El crupier gana!",								// [9]
                    "Elige la dificultad:",								// [10]
                    "Coloca tu apuesta:",								// [11]
                    "No tienes suficientes créditos. Apostando todo.",	// [12]
                    "Sugerencia: Deberías ",							// [13]
                    "Estadísticas: Juegos jugados: %d, Ganados: %d, Perdidos: %d, Créditos: %d\n",			// [14]
                    "¡Modo trampa activado!",							// [15]
                    "Apuesta no válida.",								// [16]
                    "¿Será la siguiente carta más alta o más baja? (Más alta / Más baja) (higher/lower)",	// [17]
                    "El valor de tu carta es",							// [18]
                    "¡Ganaste!",										// [19]
                    "¡Perdiste!",										// [20]
                    "El valor de la siguiente carta es",				// [21]
                    "Tu crédito actual es:",							// [22]
                    "¿Te gustaría reiniciar y jugar otra partida de solitario?"								// [23]
                };
                
            case 3: // Hindi
                return new String[] {
                    "फिर से खेलें? (हाँ/नहीं) (yes/no)",		// [0]
                    "अलविदा!",							// [1]
                    "आपके कार्ड हैं:",						// [2]
                    "आपका स्कोर है: ",						// [3]
                    "चुनें: हिंट, चीट, हिट करें या रुकें?",			// [4]
                    "आप हार गए!",						// [5]
                    "डीलर का स्कोर है: ",					// [6]
                    "आप जीते!",							// [7]
                    "ड्रा!",								// [8]
                    "डीलर जीता!",							// [9]
                    "कठिनाई चुनें:",							// [10]
                    "अपनी शर्त लगाएं:",						// [11]
                    "पर्याप्त क्रेडिट नहीं हैं। पूरी राशि लगा रहे हैं।",	// [12]
                    "सुझाव: आपको ",						// [13]
                    "आँकड़े: खेले गए खेल: %d, जीते: %d, हारे: %d, क्रेडिट्स: %d\n",		// [14]
                    "चीट मोड सक्रिय!",			// [15]
                    "अमान्य शर्त।",				// [16]
                    "क्या अगली पत्ते की कीमत अधिक होगी या कम? (अधिक / कम) (h/l)", 	// [17]
                    "अगली पत्ते का मूल्य है ",		// [18]
                    "आप जीत गए!",			// [19]
                    "आप हार गए!",			// [20]
                    "आपके पत्ते का मूल्य है ",		// [21]
                    " आपका वर्तमान क्रेडिट है "	,	// [22]
                    "क्या आप पुनः प्रारंभ करना चाहेंगे और एक और सोलिटेयर खेलना चाहेंगे?",		//[23]
                };
                
            default: // English
                return new String[] {
                    "Play again? (yes/no)", 					// [0]
                    "Goodbye!",									// [1]
                    "Your cards are:",							// [2]
                    "Your score is: ",							// [3]
                    "Choose: Hint, Cheat, Hit or stay?",		// [4]
                    "Bust!",									// [5]
                    "Dealer's score is: ",						// [6]
                    "You win!",									// [7]
                    "Draw!",									// [8]
                    "Dealer wins!",								// [9]
                    "Choose difficulty:",						// [10]
                    "Place your bet:",							// [11]
                    "Not enough credits. Betting all.",			// [12]
                    "Hint: You should ",						// [13]
                    "Statistics: Games Played: %d | Won: %d | Lost: %d | Credits: %d\n",	// [14]
                    "Cheat mode activated!",					// [15]
                    "Invalid bet.",								// [16]
                    "Will the next card be higher or lower? (Higher/Lower).",			// [17]
                    "The value of the next card is: ",			// [18]
                    "You win!",									// [19]
                    "You lose!",								// [20]
                    "The value of your card is: ",				// [21]
                    "Your current credit is: ",					// [22]
                    "Would you like to restart and play another solitaire game?"		// [23]
                };
        }
	}
		
}
