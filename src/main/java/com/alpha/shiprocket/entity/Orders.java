package com.alpha.shiprocket.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
@Entity
public class Orders {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String orderdate;
	private String status = "Placed";
	private double cost;
	@ManyToOne
	private Carrier carrier;
	@OneToOne(cascade = CascadeType.ALL)
	private Cargo cargo;
	@OneToOne(cascade = CascadeType.ALL)
	private Loading loading;
	@OneToOne(cascade = CascadeType.ALL)
	private UnLoading unloading;
	@ManyToOne
	private Customer customer;
	
	public Orders() {
		super();
	}

	public Orders(String orderdate, String status, double cost, Carrier carrier, Cargo cargo, Loading loading,
			UnLoading unloading) {
		super();
		this.orderdate = orderdate;
		this.status = status;
		this.cost = cost;
		this.carrier = carrier;
		this.cargo = cargo;
		this.loading = loading;
		this.unloading = unloading;
	}

	public String getOrderdate() {
		return orderdate;
	}

	public void setOrderdate(String orderdate) {
		this.orderdate = orderdate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	public Carrier getCarrier() {
		return carrier;
	}

	public void setCarrier(Carrier carrier) {
		this.carrier = carrier;
	}

	public Cargo getCargo() {
		return cargo;
	}

	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}

	public Loading getLoading() {
		return loading;
	}

	public void setLoading(Loading loading) {
		this.loading = loading;
	}

	public UnLoading getUnloading() {
		return unloading;
	}

	public void setUnloading(UnLoading unloading) {
		this.unloading = unloading;
	}

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Orders [id=" + id + ", orderdate=" + orderdate + ", status=" + status + ", cost=" + cost + ", carrier="
				+ carrier + ", cargo=" + cargo + ", loading=" + loading + ", unloading=" + unloading + "]";
	}
	
	
	
}
