package controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Date;

import dao.FoundItemDAO;
import model.FoundItem;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/reportFound")
@MultipartConfig
public class ReportFoundServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        User user =
                (User) session.getAttribute("user");

        int userId =
                user.getUserId();


        String itemName =
                request.getParameter("item_name");

        String category =
                request.getParameter("category");

        String brand =
                request.getParameter("brand");

        String color =
                request.getParameter("color");

        String description =
                request.getParameter("description");

        String location =
                request.getParameter("location");

        String date =
                request.getParameter("date");


        // IMAGE
        Part imagePart =
                request.getPart("image");

        String imagePath = null;


        if (imagePart != null &&
            imagePart.getSize() > 0) {

            String fileName =
                    Paths.get(
                            imagePart.getSubmittedFileName()
                    ).getFileName().toString();


            String uploadPath =
                    getServletContext()
                    .getRealPath("")
                    + File.separator
                    + "images"
                    + File.separator
                    + "found";


            File uploadDir =
                    new File(uploadPath);

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }


            imagePart.write(
                    uploadPath
                    + File.separator
                    + fileName
            );


            imagePath =
                    "images/found/" + fileName;
        }


        FoundItem item =
                new FoundItem();

        item.setUserId(userId);
        item.setItemName(itemName);
        item.setCategory(category);
        item.setBrand(brand);
        item.setColor(color);
        item.setDescription(description);
        item.setFoundLocation(location);
        item.setFoundDate(Date.valueOf(date));
        item.setImagePath(imagePath);
        item.setStatus("AVAILABLE");


        FoundItemDAO dao =
                new FoundItemDAO();

        boolean result =
                dao.addFoundItem(item);


        if (result) {

            response.sendRedirect("success.html");

        } else {

            response.sendRedirect("error.html");
        }
    }
}