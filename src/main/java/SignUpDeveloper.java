import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.myjars.MyConnection;

public class SignUpDeveloper extends HttpServlet {
	public void service(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		Connection connection= MyConnection.connect();
		try {
			PreparedStatement preparedStatement=connection.prepareStatement("INSERT INTO user  VALUES (?, ?)");
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			int rowsAffected = preparedStatement.executeUpdate();
			if(rowsAffected > 0) {
				response.sendRedirect("success.html");
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect("errorsignup.html");
		}
		
	}
}
