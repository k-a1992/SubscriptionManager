package spring.app;

import java.util.List;

/**
 * サブスクリプション情報をデータベースから
 * 取得・登録・更新・削除するためのDAOインターフェース。 
 * MyBatisによって実装クラスが自動生成される。
 * @author a_kasagi
 * @version 1.0  2026.03.02
 */

public interface SubscriptionDao {
    
	  /**
     * 全てのサブスクリプション情報を取得する。
     * 
     * @return サブスクリプション情報のリスト
     */
    List<SubscriptionDto> selectAll();

    /**
     * 新しいサブスクリプション情報を登録する。
     * 
     * @param dto 登録するサブスクリプション情報
     * @return 登録件数（通常は1）
     */
    int insert(SubscriptionDto dto);
    
    /**
     * 指定されたIDのサブスクリプション情報を削除する。
     * 
     * @param id 削除対象のID
     */
    void delete(int id);
    
    /**
     * 指定されたIDのサブスクリプション情報を1件取得する。
     * 
     * @param id 検索対象のID
     * @return 該当するサブスクリプション情報
     */
    SubscriptionDto selectById(int id);
    
    /**
     * サブスクリプション情報を更新する。
     * 
     * @param dto 更新するサブスクリプション情報
     */
    void update(SubscriptionDto dto);
   
}