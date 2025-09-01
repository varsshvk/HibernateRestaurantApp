package Model;

import java.util.*;

import javax.persistence.*;

@Entity

public class Tables {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int TableId;
	private int Capacity;
	private String Location;
	
	public int getTableId() {
		return TableId;
	}
	public void setTableId(int tableId) {
		TableId = tableId;
	}
	public int getCapacity() {
		return Capacity;
	}
	public void setCapacity(int capacity) {
		Capacity = capacity;
	}
	public String getLocation() {
		return Location;
	}
	public void setLocation(String location) {
		Location = location;
	}
	
	@OneToMany(mappedBy = "table", cascade = CascadeType.ALL)
    private List<Reservation> reservations;

}
