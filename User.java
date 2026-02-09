/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import java.util.Scanner;

/**
 *
 * @author lenovo
 */
public class User {
    private int _id;
    private String _name;
    private String _lastname;
    private String _email;
    
    public int getId() {
        return _id;
    }

    public String getName() {
        return _name;
    }

    public String getLastname() {
        return _lastname;
    }

    public String getEmail() {
        return _email;
    }
    public void setId(int _id) {
        this._id = _id;
    }

    public void setName(String _name) {
        this._name = _name;
    }

    public void setLastname(String _lastname) {
        this._lastname = _lastname;
    }

    public void setEmail(String _email) {
        this._email = _email;
    }
   
    public User(){
    _id = 0;
    _name ="";
    _lastname ="";
    _email ="";
    }

    public User(int _id, String _name, String _lastname, String _email) {
        this._id = _id;
        this._name = _name;
        this._lastname = _lastname;
        this._email = _email;
    }
    public User SaisiUser(){
    Scanner sc= new Scanner(System.in);
    System.out.println("Entrer les informations de l'utilisateur");
    System.out.println("Donner le nom de l'utilisateur");
    _name=sc.nextLine();
    System.out.println("Donner le prenom de l'utilisateur");
    _lastname=sc.nextLine();
    System.out.println("Donner l'email de l'utilisateur");
    _email=sc.nextLine();
    return this;
    }
    public void showUser(){
        System.out.println(_id + " "+ _name+ " "+_lastname+ " "+_email);
    }

    public User SaisieUser() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
 