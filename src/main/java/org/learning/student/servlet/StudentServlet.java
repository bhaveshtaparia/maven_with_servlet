package org.learning.student.servlet;


import org.learning.student.model.Student;
import org.learning.student.service.StudentService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class StudentServlet extends HttpServlet {

    private final StudentService service = new StudentService();

    public void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json");
        PrintWriter out = resp.getWriter();

        var students = service.getAll();

        resp.setStatus(HttpServletResponse.SC_OK);

        out.print("[");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);

            out.print("{\"id\": " + s.getId() + ", \"name\": \"" + s.getName() + "\"}");

            if (i < students.size() - 1) {
                out.print(",");
            }
        }
        out.print("]");
    }


    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");

        String idParam = req.getParameter("id");
        String ageParam = req.getParameter("age");

        String name = req.getParameter("name");
        if (name == null || name.isEmpty() || idParam==null || ageParam==null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println("{\"error\": \"Name, id, age is required\"}");
            return;
        }

        int id = Integer.parseInt(idParam);
        int age = Integer.parseInt(ageParam);
        service.add(id, name, age);

        resp.setStatus(HttpServletResponse.SC_CREATED);
        resp.getWriter().println("{\"message\": \"Student added\"}");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setContentType("application/json");
        String idParam = req.getParameter("id");

        if (idParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println("{\"error\": \"id is required\"}");
            return;
        }

        int id = Integer.parseInt(idParam);
        boolean removed = service.remove(id);

        if (!removed) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().println("{\"error\": \"Student not found\"}");
            return;
        }

        resp.setStatus(HttpServletResponse.SC_OK);
        resp.getWriter().println("{\"message\": \"Student deleted\"}");
    }

}