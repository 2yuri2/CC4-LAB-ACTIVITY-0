
package labactivity.learningcontract;

import java.util.Scanner;
public class LearningContract {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        String line = "===============================================";
        boolean state = true;
        
        
        String[] e = {
            "To learn the core fundamentals of algorithms and data structure.",
            "To build the essential skill in understanding and creating algorithms.",
            "To apply data structures such stacks, arrays, and heaps on our projects.",
            "To equip us the knowledge that is important when we will gonna join to the work force.",
            "Lastly I expect this subject to be fun and challenging."
        };
        
        
        String[] c = {
            "Actively participate in the class and also in the group works.",
            "Show respect to my instructor and with my peers.",
            "Follow the classroom rules and regulation.",
            "Help my classmates in times of needs.",
            "Help to create a positive environment in the class."
        };
        
        
        String[] m = {
            "My family.",
            "My dreams.",
            "To build my skills.",
            "To grow as a person.",
            "To secure a good future."
        };
        String[] h = {
            "Short attention span.",
            "Stress and pressure.",
            "Procrastination.",
            "Distractions.",
            "Negative thoughts."};
        
        while(state){
            int count = 1;
            System.out.println("HI THERE WELCOME TO MY LEARNING CONTRACT");
            System.out.println("CREATED BY: JIMENEZ, DAVE YURI I.");
            System.out.println(line);
            System.out.println("[1] PRESS 1 TO VIEW MY EXPECTATION.\n[2] PRESS 2 TO VIEW MY CONTRIBUTION.\n[3] PRESS 3 TO VIEW MY MOTIVATION.\n[4] PRESS 4 TO VIEW MY HINDRANCE.\n[5] PRESS 5 TO CLOSE THE PROGRAM.");
            System.out.print("USER ANSWER: ");
            String user = input.nextLine();
            System.out.println("");
            
            
            switch (user) {
                case "1": 
                    System.out.println("EXPECTATIONS");
                    System.out.println(line);
                    
                    for(String ans: e){
                        System.out.println(count + ". "+ ans);
                        count++;
                    }
                    
                    System.out.println(line);
                    System.out.println("");
                    break;
                
                case "2" : 
                    System.out.println("CONTRIBUTION");
                    System.out.println(line);
                    
                    for(String ans: c){
                        System.out.println(count + ". "+ ans);
                        count++;
                    }
                    
                    System.out.println(line);
                    System.out.println("");
                    break;
                    
                case "3" :
                    System.out.println("MOTIVATION");
                    System.out.println(line);
                    
                    for(String ans: m){
                        System.out.println(count + ". "+ ans);
                        count++;
                    }
                    
                    System.out.println(line);
                    System.out.println("");
                    break;
                
                case "4" : {
                    System.out.println("HINDRANCES");
                    System.out.println(line);
                    
                    for(String ans: h){
                        System.out.println(count + ". "+ ans);
                        count++;
                    }
                    
                    System.out.println(line);
                    System.out.println("");
                    break;
                }
                   
                default : 
                    if(user.equalsIgnoreCase("5")) {
                        System.out.println("Program will now clossing");
                        input.close();
                        state = false;
                    }else{
                        System.out.println("INVALID INPUT: KINDLY INPUT NUMBERS FROM 1-5.");
                    }
                
            } 
        }
    }
}
