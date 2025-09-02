package com.eventra.order.model;

import java.sql.Timestamp;

public class Test {
	public static void main(String[] args) {
		java.sql.Date sqlDate = new java.sql.Date(System.currentTimeMillis());

		// 透過 getTime() 取得時間戳記
		long timestamp = sqlDate.getTime(); 

		// 使用時間戳記建立新的 java.util.Date 物件
		java.util.Date utilDate = new java.util.Date(timestamp);

		System.out.println("java.sql.Date: " + sqlDate);
		System.out.println("java.util.Date: " + utilDate);
	}
}
