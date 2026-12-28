package com.chiayi.springbootmall.dao.impl;

import com.chiayi.springbootmall.dao.OrderDao;
import com.chiayi.springbootmall.model.OrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class OrderDaoImpl implements OrderDao {

    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    @Override
    public Integer createOrder(Integer userId, Integer totalAmount) {
        String sql = "INSERT INTO `order`(user_id,total_amount,created_date,last_modified_date) " +
                "VALUES(:userId,:totalAmount, :createDate,:lastModifiedDate)";
        Map<String,Object> map=new HashMap<>();
        map.put("userId",userId);
        map.put("totalAmount",totalAmount);
        Date now = new Date();
        map.put("createDate",now);
        map.put("lastModifiedDate",now);

        // 建立用來接收自動產生主鍵的物件
        KeyHolder keyHolder = new GeneratedKeyHolder();
        //KeyHolder 是 Spring JDBC 提供的介面，用來保存資料庫新增資料時所產生的 Key，例如自動遞增的主鍵（Primary Key）。

        // 執行 INSERT，並將產生的主鍵存入 keyHolder
        namedParameterJdbcTemplate.update(sql,new MapSqlParameterSource(map),keyHolder);

        // 取得新增的訂單 ID
        int orderId = keyHolder.getKey().intValue();

        return orderId;
    }

    @Override
    public void createOrderItems(Integer orderId, List<OrderItem> orderItemList) {

        //使用for loop 一條一條sql加入數據 效率較低
//        for (OrderItem orderItem : orderItemList) {
//
//            String sql = "INSERT INTO order_item(order_id,product_id,quantity,amount )" +
//                    "VALUES(:orderId,:productId,:quantity,:amount)";
//            Map<String,Object> map=new HashMap<>();
//            map.put("orderId",orderId);
//            map.put("productId",orderItem.getProductId());
//            map.put("quantity",orderItem.getQuantity());
//            map.put("amount",orderItem.getAmount());
//            namedParameterJdbcTemplate.update(sql,map);
//        }

        //使用batchUpdate 一次性加入數據 效率更高
        String sql = "INSERT INTO order_item(order_id,product_id,quantity,amount )"+
                "VALUES(:orderId,:productId,:quantity,:amount)";

        //MapSqlParameterSource=>Spring JDBC 提供的類別，用來儲存 SQL 參數名稱及對應的值。
        //
        MapSqlParameterSource[]parameterSource = new MapSqlParameterSource[orderItemList.size()];
        for(int i=0;i<orderItemList.size();i++){
            OrderItem orderItem = orderItemList.get(i);

            parameterSource[i]=new MapSqlParameterSource();
            parameterSource[i].addValue("orderId",orderId);
            parameterSource[i].addValue("productId",orderItem.getProductId());
            parameterSource[i].addValue("quantity",orderItem.getQuantity());
            parameterSource[i].addValue("amount",orderItem.getAmount());

        }

        namedParameterJdbcTemplate.batchUpdate(sql,parameterSource);

    }
}
