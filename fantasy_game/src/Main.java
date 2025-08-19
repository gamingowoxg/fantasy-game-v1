import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args){
        int playerHp = 150;
        int bossHp = 350;
        int playerAttack;
        int bossAttack;
        String playerUsed = "";
        String bossUsed = "";
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("--FANTASY_GAME--");
        System.out.print("\n\n");

        while(playerHp != 0 && bossHp != 0){
            System.out.println("Player hp: " + playerHp);
            System.out.println("Boss hp: " + bossHp);
            System.out.print("How do you want to attack - (fireball - 1, sword - 2, arrow - 3, healing - 4): ");
            playerAttack = scanner.nextInt();
            bossAttack = random.nextInt(1, 4);

            switch(playerAttack){
                case 1 -> bossHp -= 20;
                case 2 -> bossHp -= 10;
                case 3 -> bossHp -= 15;
                case 4 -> playerHp += 25;
                default -> System.out.println("Not an option");
            }

            switch(bossAttack){
                case 1 -> playerHp -= 10;
                case 2 -> playerHp -= 20;
                case 3 -> playerHp -= 5;
            }

            if(playerHp > 150){
                playerHp = 150;
            }

            for(int i = 0; i <= 6; i++){
                System.out.println(" ");
            }

            switch(playerAttack){
                case 1 -> playerUsed = "Fireball";
                case 2 -> playerUsed = "Sword";
                case 3 -> playerUsed = "Arrow";
                case 4 -> playerUsed = "Healing";
            }

            switch(bossAttack){
                case 1 -> bossUsed = "Stomp";
                case 2 -> bossUsed = "Fist";
                case 3 -> bossUsed = "Scream";
            }

            System.out.println("Player used " + playerUsed);
            System.out.println("Boss used " + bossUsed + "\n");


            if(playerHp <= 0){
                System.out.println("\nYou lost");
                break;
            } else if(bossHp <= 0) {
                System.out.println("\nYou won");
                break;
            }
        }
    }
}
