abstract class Book{
	private int bookId;
	private String bookName;
	private boolean isIssue;
	public Book(int bookId,String bookName) {
		this.bookId=bookId;
		this.bookName=bookName;
		this.isIssue=false;
	}
	public int bookId() {
		return bookId;
	}
	public String bookName() {
		return bookName;
	}
	public boolean isIssue() {
		return isIssue;
	}
	public abstract void issueBook();
	
	public abstract void returnBook();
	
	public abstract String getName();
	
	public void getinfo() {
		System.out.println(getName()+" Id: "+ bookId+" "+this.getClass().getSimpleName()+" "+bookName);
	}
	
}

class Fiction extends Book{
	public Fiction(int id,String bookname) {
		super(id,bookname);
	}
	public String getName() {
		return "Fiction";
	}
	public void issueBook() {
		if(!isIssue()) {
			System.out.println(bookName()+" is issued");
		}
		else {
			System.out.println(bookName()+" is not issued");
		}
	}
	public void returnBook() {
		if(!isIssue()) {
			System.out.println(bookName()+" is not returned");
		}
		else {
			System.out.println(bookName()+" is not returned");
		}
	}
}

class NonFiction extends Book{
	public NonFiction(int id,String bookname) {
		super(id,bookname);
	}
	public String getName() {
		return "Non-Fiction";
	}
	public void issueBook() {
		if(!isIssue()) {
			//isIssue=true;
			System.out.println(bookName()+" is issued");
		}
		else {
			System.out.println(bookName()+" is not issued");
		}
	}
	public void returnBook() {
		if(!isIssue()) {
			System.out.println(bookName()+" is not returned");
		}
		else {
			System.out.println(bookName()+" is not returned");
		}
	}
}

class Magazine extends Book{
	public Magazine(int id,String bookname) {
		super(id,bookname);
	}
	public String getName() {
		return "Magazine";
	}
	public void issueBook() {
		if(!isIssue()) {
			//isIssue=true;
			System.out.println(bookName()+" is issued");
		}
		else {
			System.out.println(bookName()+" is not issued");
		}
	}
	public void returnBook() {
		if(!isIssue()) {
			System.out.println(bookName()+" is returned");
		}
		else {
			System.out.println(bookName()+" is not returned");
		}
	}
}

public class LibraryBookManagement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book fiction=new Fiction(1,"The Hunger Game");
		Book nonfiction=new NonFiction(2,"No LOGO");
		Book magazine=new Magazine(3,"Namma Belaku");
		
		fiction.issueBook();
		fiction.returnBook();
		
		nonfiction.issueBook();
		
		magazine.returnBook();
		
		System.out.println("-----------------------");
		fiction.getinfo();
		nonfiction.getinfo();
		magazine.getinfo();
	}

}
