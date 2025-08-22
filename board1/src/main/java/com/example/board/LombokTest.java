package com.example.board;

public class LombokTest {
	public static void main(String[] args) {

		// 변수명 lc
		LombokClass lc = new LombokClass();
		LombokClass lc2 = new LombokClass("ㅋㅋㅋ", 30, "강동구");
		
		lc.setName("홍길동");
		lc.setAge(20);
		lc.setAddr("천호동");
		
		System.out.println(lc.getName());
		System.out.println(lc.getAge());
		System.out.println(lc.getAddr());
		
	}
}
