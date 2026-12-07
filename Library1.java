
class Book{
private int bookId;
private String bookName;
private boolean available;

Book(int bookId,String bookName){
this.bookId=bookId;
this.bookName=bookName;
this.available=true;
}

public int getBookId(){
return bookId;
}

public String getBookName(){
return bookName;
}

public boolean isAvailable(){
return available;
}

public void setAvailable(boolean available){
this.available=available;
}
}

class Member{
private int memberId;
private String memberName;

Member(int memberId,String memberName){
this.memberId=memberId;
this.memberName=memberName;
}

public int getMemberId(){
return memberId;
}

public String getMemberName(){
return memberName;
}
}

class Library{

void borrowBook(Book book,Member member){
if(book.isAvailable()){
book.setAvailable(false);
System.out.println(member.getMemberName()+" borrowed "+book.getBookName());
}
else{
System.out.println("Sorry! "+book.getBookName()+" is already issued.");
}
}

void returnBook(Book book,Member member){
if(!book.isAvailable()){
book.setAvailable(true);
System.out.println(member.getMemberName()+" returned "+book.getBookName());
}
else{
System.out.println("This book is not issued.");
}
}

void displayBook(Book book){
System.out.println("Book ID: "+book.getBookId());
System.out.println("Book Name: "+book.getBookName());
System.out.println("Availability: "+(book.isAvailable()?"Available":"Issued"));
System.out.println("----------------------");
}
}

class Library1{
public static void main(String[] args){

Book b1=new Book(101,"Java Programming");
Book b2=new Book(102,"Python Programming");

Member m1=new Member(1,"Ravi");
Member m2=new Member(2,"Kiran");

Library library=new Library();

library.displayBook(b1);

library.borrowBook(b1,m1);
library.borrowBook(b1,m2);

library.displayBook(b1);

library.returnBook(b1,m1);

library.displayBook(b1);

library.displayBook(b2);
}
}