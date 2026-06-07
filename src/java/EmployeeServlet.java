import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jakarta.servlet.annotation.WebServlet;
import myapp.database.com.DataBase;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/EmployeeServlet") 
public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        try {

            DataBase db = new DataBase();
            Connection conn = db.getConnection();

            String sql = "SELECT * FROM empleados";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            out.println("<html>");
            out.println("<body>");
            out.println("<h2>Lista de Empleados</h2>");

            while (rs.next()) {

                out.println("ID: " + rs.getInt("id"));
                out.println(" - Nombre: " + rs.getString("nombre"));
                out.println(" - Departamento: " + rs.getString("departamento"));
                out.println("<br>");

            }

            out.println("</body>");
            out.println("</html>");

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {

            out.println("Error: " + e.getMessage());

        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);

    }

    @Override
    public String getServletInfo() {
        return "Servlet de empleados";
    }
}