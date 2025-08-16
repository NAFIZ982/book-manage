public class TextBook extends Book{
    private int standard;

    TextBook(){}

    TextBook(String isbn,String bookTitle,String authorName,double price,int availableQuantity,int standard){
        super(isbn, bookTitle, authorName, price, availableQuantity);
        this.standard=standard;
    }

    public int getStandard() {
        return standard;
    }

    public void setStandard(int standard) {
        this.standard = standard;
    }
    public void showDetails() {
        System.out.println("NAME:" + getIsbn());
        System.out.println("TITLE:" + getBookTitle());
        System.out.println("AUTHOR:" + getAuthorName());
        System.out.println("PRICE:" + getPrice());
        System.out.println("QUANTITY:" + getAvailableQuantity());
        System.out.println("STANDARD:" + standard);
    }

}
