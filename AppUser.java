/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package appuser;

import dao.IImpleUser;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import models.User;

/**
 *
 * @author lenovo
 */
public class AppUser {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws ClassNotFoundException {
        Scanner sc= new Scanner(System.in);
        int a = 0;
        User user= new User();
        IImpleUser imp =new IImpleUser();
        boolean choice = true;
        String choix ="";
        List<User> lists= new ArrayList<>();
        System.out.println("##Bienvenue###");
        while (choice){
            a = imp.addUser(user.SaisiUser());
            System.out.println("voulez-vous continuer? O/N");
            choix= sc.nextLine();
            if (choix.equalsIgnoreCase("n")){
        }
    }
    
}}
