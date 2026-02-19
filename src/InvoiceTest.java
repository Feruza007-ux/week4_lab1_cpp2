public class InvoiceTest {
    public static void main(String[] args){
        Invoice invoice1 = new Invoice("abs","def",5,10.5);
        System.out.println("Part Number: "+invoice1.getPartNumber());
        System.out.println("Description: "+ invoice1.getPartDescription());
        System.out.println("Quantity: "+invoice1.getQuantity());
        System.out.println("Price per item: "+invoice1.getPriceperItem());

        System.out.println("Total Invoice Amount: "+ invoice1.getInvoiceAmount());
    }
}
