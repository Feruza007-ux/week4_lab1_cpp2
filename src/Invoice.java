public class Invoice {
    private String partNumber;
    private String partDescription;
    private int quantity;
    private double priceperItem;

    public Invoice(String partNumber, String partDescription, int quantity, double priceperItem){
        this.partNumber=partNumber;
        this.partDescription = partDescription;

        if (quantity>0){
            this.quantity = quantity;
        }
        else{
            this.quantity = 0;
        }
        if(priceperItem>0.0){
            this.priceperItem=priceperItem;
        }
        else{
            this.priceperItem=0.0;
        }
    }
    public void setPartNumber(String partNumber){
        this.partNumber=partNumber;
    }
    public String getPartNumber(){
        return partNumber;
    }
    public void setDescription(String partDescription){
        this.partDescription = partDescription;
    }
    public String getPartDescription(){
        return partDescription;
    }
    public void setQuantity(int quantity){
        if(quantity>0){
            this.quantity = quantity;
        }
        else{
            this.quantity=0;
        }
    }
    public int getQuantity(){
        return quantity;
    }
    public void setPriceperItem(){
        if(priceperItem>0.0){
            this.priceperItem = priceperItem;
        }
        else{
            this.priceperItem=0.0;
        }
    }
    public double getPriceperItem(){
        return priceperItem;
    }
    public double getInvoiceAmount(){
        return quantity*priceperItem;
    }

}
