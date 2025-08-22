package com.example.sbre.jwt;


import java.security.Key;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.crypto.SecretKey;

import org.springframework.http.HttpHeaders;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;


@Service
public class JwtService {

	// 토큰의 만료 시간 저장 변수 ( 단위 : ms )
	static final long EXPIRATIONTIME = 24*60*60*1000;
	
	// 토큰 타입 ( 응답 헤더에 사용 될 접두어 )
	static final String PREFIX = "Bearer ";
	
	// 임시 서명 키
	static final SecretKey KEY = Jwts.SIG.HS256.key().build();
	
	// 권한 관련 클레임 키
	static final String ROLES_CLAIM = "roles";
	
	public String createToken(String username, Collection<? extends GrantedAuthority> authorities) {
		Date now = new Date();
		Date exp = new Date(now.getTime()+EXPIRATIONTIME);
		
		List<String> roles = (authorities == null) 
								? List.of()
								: authorities.stream()
											 .map(GrantedAuthority::getAuthority)
										  	 .toList();
		
		return Jwts.builder() // 토큰 생성
				.subject(username)  // sub
				.issuedAt(now)      // iat
				.expiration(exp)	// exp
				.signWith(KEY)		// 서명
				.claim(ROLES_CLAIM, roles) //  커스텀 클레임
				.compact();
	}
	
	/**
	 * 요청 객체에서 헤더에 Authorization에 있는 토큰을 추출하는 메서드
	 */
	
		public String resolveToken(HttpServletRequest request) {
		String header = request.getHeader(HttpHeaders.AUTHORIZATION);
		
		if(header != null && header.startsWith(PREFIX)) {
			return header.substring(PREFIX.length()).trim(); // trim : 공백 제거, substring : 문자열 시작 위치	
		}
		
		return null;
	}
	
	/**
	 * 토큰 유효성 검사하는 메서드
	 */
		public boolean validate(String token) {
		if(token == null || token.isBlank())
			return false;
		
		try {
			Jwts.parser()
				.verifyWith(KEY) // 서명 지정
				.clockSkewSeconds(30) // 30초 정도 오차는 허용 (선택 사항)
				.build()
				.parseSignedClaims(token);
			
			return true;
		} catch (ExpiredJwtException e) {
			return false; // 만료 : 시간이 만료 됐을 때 발생하는 예
		} catch (JwtException e) {
			return false; // 서명, 형식, 등등 검증 실패
		}catch (Exception e){
			return false; // 기타 예외
		}
	}
		
		/**
		 * 토큰에서 subject(username) 꺼내주는 메서드 
		 */
		public String getUsername(String token) {
			Claims claims = Jwts.parser()
								.verifyWith(KEY)
								.build()
								.parseSignedClaims(token)
								.getPayload(); 
			
			return claims.getSubject();
		}
		
		/**
		 * 토큰에서 권한(role) 꺼내주는 메서드
		 */
		public List<? extends GrantedAuthority> getAuthorities (String token){
			Claims claims = Jwts.parser()
								.verifyWith(KEY)
								.build()
								.parseSignedClaims(token)
								.getPayload();
			
			Object raw = claims.get(ROLES_CLAIM);
			
			if(raw instanceof List<?> list) { // 바로 형변환해서 list에 담음
				return list.stream() // stream을 엶
							.filter(String.class::isInstance) // 문자열 아닌 거 다 날려라(true만 남김) 
							.map(String.class::cast) // cast는 형 변환 해주는거 : 반복문 돌려서 String으로 형변환 시켜라
							.map(SimpleGrantedAuthority::new) // 문자열을 가지고 권한 객체 생성해주는 것
							.collect(Collectors.toList()); // 처리 된 걸 모아서 list 형태로 만들어줌
			}
			
			return List.of();
			
		}
}
