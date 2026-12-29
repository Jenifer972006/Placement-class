package Classplacement;

public class Vehicle {
	private int vehicleId;
	private String brand;
	private String model;
	private String vehicleType;
	private double rentprice;
	private boolean isAvailable;
	
	Vehicle(){
		vehicleId=0;
		brand="unknown";
		model="unlknown";
		vehicleType="nil";
		rentprice=0;
		isAvailable=false;
	}
	Vehicle(int vehicleId,String brand,String model,String vehicleType,double rentprice,boolean isAvailable){
		this.vehicleId=vehicleId;
		this.brand=brand;
		this.model=model;
		this.vehicleType=vehicleType;
		this.rentprice=rentprice;
		this.isAvailable=isAvailable;
	}
	public int getVehicleId() {
		return vehicleId;
	}
	public String getBrand() {
		return brand;
	}
	public String getModel() {
		return model;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public double getRentprice() {
		return rentprice;
	}
	public boolean getAvailability() {
		return isAvailable;
	}
	public void setVehicleId(int vehicleId) {
		if(vehicleId>0) {
			this.vehicleId=vehicleId;
		}else {
			System.out.println("Invalid Id");
		}
		
	}
	public void setBrand(String brand) {
		if(brand!=null && !brand.trim().isEmpty()) {
			this.brand=brand;
		}else {
			System.out.println("cannot be empty ");
		}
	}
	public void setModel(String model) {
		if(model!=null && !model.trim().isEmpty()) {
			this.model=model;
		}else {
			System.out.println("cannot be empty");
		}
	}
	public void setRentprice(double rentprice) {
		if(rentprice > 0) {
			this.rentprice=rentprice;
		}else {
			System.out.println("Invalid");
		}
	}
	public void setVehicleType(String vehicleType) {
		if(vehicleType !=null &&
				(vehicleType.equalsIgnoreCase("Car")||
				vehicleType.equalsIgnoreCase("Bike"))) {
			this.vehicleType=vehicleType;
		}else {
			System.out.println("Invalid");
		}
	}
	
	public void updateAvailability(boolean isAvailable) {
		this.isAvailable=isAvailable;
		
	}
	public boolean checkAvailability() {
		return isAvailable;
	}

	public void display() {
		System.out.println("VehicleId:"+vehicleId);
		System.out.println("Brand:"+brand);
		System.out.println("Model:"+model);
		System.out.println("Vehicle Type:"+vehicleType);
		System.out.println("Rental Pricce:"+rentprice);
		System.out.println("Availability:"+isAvailable);
    }
	

	public static void main(String[] args) {
		Vehicle[]vehicles=new Vehicle[3];
		int count=0;
		Vehicle v1=new Vehicle();
		v1.setVehicleId(101);
		v1.setBrand("Huandai");
		v1.setModel("R65");
		v1.setVehicleType("Car");
		v1.setRentprice(2001.0);
		v1.updateAvailability(true);
		vehicles[count++]=v1;
        vehicles[count++] =new Vehicle(102,"Honda","City","Car",2000.0,true);
		vehicles[count++] =new Vehicle(103,"yamaha","R15","bike",2500.0,true);
		if(v1.checkAvailability()) {
			System.out.println("Avaialable");
		}else {
			System.out.println("Not");
		}
		v1.updateAvailability(false);
		System.out.println("After updating");
		if(v1.checkAvailability()) {
			System.out.println("Vehicle available");
		}else {
			System.out.println("Not available");
		}
		System.out.println("\nAll Vehicle details");
		for(int i=0;i<count;i++) {
			vehicles[i].display();
			
		}
				
		
		



	}

}
