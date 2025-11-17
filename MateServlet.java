package com.example.tema;

import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class MateServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String aStr = req.getParameter("a");
        String bStr = req.getParameter("b");
        String operatie = req.getParameter("operatie");

        try (PrintWriter out = resp.getWriter()) {
            if (aStr == null || bStr == null || operatie == null) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("Parametri necesari: a, b, operatie (adunare|scadere|inmultire|impartire).");
                return;
            }

            double a, b;
            try {
                a = Double.parseDouble(aStr);
                b = Double.parseDouble(bStr);
            } catch (NumberFormatException ex) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("Parametrii a si b trebuie sa fie numerici.");
                return;
            }

            String op = operatie.trim().toLowerCase();
            switch (op) {
                case "adunare":
                case "suma":
                case "plus":
                    out.print("Suma este " + (a + b) + ".");
                    break;
                case "scadere":
                case "minus":
                    out.print("Diferenta este " + (a - b) + ".");
                    break;
                case "inmultire":
                case "înmulțire":
                case "produs":
                case "x":
                    out.print("Produsul este " + (a * b) + ".");
                    break;
                case "impartire":
                case "împărțire":
                case "divide":
                case "/":
                    if (b == 0) {
                        resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                        out.print("Eroare: impartire la 0 nu este permisa.");
                    } else {
                        out.print("Catul este " + (a / b) + ".");
                    }
                    break;
                default:
                    resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    out.print("Operatie necunoscuta. Foloseste: adunare | scadere | inmultire | impartire.");
            }
        }
    }
}
