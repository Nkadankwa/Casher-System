package BLL;

import Beans.Db_casher;

import java.util.ArrayList;

//this is the class about all the login methods
public class LoginBLL
{
    //the checking job for the user to login.
    public Db_casher Login(Db_casher newCasher)
            throws IllegalAccessException,
            InstantiationException, ClassNotFoundException
    {
        Db_casher result=null;
        boolean canLogin=false;
        ArrayList<Db_casher> cashers = new UserBLL().GetAllUsers();
        for( Db_casher c : cashers)
        {
            if(c.getCasher_Code().equals(newCasher.getCasher_Code())
                    && c.getCasher_PWD().equals(newCasher.getCasher_PWD()))
            {
                result=c;
                canLogin=true;
                break;
            }
        }
        return result;
    }
}
