 
package model;
 
public class User {
    private String username,password,fullName;
    private int role;//1:staff,0:user
    
    public User(){
}

    public User(String username, String password, String fullName, int role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }
    public boolean isStaff(){
        return role==1;
    }
    public boolean isUser(){
        return role==0;
    }

    @Override
    public String toString() {
        return "User{" + "username=" + username + ", password=" + password + ", fullName=" + fullName + ", role=" + role + '}';
    }
    
    
}
