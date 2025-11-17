package com.example.tema;

import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class InversServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String text = req.getParameter("text");
        try (PrintWriter out = resp.getWriter()) {
            if (text == null) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("Lipseste parametrul 'text'.");
                return;
            }
            out.print(new StringBuilder(text).reverse().toString());
        }
    }
}
