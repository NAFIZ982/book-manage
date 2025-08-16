public class StoryBook extends Book{
    private String category;

    StoryBook(){}

    StoryBook(String isbn,String bookTitle,String authorName,double price,int availableQuantity,String category){
        super(isbn, bookTitle, authorName, price, availableQuantity);
        this.category=category;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    public void showDetails(){
        System.out.println("NAME:"+getIsbn());
        System.out.println("TITLE:"+getBookTitle());
        System.out.println("AUTHOR:"+getAuthorName());
        System.out.println("PRICE:"+getPrice());
        System.out.println("QUANTITY:"+getAvailableQuantity());
        System.out.println("CATEGORY:"+category);
    }
}
