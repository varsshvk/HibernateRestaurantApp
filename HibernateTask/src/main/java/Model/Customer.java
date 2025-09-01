package Model;

import java.util.List;

import javax.persistence.*;


@Entity

public class Customer {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int CustomerId;
	private String Name;
	private String Phone;
	private String Email;
	
	public int getCustomerId() {
		return CustomerId;
	}
	public void setCustomerId(int customerId) {
		CustomerId = customerId;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getPhone() {
		return Phone;
	}
	public void setPhone(String phone) {
		Phone = phone;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}

	@OneToMany(mappedBy = "customer")
	private List<Reservation> reservations;
	
	@OneToMany(mappedBy = "customer")
	private List<Order> orders;



}
