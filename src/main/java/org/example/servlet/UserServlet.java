package org.example.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.User;
import org.example.service.UserService;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {
    private UserService userService = new UserService();

    @Override
    public void doPost(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        Integer id = Integer.parseInt(httpServletRequest.getParameter("id"));
        String name = httpServletRequest.getParameter("name");
        String email = httpServletRequest.getParameter("email");
        String mobile = httpServletRequest.getParameter("mobile");

        if(id == null || email == null || name == null || mobile == null)
        {
            //return 400
            httpServletResponse.setStatus(400);
            httpServletResponse.setContentType("application/json");
            httpServletResponse.getWriter().write(
                    "{\n" +
                            "    \"message\": \"Some fields are missing\"\n" +
                            "}"
            );
        }

        User user = new User(id,name,email,mobile);

        userService.createUser(user);

        httpServletResponse.setContentType("application/json");

        // return json user
        httpServletResponse.getWriter().write(
                "{\n" +
                        "    \"message\": \"User Added Successfully\"\n" +
                        "}"
        );
    }
    @Override
    public void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        String idParam = httpServletRequest.getParameter("id");

        if(idParam == null){
            //get all
            List<User> users = userService.getAllUsers();
            httpServletResponse.setStatus(200);
            httpServletResponse.setContentType("application/json");
            httpServletResponse.getWriter().write(usersToJson(users));

            return;
        }
        Integer id = Integer.parseInt(idParam);

        User userResp = userService.getUserById(id);
        if(userResp == null){
            httpServletResponse.setStatus(404);
            httpServletResponse.setContentType("application/json");
        }
        //return 200 user

        httpServletResponse.setStatus(200);
        httpServletResponse.setContentType("application/json");
        httpServletResponse.getWriter().write(userToJson(userResp));

    }
    @Override
    public void doDelete(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse){

    }
    @Override
    public void doPut(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse){

    }
    private String userToJson(User user){
        return "{\n" +
                "    \"id\" : "+user.getId()+",\n" +
                "    \"name\" : \""+user.getName()+"\",\n" +
                "    \"email\" : \""+user.getEmail()+"\",\n" +
                "    \"mobile\" : \""+user.getMobile()+"\"\n" +
                "}";
    }

    private String usersToJson(List<User> users){
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");

        for(int i = 0; i < users.size(); i++){
            stringBuilder.append(userToJson(users.get(i)));
            if(i<users.size()-1){
                stringBuilder.append(",");
            }
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
