package com.example.board;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter // getter메서드 만들어줌
@Setter // setter메서드 만들어줌
@AllArgsConstructor // 멤버변수 전부를 매개변수로 받는 생성자
@NoArgsConstructor  // 기본생성자
public class LombokClass {
	// 이름, 나이, 주소를 저장하는 용도
	private String name;
	private int age;
	private String addr;
	
	
}
