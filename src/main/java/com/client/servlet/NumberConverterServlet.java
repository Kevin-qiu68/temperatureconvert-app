package com.client.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.client.convert.NumberConvertor;

/**
 * Servlet implementation class NumberConverterServlet
 */
@WebServlet("/NumberConverterServlet")
public class NumberConverterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public NumberConverterServlet() {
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
        String value = request.getParameter("value");
        
        PrintWriter out = response.getWriter();
        
        try {
            // Validate input parameters
            if (value == null || value.trim().isEmpty()) {
                out.write("error: Please provide a value!");
                return;
            }
            
            
            // Create SOAP client instance
            NumberConvertor client = new NumberConvertor();
            
            String result = client.convert2word(value);
            
            // Clean up the result (remove extra whitespace)
            if (result != null) {
                result = result.trim();
                // Capitalize first letter
                if (!result.isEmpty()) {
                    result = result.substring(0, 1).toLowerCase() + result.substring(1);
                }
            }
            
            // Return the converted text
            out.write(result != null ? result : "conversion failed");
            
        } catch (NumberFormatException e) {
            out.write("error: Invalid number format!");
        } catch (Exception e) {
            out.write("error: Number conversion service unavailable!");
            e.printStackTrace(); // For debugging
        } finally {
            out.flush();
            out.close();
        }
	}

}
