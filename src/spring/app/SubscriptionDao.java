package spring.app;

import java.util.List;

public interface SubscriptionDao {
    
    // 全てのサブスク情報を取得する
    List<SubscriptionDto> selectAll();

    // 新しいサブスク情報を登録する
    int insert(SubscriptionDto dto);
    
    // IDを指定して1件削除する
    void delete(int id);
    
    //編集
    SubscriptionDto selectById(int id);
    void update(SubscriptionDto dto);
   
}