package spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * サブスクリプション管理を行うコントローラークラス。
 * 一覧表示・登録・削除・編集・更新の処理を担当する。
 * @author a_kasagi
 * @version 1.0  2026.03.02
 */

@Controller
public class SubscriptionController {

	/**
     * MyBatisによって実体化されたDAOを自動注入する。
     */
	@Autowired
	private SubscriptionDao subscriptionDao;
	
	 /**
     * サブスクリプション一覧を表示する。
     * データベースから全件取得し、合計金額も計算して画面へ渡す。
     *
     * @param model 画面へデータを渡すためのModelオブジェクト
     * @return list.jspへ遷移
     */

	@RequestMapping({ "/", "/list" })
	public String list(Model model) {
		
		// データベースから全件取得
		List<SubscriptionDto> list = subscriptionDao.selectAll();

		// 合計金額を計算
		int total = 0;
		if (list != null) {
			for (SubscriptionDto sub : list) {
				// DTOの金額が入っているフィールド（price）を足す
				total += sub.getPrice();
			}
		}

		// 一覧データを画面へ渡す
		model.addAttribute("list", list);

		// 合計金額を画面へ渡す
		model.addAttribute("totalPrice", total);

		return "list";
	}

	 /**
     * 登録画面を表示する。
     *
     * @return add.jspへ遷移
     */
	@RequestMapping("/add")
	public String add() {
		return "add";
	}

	  /**
     * フォームから送信されたデータを受け取り、
     * データベースへ登録する。
     *
     * @param service_name サービス名
     * @param price 金額
     * @param billing_date 請求日（yyyy-MM-dd形式）
     * @return 一覧画面へリダイレクト
     */
	@RequestMapping(value = "/insert", method = RequestMethod.POST)
	public String insert(
			@RequestParam("service_name") String service_name,
			@RequestParam("price") int price,
			@RequestParam("billing_date") String billing_date) {

		SubscriptionDto dto = new SubscriptionDto();
		dto.setService_name(service_name);
		dto.setPrice(price);
		// Stringをjava.sql.Dateに変換してセット
		dto.setBilling_date(java.sql.Date.valueOf(billing_date));

		// DAOを呼び出して保存
		subscriptionDao.insert(dto);

		// 保存が終わったら一覧画面にリダイレクト（自動で戻る）
		return "redirect:/list";
	}
	
	/**
     * 指定されたIDのデータを削除する。
     *
     * @param id 削除対象のID
     * @return 一覧画面へリダイレクト
     */
	@RequestMapping("/delete")
	public String delete(@RequestParam("id") int id) {
	    // IDを指定して削除を実行
	    subscriptionDao.delete(id);
	    
	    // 削除が終わったら一覧に戻る
	    return "redirect:/list";
	}
	
	/**
     * 編集画面を表示する。
     * 指定されたIDのデータを1件取得して画面へ渡す。
     *
     * @param id 編集対象のID
     * @param model 画面へデータを渡すためのModel
     * @return edit.jspへ遷移
     */
	@RequestMapping("/edit")
	public String edit(@RequestParam("id") int id, Model model) {
	    SubscriptionDto sub = subscriptionDao.selectById(id); // IDで1件検索
	    model.addAttribute("sub", sub);
	    return "edit";
	}

	 /**
     * フォームから送信されたデータで
     * 指定IDの情報を更新する。
     *
     * @param id ID
     * @param service_name サービス名
     * @param price 金額
     * @param billing_date 請求日（yyyy-MM-dd形式）
     * @return 一覧画面へリダイレクト
     */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public String update(
	        @RequestParam("id") int id,
	        @RequestParam("service_name") String service_name,
	        @RequestParam("price") int price,
	        @RequestParam("billing_date") String billing_date) {
	    
	    SubscriptionDto dto = new SubscriptionDto();
	    dto.setId(id);
	    dto.setService_name(service_name);
	    dto.setPrice(price);
	    dto.setBilling_date(java.sql.Date.valueOf(billing_date));
	    
	    subscriptionDao.update(dto);
	    return "redirect:/list";
	}
}