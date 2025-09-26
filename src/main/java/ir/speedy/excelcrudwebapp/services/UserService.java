package ir.speedy.excelcrudwebapp.services;

import ir.speedy.excelcrudwebapp.DAO.UserDAO;
import ir.speedy.excelcrudwebapp.dtos.InsertUserDto;
import ir.speedy.excelcrudwebapp.models.User;
import ir.speedy.excelcrudwebapp.utils.ExcelHelper;
import javax.servlet.http.HttpServletResponse;

import javax.persistence.EntityNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class UserService {
    private final UserDAO userDAO = new UserDAO();
    private static final String FILE_PATH = "C:\\Users\\SPEEDY\\IdeaProjects\\ExcelCrudWebApp\\users.xlsx";
    private final ExcelHelper excelHelper = new ExcelHelper();


    public void insertUser(InsertUserDto enteredUser) throws IOException , SQLException {
        User user = new User();
        if (userDAO.selectUser(enteredUser.getId())!=null) {
            throw new IllegalArgumentException("User with id " + enteredUser.getId() + " already exists");
        }
        user.setId(enteredUser.getId());
        user.setName(enteredUser.getName());
        user.setLastName(enteredUser.getLastName());
        user.setBirthDate(enteredUser.getBirthDate());
        userDAO.insertUser(user);

        List<User> users = userDAO.selectAllUsers();
        excelHelper.writeExcelToDisk(FILE_PATH,users);
    }

    public void createExcelFile(HttpServletResponse response) throws IOException {
        List<User> userList = userDAO.selectAllUsers();
        excelHelper.writeExcelToResponse(userList,response);
    }

    public List<User> readExcelFile() throws IOException {
        return excelHelper.readExcel(FILE_PATH);
    }

    public void updateUser(String  id, User updatedUser) throws IOException, SQLException {
        User user = userDAO.selectUser(id);
        if (user == null)
            throw new EntityNotFoundException("User not found");
        if (updatedUser.getName() != null)
            user.setName(updatedUser.getName());
        if (updatedUser.getLastName() != null)
            user.setLastName(updatedUser.getLastName());
        if (updatedUser.getBirthDate() != null)
            user.setBirthDate(updatedUser.getBirthDate());
        userDAO.insertUser(user);

        excelHelper.updateExcel(FILE_PATH, id, user);
    }

    public void deleteUserById(String id) throws IOException , SQLException {
        userDAO.deleteUser(id);
        excelHelper.deleteExcelRow(FILE_PATH, id);
    }

    public User getUserById(String id) {
        User user = userDAO.selectUser(id);
        if (user == null)
            throw new EntityNotFoundException("User not found");
        return user;
    }
}
