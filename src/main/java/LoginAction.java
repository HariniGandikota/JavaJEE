import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter; 

@WebServlet("/LoginAction")
public class LoginAction extends GenericServlet {
    public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
        String userid = request.getParameter("uid");
        String password = request.getParameter("pass");
        PrintWriter out = response.getWriter();
        if (userid != null && userid.equals(password)) {
            out.println("login successfull");
        } else {
            out.println("userid and password not matched"); 
        }
    }
}
