package BLL;

import Beans.Db_casher;
import utils.DBHelper;

import java.util.ArrayList;

//this is the class about all the business of the user
public class UserBLL
{
    private ArrayList<Db_casher> Users;//used to save all user infos in db.

    //get all the users in the db.
    public ArrayList<Db_casher> GetAllUsers() throws IllegalAccessException, ClassNotFoundException, InstantiationException
    {
        Users = (ArrayList<Db_casher>) DBHelper.<Db_casher>selectData("db_casher",new Db_casher());
        return Users;
    }
}
