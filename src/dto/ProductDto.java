package dto;

public class ProductDto {
	private String pName;
	private int pPrice;
	private int pStock;
	private int safetyStock;
	private String pCategory;
	
	public ProductDto() {
		// TODO Auto-generated constructor stub
	}
	
	public ProductDto(String pName, String pCategory) {

		this.pName = pName;
		this.pPrice = 0;
		this.pStock = 0;
		this.safetyStock = 0;
		this.pCategory = pCategory;
	}

	public ProductDto(String pName, int pPrice, int pStock, int safetyStock, String pCategory) {

		this.pName = pName;
		this.pPrice = pPrice;
		this.pStock = pStock;
		this.safetyStock = safetyStock;
		this.pCategory = pCategory;
	}

	public String getpName() {
		return pName;
	}

	public void setpName(String pName) {
		this.pName = pName;
	}

	public int getpPrice() {
		return pPrice;
	}

	public void setpPrice(int pPrice) {
		this.pPrice = pPrice;
	}

	public int getpStock() {
		return pStock;
	}

	public void setpStock(int pStock) {
		this.pStock = pStock;
	}

	public int getSafetyStock() {
		return safetyStock;
	}

	public void setSafetyStock(int safetyStock) {
		this.safetyStock = safetyStock;
	}

	public String getpCategory() {
		return pCategory;
	}

	public void setpCategory(String pCategory) {
		this.pCategory = pCategory;
	}
	
	
}
