package BLL;

import Beans.Db_productinfo;
import utils.DBHelper;

import java.util.ArrayList;


public class ProductInfoBLL {
    public static ArrayList<Db_productinfo> getAllProductInfos() throws ClassNotFoundException, InstantiationException, IllegalAccessException {
        ArrayList<Db_productinfo> prod =
                (ArrayList<Db_productinfo>) DBHelper.<Db_productinfo>selectData("db_productinfo",new Db_productinfo());
        return prod;
    }

    public Db_productinfo GetProductInfoByCode(String code) throws IllegalAccessException, ClassNotFoundException, InstantiationException// a code can only get one product.
    {
        ArrayList<Db_productinfo> prod =
                (ArrayList<Db_productinfo>) DBHelper.<Db_productinfo>selectData("db_productinfo where product_Code = '"+code+"'",new Db_productinfo());
        if (prod.size()==0)
            return null;
        else
            return prod.get(0);
    }
    /*public Db_productinfo GetProductAmountByCode(String code) throws IllegalAccessException, ClassNotFoundException, InstantiationException// a code can only get one product.
    {
        ArrayList<Db_productinfo> prod1 =
                (ArrayList<Db_productinfo>) DBHelper.<Db_productinfo>selectData("db_productinfo where product_Code = '"+code+"'",new Db_productinfo());
        if (prod1.size()==0)
            return null;
        else
            return prod1.get(0);
    }*/
}
