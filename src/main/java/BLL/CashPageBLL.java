package BLL;

import Beans.Db_casher;
import Beans.Db_productinfo;
import javafx.util.Pair;

public class CashPageBLL {

    public Pair<String, Db_productinfo> GetProductInfoByCode(String code)
        throws IllegalAccessException, InstantiationException, ClassNotFoundException
{
    Db_productinfo productinfo=new Db_productinfo();


    //if the productinfo is exist, the display it, or display some other message.
    ProductInfoBLL productInfoBLL=new ProductInfoBLL();

    productinfo =  productInfoBLL.GetProductInfoByCode(code);
    if(productinfo == null)
        return new Pair<String, Db_productinfo>("product not found",null);
    return new Pair<String, Db_productinfo>("product is found",productinfo);
}

    /*public Pair<String, Db_productinfo> GetProductAmountByCode(String code)
            throws IllegalAccessException, InstantiationException, ClassNotFoundException
    {
        Db_productinfo productinfo=new Db_productinfo();


        //if the productinfo is exist, the display it, or display some other message.
        ProductInfoBLL productInfoBLL=new ProductInfoBLL();

        productinfo =  productInfoBLL.GetProductAmountByCode(code);
        if(productinfo == null)
            return new Pair<String, Db_productinfo>("product not found",null);
        return new Pair<String, Db_productinfo>("product is found",productinfo);
    }
*/
    public static void updateCasherOnlineStatus(Db_casher currentcasher){
    }


}
