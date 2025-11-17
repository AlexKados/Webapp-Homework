package com.example.tema;

import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class ParImparServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String nr = req.getParameter("numar");
        try (PrintWriter out = resp.getWriter()) {
            if (nr == null) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("Lipseste parametrul 'numar'.");
                return;
            }
            int n;
            try {
                n = Integer.parseInt(nr);
            } catch (NumberFormatException ex) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("Parametrul 'numar' trebuie sa fie intreg.");
                return;
            }
            String tip = (n % 2 == 0) ? "par" : "impar";
            out.print("Numarul " + n + " este " + tip + ".");
        }
    }
}
