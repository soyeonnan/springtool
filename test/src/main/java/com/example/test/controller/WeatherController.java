package com.example.test.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.test.Repository.WeatherRepository;
import com.example.test.domain.Weather;

import lombok.Data;

@CrossOrigin(origins = "*") // 자바스크립트 api 패치 하면 된다고 함
@RestController
public class WeatherController {
	
	@Autowired 
	// final을 넣으면 위에 레스트 컨트롤러 밑에 다른 걸 넣어서 사용하는게 더 편함(익숙해지면/지금은 보기 편하게 이렇게)
	private WeatherRepository weatherRepository;
	
	@PostMapping("/api/weather")
	public String insertWeather(@RequestBody Weather weather) {
		
		weatherRepository.save(weather);
//		System.out.println(weather.toString()); -> 정보를 잘 받나 확인
		
		return weather.getWeatherText()+"날씨 정보 저장 완료";
	}
	
	@GetMapping("/api/weather/all")
	public List<Weather> getAll (){
		
		List<Weather> list = weatherRepository.findAll();
	
		return list;
	}
	
	@GetMapping("/api/weather/{id}")
	public Weather getWeatherById(@PathVariable Integer id) {
		
		Optional<Weather> result = weatherRepository.findById(id);
		
		if(result.isPresent())
			return result.get();
		else
			return null;
	}
	
	@GetMapping("/api/weather")
	public Weather getWeatherByRegion(@RequestParam String region) {
		
		Optional<Weather> result = weatherRepository.findByRegion(region);
		
		if(result.isPresent())
			return result.get();
		else
			return new Weather();		
	}
	
	@PutMapping("/api/weather")
	public String putWeather(@RequestBody Weather weather) {
		
		Optional<Weather> result = weatherRepository.findById(weather.getId());

		if(result.isEmpty())
			return "해당 날씨 정보가 없음";
		
		Weather findWeather = result.get();
		findWeather.setRegion( weather.getRegion() );
		findWeather.setHumidity( weather.getHumidity() );
		findWeather.setPrecipitationProbabillity( weather.getPrecipitationProbabillity() );
		findWeather.setTemp( weather.getTemp() );
		findWeather.setWind( weather.getWind() );
		findWeather.setWeatherText( weather.getWeatherText() );
		
		weatherRepository.save(findWeather);
		
		return "수정 완료";
	}
	
	@DeleteMapping("/api/weather")
	public String deleteWeather(@RequestParam Integer id) {
		weatherRepository.deleteById(id);
		
		return "삭제 완료";
	}
		

}
