package Helper;

import android.content.Context;
import android.widget.Toast;

import java.util.ArrayList;

import Domain.FoodDomain;
import Interface.ChangeNumberItemsListener;

public class ManagementCart {
    private Context context;
    private TinyDB tinyDB;

    public ManagementCart(Context context){
        this.context = context;
        this.tinyDB = new TinyDB(context);
    }

    public void insertFood(FoodDomain item){
        ArrayList<FoodDomain> listFood = getListCart();
        boolean existAlready = false;
        int n=0;
        for (int i=0; i<listFood.size(); i++){
            if(listFood.get(i).getTitle().equals(item.getTitle())){
                existAlready = true;
                n = i;
                break;
            }
        }
        if(existAlready){
            listFood.get(n).setNummberInCart(item.getNummberInCart());
        }
        else {
            listFood.add(item);
        }
        tinyDB.putListObject("cartList",listFood);
        Toast.makeText(context, "Added to the Cart", Toast.LENGTH_SHORT).show();
    }

    public ArrayList<FoodDomain> getListCart() {
        return tinyDB.getListObject("cartList");
    }

    public void plusNumberFood(ArrayList<FoodDomain> listFood, int position, ChangeNumberItemsListener changeNumberItemsListener){
        listFood.get(position).setNummberInCart(listFood.get(position).getNummberInCart() + 1);
        tinyDB.putListObject("CartList", listFood);
        changeNumberItemsListener.changed();
    }

    public void minusNumberFood(ArrayList<FoodDomain> listFood, int position, ChangeNumberItemsListener changeNumberItemsListener){
        if (listFood.get(position).getNummberInCart() == 1){
            listFood.remove(position);
        }
        else{
            listFood.get(position).setNummberInCart(listFood.get(position).getNummberInCart() - 1);
        }
        tinyDB.putListObject("CartList", listFood);
        changeNumberItemsListener.changed();
    }


    public double getTotalFee(){
        ArrayList<FoodDomain> listFood = getListCart();
        double fee = 0;
        for(int i =0; i<listFood.size(); i++){
            fee = fee + (listFood.get(i).getFee() * listFood.get(i).getNummberInCart());
        }
        return fee;
    }
}
