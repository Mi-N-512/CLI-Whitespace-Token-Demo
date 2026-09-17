/*Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gamesaveragepractise;
import javax.swing.*;
import java.util.*;
import java.io.*;
/**
 *
 * @author Contributor
 */
public class GamesAveragepractise {

    /**
     * @param args the command line arguments
     * @throws java.io.FileNotFoundException
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        String hei= "Hello who are you 21";
       Scanner scan = new Scanner(hei);
       
       while(scan.hasNext()){
        System.out.println(scan.next());
       } 
        
        scan.close();
        
        
    }
    
}
