package spring.app;

public class SubscriptionDto {
	private int id;
	private String service_name;
	private int price;
	private java.sql.Date billing_date;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getService_name() {
		return service_name;
	}

	public void setService_name(String service_name) {
		this.service_name = service_name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public java.sql.Date getBilling_date() {
		return billing_date;
	}

	public void setBilling_date(java.sql.Date billing_date) {
		this.billing_date = billing_date;
	}
}