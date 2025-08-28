package com.jhj.Transaction.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jhj.Transaction.dao.PayDao;

@Service
public class PayService {

	@Autowired
	private PayDao payDao;
	
	//트랙잭션이 적용되는 메소드
	@Transactional
	public void ProcessPayment(int productid, int quantity) {
		
		int productPrice = 1000;
		payDao.insertPayment(productid, quantity, quantity * productPrice);
		payDao.reduceStock(productid, quantity);
	}
}
