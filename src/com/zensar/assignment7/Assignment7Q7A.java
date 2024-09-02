package com.zensar.assignment7;

class Parked_CarOwner_Details{
	
	private String owerName;
	private String carModel;
	private String carNO; 
	private Integer owerMobileNo;
	private String owerAddres;
	public Parked_CarOwner_Details(String owerName, String carModel, String carNO, Integer owerMobileNo,
			String owerAddres) {
		super();
		this.owerName = owerName;
		this.carModel = carModel;
		this.carNO = carNO;
		this.owerMobileNo = owerMobileNo;
		this.owerAddres = owerAddres;
	}
	public String getOwerName() {
		return owerName;
	}
	public void setOwerName(String owerName) {
		this.owerName = owerName;
	}
	public String getCarModel() {
		return carModel;
	}
	public void setCarModel(String carModel) {
		this.carModel = carModel;
	}
	public String getCarNO() {
		return carNO;
	}
	public void setCarNO(String carNO) {
		this.carNO = carNO;
	}
	public Integer getOwerMobileNo() {
		return owerMobileNo;
	}
	public void setOwerMobileNo(Integer owerMobileNo) {
		this.owerMobileNo = owerMobileNo;
	}
	public String getOwerAddres() {
		return owerAddres;
	}
	public void setOwerAddres(String owerAddres) {
		this.owerAddres = owerAddres;
	}
	@Override
	public String toString() {
		return "Parked_CarOwner_Details [owerName=" + owerName + ", carModel=" + carModel + ", carNO=" + carNO
				+ ", owerMobileNo=" + owerMobileNo + ", owerAddres=" + owerAddres + "]";
	}
}
public class Assignment7Q7A {

}
