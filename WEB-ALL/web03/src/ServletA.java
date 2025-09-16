import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet({"/ServletA","/x/y/ServletA"})
public class ServletA extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//         重定向
//       相对路径,http://localhost:8080/web03/ServletA
//        ->http://localhost:8080/web03/ServletB
//            System.out.println("ServletA");
//            resp.sendRedirect("ServletB");

//        http://localhost:8080/web03/x/y/ServletA
//        ->http://localhost:8080/web03/x/y/ServletB
//        ServletB，导致被认为是相对路径，所以去除ServletA，
//        添加ServletB，导致找不到，所以相对路径是与前端的相对路径写法一样

//      绝对路径：要添加项目的上下文
//        resp.sendRedirect("/web03/ServletB");
//        resp.sendRedirect(req.getServletContext().getContextPath()+"/ServletB");

//         当上下文为/的时候，则前端和重定向都不需要加上下文了
//        http://localhost:8080/ServletA->http://localhost:8080/ServletB
        resp.sendRedirect("/ServletB");




//        请求转发
//        相对路径的写法与前端和重定向一致
//        req.getRequestDispatcher("ServletB").forward(req,resp);
//        绝对路径：不需要添加项目的上下文
//          req.getRequestDispatcher("/ServletB").forward(req,resp);
    }

}
