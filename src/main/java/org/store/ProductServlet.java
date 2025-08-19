package org.store;

import com.google.gson.Gson;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        List<Product> products = ProductRepository.getProducts();
        PrintWriter out = resp.getWriter();
        Gson gson = new Gson();
        out.print(gson.toJson(products));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = req.getParameter("name");
        String price = req.getParameter("price");

        if (name == null || price == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Name and price required");
            return;
        }

            ProductRepository.addProduct(name, Double.parseDouble(price));
            resp.setStatus(HttpServletResponse.SC_CREATED);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = req.getParameter("name");
        String price = req.getParameter("price");

        if (name == null || price == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Name and price required");
            return;
        }

            ProductRepository.updateProduct(name, Double.parseDouble(price));
            resp.setStatus(HttpServletResponse.SC_OK);

    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = req.getParameter("name");

        if (name == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Name required");
            return;
        }

        ProductRepository.removeProductByName(name);
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}