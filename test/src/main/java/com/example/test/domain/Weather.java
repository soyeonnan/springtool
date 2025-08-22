package com.example.test.domain;

import java.sql.Timestamp;

import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
// @Table(name = "weathers") -> user는 이미 있는 데이터라서 users를 만들어 줬을 뿐 weather는 만들어 줄 필요가 없음
public class Weather {
	// 엔티티는 자바 문법으로 DB에 테이블을 생성해주는 클래스임
	// 즉, 직접 create table을 하지 않아도 jpa가 엔티티 클래스를 보고 테이블을 만들어줌
	// 그러므로 엔티티 클래스에 테이블 생성 시 필요한 필드들, 타입, 제약 조건을 넣어줘야함
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // 자동으로 번호 매겨지게 하는 거
	private Integer id; // 날씨 번호
	
	// @NotNull -> not null인데 여긴 안 되는 듯
	@Column(nullable = false)
	private Integer temp; // 기온 정수 not null
	
	@Column(nullable = false, unique = true)
	private String region; // 지역 문자열 not null, unique
	
	@Column(length = 100)
	private String wind; // 바람 문자열
	
	private Double humidity; // 습고 실수
	
	
	private Integer precipitationProbabillity ; // 강수 확률  정수
	
	@CreationTimestamp
	private Timestamp date; // 날짜 날짜와시간
	
	@Column(nullable = false)
	private String weatherText; // 문자열 not null
}
