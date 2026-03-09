package mylab.library.entity;

public class Book {
	private String title;
	private String author;
	private String isbn;
	private int publishYear;
	private boolean isAvailable;
	
	public Book() {
		this.isAvailable = true;
	}
	
	public Book(String title, String author, String isbn, int publishYear) {
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.publishYear = publishYear;
		this.isAvailable = true;
	}
	//setter
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setAuthor(String author) {
		this.author = author;
	}
	
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	public void setPublishYear(int publishYear) {
		this.publishYear = publishYear;
	}
	
	public boolean isAvailable() {
		return isAvailable;
	}
	
	//getter
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public String getIsbn() {
		return isbn;
	}
	
	public int getPublishYear() {
		return publishYear;
	}
	
	public boolean getIsAvailable() {
		return isAvailable;
	}
	
	//도서 대출 메서드
	public boolean checkOut() {
		if (isAvailable) {
            // 1. 대출 가능한 경우
            isAvailable = false; // 상태 변경
            return true;         
        } else {
            // 2. 이미 대출 중인 경우
            return false;        
        }
	}
	
	public void returnBook() {
		this.isAvailable = true;
	}
	
	@Override
	public String toString() {
		return String.format("책 제목 : %s, 저자: %s, ISBN : %s, 출판년도 : %d, 대출 가능 여부 : %b", title, author,
				isbn, publishYear, isAvailable);
	}
	
}
