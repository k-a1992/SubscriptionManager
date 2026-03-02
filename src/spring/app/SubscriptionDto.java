package spring.app;

/**
 * サブスクリプション情報を保持するDTOクラス。
 * データベースのsubscriptionテーブルと対応しており、
 * サービス名・料金・請求日などの情報を管理する。
 *  @author a_kasagi
 *  @version 1.0  2026.03.02
 */

public class SubscriptionDto {
	
	/** サブスクリプションID（主キー） */
	private int id;
	
	/** サービス名 */
	private String service_name;
	
	/** 月額料金 */
	private int price;
	
	/** 請求日 */
	private java.sql.Date billing_date;
	
	  /**
     * IDを取得する。
     * 
     * @return サブスクリプションID
     */
	
	public int getId() {
		return id;
	}
	
	  /**
     * IDを設定する。
     * 
     * @param id サブスクリプションID
     */

	public void setId(int id) {
		this.id = id;
	}
	
	 /**
     * サービス名を取得する。
     * 
     * @return サービス名
     */

	public String getService_name() {
		return service_name;
	}
	

    /**
     * サービス名を設定する。
     * 
     * @param service_name サービス名
     */

	public void setService_name(String service_name) {
		this.service_name = service_name;
	}
	
	 /**
     * 料金を取得する。
     * 
     * @return 月額料金
     */

	public int getPrice() {
		return price;
	}
	
	  /**
     * 料金を設定する。
     * 
     * @param price 月額料金
     */

	public void setPrice(int price) {
		this.price = price;
	}
	
	 /**
     * 請求日を取得する。
     * 
     * @return 請求日
     */

	public java.sql.Date getBilling_date() {
		return billing_date;
	}

	  /**
     * 請求日を設定する。
     * 
     * @param billing_date 請求日
     */
	
	public void setBilling_date(java.sql.Date billing_date) {
		this.billing_date = billing_date;
	}
}