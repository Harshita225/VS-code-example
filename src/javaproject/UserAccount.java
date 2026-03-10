package javaproject;

public class UserAccount {

    static int userId;
    String username;
    String password;
    int age;
    boolean isActive;

    
    public void setAccount( Integer userId,String username, String password, int age, boolean isActive) {
        
        
    	this.userId = userId;
        this.username = username;
        this.password = password;
        this.age = age;
        this.isActive = isActive;
    }
}
