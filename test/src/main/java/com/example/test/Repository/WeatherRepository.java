package com.example.test.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository; // jparepository>?
import org.springframework.stereotype.Repository;

import com.example.test.domain.Weather;

@Repository
public interface WeatherRepository extends JpaRepository<Weather, Integer>{
	
	// findById는 만들어져 있는데 다른 멤버변수들(temp,wind등등 내가 넣고 싶은 필드명)은 뭘 만들지 모르니까 다 만들어 둘 수 없음
	// 그래서 이렇게 만들어서 쓸 수 있음
	Optional<Weather> findByRegion(String region); // 추상메서드 만듦(JPA규칙에 따라서 대문자!신경써서)
	// region이 unique(중복X)라서 위 처럼 했는데 unique가 아니면 findByAllRegion도 됨
}
