package fact;

public class Faculty {

	private int rollNo;
	
	public Faculty(int rollNo) {
		super();
		this.rollNo = rollNo;
	}
	protected int getStudentMark(int rollNo) {
		return 0;
	}
	@Override
	public String toString() {
		return "Faculty [rollNo=" + rollNo + "]";
	}
	
}
