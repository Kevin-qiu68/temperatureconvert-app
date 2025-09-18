package com.client.convert;

import com.soap.tempconvert.TempConvert;
import com.soap.tempconvert.TempConvertSoap;

public class TemperatureConvertor {

	public String convert2celsius(String fahrenheit) {
		TempConvert TC_service = new TempConvert();
		TempConvertSoap TC_serviceSOAP = TC_service.getTempConvertSoap();
		String celsius = TC_serviceSOAP.fahrenheitToCelsius(fahrenheit);
		return celsius;
	}
	
	public String convert2fahrenheit(String celsius) {
		TempConvert TC_service = new TempConvert();
		TempConvertSoap TC_serviceSOAP = TC_service.getTempConvertSoap();
		String fahrenheit = TC_serviceSOAP.celsiusToFahrenheit(celsius);
		return fahrenheit;
	}
	
}
