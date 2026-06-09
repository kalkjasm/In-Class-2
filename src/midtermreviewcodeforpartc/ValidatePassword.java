/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermreviewcodeforpartc;


/**
 *
 * @author jasmine June 2026
 */
public class ValidatePassword {
    private final int minimum_length=8; //defining the attribute minimu_length, so that it makes it flexible to modifications.
    private boolean satisfiesMinimumLength(String password){    //This is to check that the length of password is atleast  equal to minimum length required.
        return password.length() >= minimum_length;
    }
    private boolean containsSpecialCharacter(String password){
        for(int i=0;i<password.length(); i++)   //loops throgh each alphabet of the 'password' entered by the user.
            {
                if(!(Character.isLetterOrDigit(password.charAt(i))))  //Checks that character at specific position is a letter or digit.
                    
                {
                    return true; //Returns true if their is atleast one special character.
                }
            }
        return false; //Returns false otherwise.
             
    }
    public boolean validatesPassword(String password){      //This is what tells if password is valid or not.
        return satisfiesMinimumLength(password) && containsSpecialCharacter(password);
    }
}
