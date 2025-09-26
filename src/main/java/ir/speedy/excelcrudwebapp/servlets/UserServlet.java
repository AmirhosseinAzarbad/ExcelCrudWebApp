package ir.speedy.excelcrudwebapp.servlets;

import ir.speedy.excelcrudwebapp.dtos.InsertUserDto;
import ir.speedy.excelcrudwebapp.models.User;
import ir.speedy.excelcrudwebapp.services.UserService;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/")
public class UserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    UserService userService;
    public UserServlet() {
        this.userService = new UserService();
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }

    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException , ServletException {
        String action = req.getServletPath();

        switch (action) {
            case "/users/v1/new":
                showNewForm(req,resp);
                break;
            case "/users/v1/insert":
                try {
                    insertUser(req,resp);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                break;
            case "/users/v1/delete":
                try {
                    deleteUser(req,resp);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                break;
            case "/users/v1/edit":
                showEditForm(req,resp);
                break;
            case "/users/v1/update":
                try {
                    updateUser(req,resp);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                break;
            case "/users/v1":
            default:
                userList(req,resp);

        }
    }

    private void showNewForm(HttpServletRequest req, HttpServletResponse resp) throws IOException , ServletException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/users-form.jsp");
        dispatcher.forward(req,resp);
    }

    private void insertUser(HttpServletRequest req, HttpServletResponse resp) throws IOException , SQLException {
        InsertUserDto insertUserDto = new InsertUserDto();
        insertUserDto.setId(req.getParameter("id"));
        insertUserDto.setName(req.getParameter("name"));
        insertUserDto.setLastName(req.getParameter("lastName"));
        insertUserDto.setBirthDate(req.getParameter("birthDate"));
        userService.insertUser(insertUserDto);
        resp.sendRedirect(req.getContextPath()+"/users/v1");

    }

    private void deleteUser(HttpServletRequest req, HttpServletResponse resp) throws IOException , SQLException {
         String id = req.getParameter("id");
         userService.deleteUserById(id);
         resp.sendRedirect(req.getContextPath()+"/users/v1");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws IOException , ServletException {
        String id = req.getParameter("id");
        User user = userService.getUserById(id);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/users-form.jsp");
        req.setAttribute("user", user);
        dispatcher.forward(req,resp);
    }

    private void updateUser(HttpServletRequest req, HttpServletResponse resp) throws IOException , SQLException {
        User updateUser = new User();
        updateUser.setId(req.getParameter("id"));
        updateUser.setName(req.getParameter("name"));
        updateUser.setLastName(req.getParameter("lastName"));
        updateUser.setBirthDate(req.getParameter("birthDate"));
        userService.updateUser(req.getParameter("id"),updateUser);
    }

    private void userList(HttpServletRequest req, HttpServletResponse resp) throws IOException , ServletException {
        List<User> userList = userService.readExcelFile();
        req.setAttribute("userList", userList);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/users.jsp");
        dispatcher.forward(req,resp);
    }
}
