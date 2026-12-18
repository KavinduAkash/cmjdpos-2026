package lk.ijse.cmjdpos.model;

public class CartTbl {
    private int no;
    private int itemId;
    private String itemName;
    private int orderQty;
    private double itemPrice;
    private double total;

    public CartTbl() {
    }

    public CartTbl(int no, int itemId, String itemName, int orderQty, double itemPrice, double total) {
        this.no = no;
        this.itemId = itemId;
        this.itemName = itemName;
        this.orderQty = orderQty;
        this.itemPrice = itemPrice;
        this.total = total;
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getOrderQty() {
        return orderQty;
    }

    public void setOrderQty(int orderQty) {
        this.orderQty = orderQty;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(double itemPrice) {
        this.itemPrice = itemPrice;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "CartTbl{" + "no=" + no + ", itemId=" + itemId + ", itemName=" + itemName + ", orderQty=" + orderQty + ", itemPrice=" + itemPrice + ", total=" + total + '}';
    }
    
    
}
