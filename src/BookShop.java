public class BookShop implements BookShopOperations {
    String name;
    Book []books=new Book[100];

    BookShop(){}

    BookShop(String name){
        this.name=name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public boolean insertBook(Book b){
        for(int i=0;i<books.length;i++){
            if(books[i]==null){
                books[i]=b;
                return true;
            }
        }
        return false;
    }
    public boolean removeBook(Book b){
        for(int i=0;i<books.length;i++){
            if(books[i]==b){
                books[i]=null;
                return true;
            }
        }
        return false;
    }
    public Book searchBook(String isbn){
        for(int i=0;i<books.length;i++){
            if(books[i]!=null&&books[i].getIsbn().equals(isbn)){
                return books[i];
            }
        }
        return null;
    }
    public void showAllBooks(){
        for(Book b:books){
            if(b!=null){
                b.showDetails();
                System.out.println("-----------------");
            }
        }
    }
}
