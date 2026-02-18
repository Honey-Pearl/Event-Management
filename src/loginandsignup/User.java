
package loginandsignup;


public class User {
    private static int userID;
    private static String Role;
    
    
    public static void setUserID(int id){
        userID=id;
    }
    
    public static int getUserID(){
        return userID;
    }
    
    public static void setRole(String role){
        Role = role;
    }
    
    public static String getRole(){
        return Role;
}
}

   