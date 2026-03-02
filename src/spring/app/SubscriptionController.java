package spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SubscriptionController {

	// MyBatisによって実体化されたDAOを自動で注入（DI）します
	@Autowired
	private SubscriptionDao subscriptionDao;

	@RequestMapping({ "/", "/list" })
	public String list(Model model) {
		// 1. DAO経由でデータベースから全件取得
		List<SubscriptionDto> list = subscriptionDao.selectAll();

		// 2. 合計金額を計算する（ここが重要！）
		int total = 0;
		if (list != null) {
			for (SubscriptionDto sub : list) {
				// DTOの金額が入っているフィールド（price）を足す
				total += sub.getPrice();
			}
		}

		// 3. 取得したリストを渡す。
		model.addAttribute("list", list);

		// 4. 計算した合計金額を "totalPrice" という名前で渡す
		// ※JSP側の ${totalPrice} と一言一句同じにする必要があります
		model.addAttribute("totalPrice", total);

		return "list";
	}

	// 1. 登録画面を表示する
	@RequestMapping("/add")
	public String add() {
		return "add";
	}

	// 2. フォームから送られてきたデータを受け取ってDBに保存する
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

		// DAOを呼び出して保存（このあとDAOにinsertメソッドを作ります）
		subscriptionDao.insert(dto);

		// 保存が終わったら一覧画面にリダイレクト（自動で戻る）
		return "redirect:/list";
	}
	
	//削除
	@RequestMapping("/delete")
	public String delete(@RequestParam("id") int id) {
	    // IDを指定して削除を実行
	    subscriptionDao.delete(id);
	    
	    // 削除が終わったら一覧に戻る
	    return "redirect:/list";
	}
	
	// 1. 編集画面を表示（今のデータを1件取得して渡す）
	@RequestMapping("/edit")
	public String edit(@RequestParam("id") int id, Model model) {
	    SubscriptionDto sub = subscriptionDao.selectById(id); // IDで1件検索
	    model.addAttribute("sub", sub);
	    return "edit";
	}

	// 2. 更新を実行する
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