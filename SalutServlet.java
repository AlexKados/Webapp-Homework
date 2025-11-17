package com.example.tema;

import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class SalutServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = req.getParameter("name");
        if (name == null || name.isBlank()) name = "prieten";
        try (PrintWriter out = resp.getWriter()) {
            out.print("Salut, " + name + "! Bine ai venit!");
        }
    }
}
