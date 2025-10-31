 
package model;

 /*Đây là class sử dụng để quản lý các sản phẩm trong giỏ hàng của người dùng
--Dùng để lưu thông tin và số lượng sản phẩm 
--Tính toán tổng tiền cho từng loại sản phẩm*/
public class CartItem {
    private Mobile mobile;
    private int quantity;

    public CartItem() {
    }

    public CartItem(Mobile mobile, int quantity) {
        this.mobile = mobile;
        this.quantity = quantity;
    }

    public Mobile getMobile() {
        return mobile;
    }

    public void setMobile(Mobile mobile) {
        this.mobile = mobile;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
     public double getTotalPrice(){
         return mobile.getPrice()*quantity;
     }
}
