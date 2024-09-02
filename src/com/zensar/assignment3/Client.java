package com.zensar.assignment3;

public class Client {

	public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException {

		Persistence obj1;
		obj1=new FilePersistence();
		obj1.persist();
		obj1=new DatabasePersistence();
		obj1.persist();
		
		/*
		 * Class cls=Class.forName("com.zensar.assignment3.FilePersistence");
		 * FilePersistence obj = (FilePersistence)cls.newInstance(); obj.persist();
		 */
	}

}
