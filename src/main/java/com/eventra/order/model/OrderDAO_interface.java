package com.eventra.order.model;

import java.util.*;

public interface OrderDAO_interface {
          public void insert(OrderVO orderVO);
          public void update(OrderVO orderVO);
          public void delete(Integer orderId);
          public OrderVO findByPrimaryKey(Integer orderId);
          public List<OrderVO> getAll();
          //萬用複合查詢(傳入參數型態Map)(回傳 List)
//        public List<EmpVO> getAll(Map<String, String[]> map); 
}
