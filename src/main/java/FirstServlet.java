import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class FirstServlet extends GenericServlet {
    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html"); //tomcat convert it into jsp and --> then its send to browser
        PrintWriter out=res.getWriter();
        out.println("<h2>Hello this is my first servlet ..!</h2>");

    }
}
