public class Main {
    public static void main(String[] args){
        Book s1=new StoryBook("NAFIZ","FOUAD","JISAN",10,5,"LIFE");
        Book s2=new StoryBook("NAYEM","HUMAYON","REZA",25,10,"LESSON");
        Book t1=new TextBook("SABIT","HASAN","SAKIL",20,15,9);
        Book t2=new TextBook("BISHAL","SEIKH","ARAFAT",30,20,8);

        BookShop Shop=new BookShop("AIUB SHOP");

        Shop.insertBook(s1);
        Shop.insertBook(s2);
        Shop.insertBook(t2);
        Shop.insertBook(t1);
        Shop.removeBook(s1);
        Shop.removeBook(t2);

        System.out.println("ALL BOOK");
        Shop.showAllBooks();

        System.out.println("SEARCHING FOR 'NAYEM':");

        Book result=Shop.searchBook("NAYEM");
        if (result!=null)result.showDetails();
    }
}