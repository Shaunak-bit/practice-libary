package libary;

public class Book {
    private String author;
    private int id;
    private String title;
    private int totalCopies;
    private int availableCopies;

    public Book(String author,String title,int totalCopies){
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.author = author;
        this.title = title;
    }
    public Book(String author, String title, int totalCopies, int availableCopies, int id) {
        this.id = id;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.author = author;
        this.title = title;
    }
    public int getid(){
        return id;
    }
    public String getAuthor(){
        return author;
    }
    public String getTitle(){
        return title;
    }
    public int getTotalCopies(){
        return totalCopies;
    }
    public int getAvailableCopies(){
        return availableCopies;
    }

    public boolean isAvailable(){
        if(getAvailableCopies()>0){
            return true;
        }
        return false;
    }
    public void borrowCopy(){
        if(getAvailableCopies()<=0){
            throw new IllegalStateException("There is no copy left");
        }else{
            availableCopies--;
        }
    }
    public void returnBook(){
        if(getAvailableCopies() == getTotalCopies()){
            throw new IllegalStateException("All books are there");
        }
        availableCopies++;
    }

    
}
