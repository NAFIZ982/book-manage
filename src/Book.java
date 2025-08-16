public abstract class Book implements BookOperations {
   private String isbn;
   private String bookTitle;
   private String authorName;
   private double price;
   private int availableQuantity;

   Book(){}

    Book(String isbn,String bookTitle,String authorName,double price,int availableQuantity){
       this.isbn=isbn;
       this.bookTitle=bookTitle;
       this.authorName=authorName;
       this.price=price;
       this.availableQuantity=availableQuantity;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }
    public void addQuantity(int amount){
       availableQuantity +=amount;
    }
    public void sellQuantity(int amount){
       if(availableQuantity>=amount){
           availableQuantity-=amount;
       }
       else{
           System.out.println("NOT ENOUGH BOOKS TO SELL!");
       }
    }
    public abstract void showDetails();
}
