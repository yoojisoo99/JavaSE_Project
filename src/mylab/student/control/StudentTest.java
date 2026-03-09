package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {
	public static void main(String[] arg) {
		Student student = new Student();
		student.setName("김민수");
		student.setMajor("컴퓨터공학");
		
		
		try {
			student.setGrade(3);
			System.out.println("이름: " + student.getName());
			System.out.println("전공: " + student.getMajor());
			System.out.println("학년: " + student.getGrade());
			
			System.out.println("5학년으로 변경");
	        student.setGrade(5);
	        
	        System.out.println("변경 후 학년: " + student.getGrade());
	    } catch (InvalidGradeException e) {
	        // 예외가 발생하면 이 부분이 실행됩니다.
	        System.err.println(e.getMessage());
	    }
	}

}
