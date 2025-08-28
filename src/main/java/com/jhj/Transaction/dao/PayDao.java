package com.jhj.Transaction.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PayDao {

	@Autowired // DI 주입 -> 컨테이너에 생성된 bean(객체)를 자동 주입
	private JdbcTemplate jdbcTemplate;
	
	// 결제 내역을 DB에 저장
	public void insertPayment(int productid, int quantity, int payamount) {
		String sql = "INSERT INTO payment(productid,quantity,payamount) VALUES (?,?,?)";
		jdbcTemplate.update(sql, productid, quantity, payamount);
	}
	
	// 결제 내역에 따라 재고 차감
	public void reduceStock(int productid, int quantity) {
		String sql = "UPDATE product SET pstock = pstock - ? WHERE productid=?";
		int result = jdbcTemplate.update(sql, quantity, productid);
		// 업데이트가 완료된 레코드 수가 반환, 실패->0
		
		if(result == 0) {
			throw new RuntimeException("상품 재고 수량 에러");
		}
	}
	
}
