package com.alpha.shiprocket.datatransfer;

public class PlaceOrderDto {
	
	private String cargoName;
	private String cargoDescription;
	private double cargoWeight;
	private int cargoCount;
	private int loadingAddressId;
	private int unLoadingAddressId;
	
	public PlaceOrderDto() {
		super();
	}

	public PlaceOrderDto(String cargoName, String cargoDescription, double cargoWeight, int cargoCount,
			int loadingAddressId, int unLoadingAddressId) {
		super();
		this.cargoName = cargoName;
		this.cargoDescription = cargoDescription;
		this.cargoWeight = cargoWeight;
		this.cargoCount = cargoCount;
		this.loadingAddressId = loadingAddressId;
		this.unLoadingAddressId = unLoadingAddressId;
	}

	public String getCargoName() {
		return cargoName;
	}

	public void setCargoName(String cargoName) {
		this.cargoName = cargoName;
	}

	public String getCargoDescription() {
		return cargoDescription;
	}

	public void setCargoDescription(String cargoDescription) {
		this.cargoDescription = cargoDescription;
	}

	public double getCargoWeight() {
		return cargoWeight;
	}

	public void setCargoWeight(double cargoWeight) {
		this.cargoWeight = cargoWeight;
	}

	public int getCargoCount() {
		return cargoCount;
	}

	public void setCargoCount(int cargoCount) {
		this.cargoCount = cargoCount;
	}

	public int getLoadingAddressId() {
		return loadingAddressId;
	}

	public void setLoadingAddressId(int loadingAddressId) {
		this.loadingAddressId = loadingAddressId;
	}

	public int getUnLoadingAddressId() {
		return unLoadingAddressId;
	}

	public void setUnLoadingAddressId(int unLoadingAddressId) {
		this.unLoadingAddressId = unLoadingAddressId;
	}

	@Override
	public String toString() {
		return "PlaceOrderDto [cargoName=" + cargoName + ", cargoDescription=" + cargoDescription + ", cargoWeight="
				+ cargoWeight + ", cargoCount=" + cargoCount + ", loadingAddressId=" + loadingAddressId
				+ ", unLoadingAddressId=" + unLoadingAddressId + "]";
	}
	
	
}
