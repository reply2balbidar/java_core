package com.zensar.assignment4Q2;


public class SortableTest {

	public static void main(String[] args) {

		Sortable [] sortEmp=new Sortable[4];
		sortEmp[0]=new Employee(6000);
		sortEmp[1]=new Employee(4000);
		sortEmp[2]=new Employee(9000);
		sortEmp[3]=new Employee(2000);
		Sortable.sort(sortEmp);
		
		Sortable [] sortCir=new Sortable[3];
		sortCir[0]=new Circle(3);
		sortCir[1]=new Circle(6);
		sortCir[2]=new Circle(2);
		Sortable.sort(sortCir);
        
	}

}
