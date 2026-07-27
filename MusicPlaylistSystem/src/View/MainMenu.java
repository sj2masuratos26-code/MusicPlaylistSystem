/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import controller.ArtistController;
import java.util.Scanner;

public class MainMenu {

    Scanner input = new Scanner(System.in);

    ArtistController controller = new ArtistController();

    public void start(){

        int choice;

        do{

            System.out.println("\n===== ARTIST MENU =====");
            System.out.println("1. Add Artist");
            System.out.println("2. View Artists");
            System.out.println("3. Update Artist");
            System.out.println("4. Delete Artist");
            System.out.println("5. Exit");

            System.out.print("Choice: ");
            choice = input.nextInt();

            switch(choice){

                case 1:

                    System.out.print("Artist ID: ");
                    int id=input.nextInt();

                    input.nextLine();

                    System.out.print("Artist Name: ");
                    String name=input.nextLine();

                    controller.addArtist(id,name);

                    break;

                case 2:

                    controller.viewArtists();

                    break;

                case 3:

                    System.out.print("Artist ID: ");
                    id=input.nextInt();

                    input.nextLine();

                    System.out.print("New Name: ");
                    name=input.nextLine();

                    controller.updateArtist(id,name);

                    break;

                case 4:

                    System.out.print("Artist ID: ");
                    id=input.nextInt();

                    controller.deleteArtist(id);

                    break;

            }

        }while(choice!=5);

    }

}