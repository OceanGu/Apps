package org.example;

public class UserService {
    private UserDao userDao;
    public UserService(){}
    public UserService(UserDao userDao,String str,int a) {
        this.userDao = userDao;
    }
    public void setUserDao(UserDao userDao){
        this.userDao=userDao;
    }
}
