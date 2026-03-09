package mylab.library.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Library extends Book {
	private String name;  //도서관 이름
	private List<Book> books = new ArrayList<>();
	
	public Library(String name) {
		this.name = name;
	}
	
	public void addBook(Book book) {
		this.books.add(book);
	}
	
	public Book findBookByTitle(String title) {
		return books.stream()
                .filter(book -> book.getTitle().equals(title))
                .findFirst()
                .orElse(null);
	}
	
	public Book findBooksByAuthor(String author) {
		return books.stream()
                .filter(book -> book.getAuthor().equals(author))
                .findFirst()
                .orElse(null);
	}
	
	public Book findBookByISBN(String isbn) {
		return books.stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
	}
	
	public boolean checkOutBook(String isbn) {
		return books.stream()
                // 1. ISBN이 일치하는 도서만 필터링(추출)합니다.
                .filter(book -> book.getIsbn().equals(isbn))
                // 2. 조건에 맞는 첫 번째 도서를 찾습니다.
                .findFirst()
                // 3. 도서를 찾았다면 그 객체의 checkOut()을 실행하고 결과를 반환합니다.
                //    도서를 못 찾았다면(Optional이 비어있다면) false를 반환합니다.
                .map(Book::checkOut)
                .orElse(false);
	}
	
	public boolean returnBook(String isbn) {
		return books.stream()
				.filter(book -> book.getIsbn().equals(isbn))
				.findFirst()
				.map(book -> {
	                book.returnBook(); // void 메서드 실행 (this.isAvailable = true;)
	                return true;       // 실행 완료 후 성공(true) 신호 보냄
	            })
				.orElse(false);
	}
	
	public List<Book> getAvailableBooks(){
		return books.stream()
				.filter(Book::isAvailable)
				.collect(Collectors.toList()); //다시 리스트로 변환
	}
	
	public List<Book> getAllBooks(){
		return this.books = books;
	}
	
	public String getName() {
		return name;
	}
	
	public int getTotalBooks() {
		return books.size();
	}
	
	public int getAvailableBooksCount() {
		return (int) books.stream()
	            .filter(Book::isAvailable) // 대출 가능한 책들만 필터링
	            .count();
	}
	
	public int getBorrowedBooksCount() {
		return (int) books.stream()
	            .filter(book -> !book.isAvailable()) //대출한 책만 필터링
	            .count();
	}
}
