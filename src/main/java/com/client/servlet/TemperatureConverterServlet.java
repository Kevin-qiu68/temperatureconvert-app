package com.client.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.client.convert.TemperatureConvertor;

/**
 * Servlet implementation class TemperatureConverterServlet
 */
@WebServlet("/TemperatureConverterServlet")
public class TemperatureConverterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TemperatureConverterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// Set response content type
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        
        // Get parameters
        String temperature = request.getParameter("temperature");
        String fromUnit = request.getParameter("fromUnit");
        String toUnit = request.getParameter("toUnit");
        
        PrintWriter out = response.getWriter();
        
        try {
            // Validate input parameters
            if (temperature == null || temperature.trim().isEmpty()) {
                out.write("error: Please provide a temperature value!");
                return;
            }
            
            if (fromUnit == null || toUnit == null) {
                out.write("error: Please specify conversion units!");
                return;
            }
            
            
            
            TemperatureConvertor client = new TemperatureConvertor();
            
            String result = "";
            
            // Perform conversion based on units
            if (fromUnit.equals(toUnit)) {
                // Same units, no conversion needed
                result = temperature;
            } else if (fromUnit.equals("C") && toUnit.equals("F")) {
                // Celsius to Fahrenheit
                result = client.convert2fahrenheit(temperature);
            } else if (fromUnit.equals("F") && toUnit.equals("C")) {
                // Fahrenheit to Celsius  
                result = client.convert2celsius(temperature);
            } else {
                out.write("error: Invalid conversion units specified!");
                return;
            }
            
            // Return the converted temperature
            out.write(String.valueOf(result));
            
        } catch (NumberFormatException e) {
            out.write("error: Invalid temperature value format!");
        } catch (Exception e) {
            out.write("error: Temperature conversion service unavailable!");
            e.printStackTrace(); // For debugging
        } finally {
            out.flush();
            out.close();
        }
	}

}
