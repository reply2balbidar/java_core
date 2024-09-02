package stud;

import fact.Faculty;

public class Student extends Faculty{

	private int rollNo;
	private int marks;
	public Student(int rollNo, int marks) {
		super(rollNo);
		this.rollNo = rollNo;
		this.marks = marks;
	}
	@Override
	protected int getStudentMark(int rollNo) {
		return super.getStudentMark(this.marks);
	}
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", marks=" + marks + "]";
	}
	public static void main(String[] args) {
		Student s=new Student(11, 67);
		s.getStudentMark(11);
	}
}
