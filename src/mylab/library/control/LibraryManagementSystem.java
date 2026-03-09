package mylab.library.control;

import java.util.List;

import mylab.library.entity.Book;
import mylab.library.entity.Library;

public class LibraryManagementSystem {
	
	public static void main(String[] args) {
		Library library = new Library("중앙 도서관");
		addSampleBooks(library);
		
		System.out.println("=====" + library.getName() + "=====");
		System.out.println("전체 도서 수 : " + library.getTotalBooks());
		System.out.println("대출 가능 도서 수 : " + library.getAvailableBooksCount());
		System.out.println("대출 중인 도서 수 : " + library.getBorrowedBooksCount());
		
		//검색
		testFindBook(library);
		
		//대출
		testCheckOut(library);
		
		System.out.println("\n도서관 현재 상태 : ");
		System.out.println("전체 도서 수 : " + library.getTotalBooks());
		System.out.println("대출 가능 도서 수 : " + library.getAvailableBooksCount());
		System.out.println("대출 중인 도서 수 : " + library.getBorrowedBooksCount());
		
		//반납
		testReturn(library);
		
		System.out.println("\n도서관 현재 상태 : ");
		System.out.println("전체 도서 수 : " + library.getTotalBooks());
		System.out.println("대출 가능 도서 수 : " + library.getAvailableBooksCount());
		System.out.println("대출 중인 도서 수 : " + library.getBorrowedBooksCount());
		
		//대출 가능한 도서 목록
		displayAvailableBooks(library);
		
		
	}
	
	private static void addSampleBooks(Library library) {
		Book[] samples = {
		        new Book("자바 프로그래밍", "김자바", "978-89-01-12345-6", 2022),
		        new Book("객체지향의 사실과 오해", "조영호", "978-89-01-67890-1", 2015),
		        new Book("Clean Code", "Robert C. Martin", "978-0-13-235088-4", 2008),
		        new Book("Effective Java", "Joshua Bloch", "978-0-13-468599-1", 2018),
		        new Book("Head First Java", "Kathy Sierra", "978-0-596-00920-5", 2005),
		        new Book("자바의 정석", "남궁성", "978-89-01-14077-4", 2019)
		};
		for (Book book : samples) {
	        library.addBook(book); // 도서관 객체에 추가
	        System.out.println("도서가 추가되었습니다 : " + book.getTitle());
	    }
	}
	
	private static void testFindBook(Library library) {
	    System.out.println("\n===== 도서 검색 테스트 =====");
	    System.out.println("제목으로 검색 결과 : \n"+ library.findBookByTitle("자바의 정석"));
	    System.out.println("\n저자로 검색 결과 : \n"+ library.findBooksByAuthor("Robert C. Martin"));
	}
	
	private static void testCheckOut(Library library) {
		System.out.println("\n===== 도서 대출 테스트 =====");
		if (library.checkOutBook("978-89-01-14077-4")) {
		    System.out.println("도서 대출 성공!");
		    System.out.println("대출된 도서 정보:");
		    System.out.println(library.findBookByISBN("978-89-01-14077-4"));
		}else {
		    System.out.println("도서 대출 실패!");
		}
	}
	
	private static void testReturn(Library library) {
	    System.out.println("\n===== 도서 반납 테스트 =====");
	    if (library.returnBook("978-89-01-14077-4")) {
		    System.out.println("도서 반납 성공!");
		    System.out.println("대출된 도서 정보:");
		    System.out.println(library.findBookByISBN("978-89-01-14077-4"));
		}else {
		    System.out.println("도서 반납 실패!");
		}
	}
	
	private static void displayAvailableBooks(Library library) {
	    System.out.println("\n===== 대출 가능한 도서 목록 =====");
	    List<Book> availableBooks = library.getAvailableBooks();
	    if (availableBooks != null && !availableBooks.isEmpty()) {
	        for (Book book : availableBooks) {
	            System.out.println(book); 
	            System.out.println("------------------------");
	        }
	    } else {
	        System.out.println("대출 가능한 도서가 없습니다.");
	    }
	}


}
