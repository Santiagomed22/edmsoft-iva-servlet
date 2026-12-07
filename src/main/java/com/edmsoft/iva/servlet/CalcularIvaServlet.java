package com.edmsoft.iva.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;

import com.edmsoft.iva.service.CalculadoraIvaService;
import com.edmsoft.iva.service.CalculadoraIvaService.ResultadoIva;
import com.edmsoft.iva.util.ValidadorEntrada;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "CalcularIvaServlet", urlPatterns = {"/calcular-iva"})
public class CalcularIvaServlet extends HttpServlet {

    private static final BigDecimal PORCENTAJE_IVA = new BigDecimal("19");

    private final ValidadorEntrada validador = new ValidadorEntrada();
    private final CalculadoraIvaService calculadora = new CalculadoraIvaService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        String nombre = req.getParameter("nombreProducto");
        String costoParam = req.getParameter("costoProducto");

        try {
            if (!validador.esTextoValido(nombre)) {
                throw new IllegalArgumentException("Debes ingresar el nombre del producto.");
            }

            BigDecimal costoOriginal = validador.parsearCostoPositivo(costoParam);
            ResultadoIva resultado = calculadora.calcular(nombre, costoOriginal, PORCENTAJE_IVA);

            renderizarRespuesta(resp.getWriter(), resultado);

        } catch (IllegalArgumentException ex) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            renderizarError(resp.getWriter(), ex.getMessage());
        }
    }

    private void renderizarRespuesta(PrintWriter out, ResultadoIva res) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"es\">");
        out.println("<head>");
        out.println("  <meta charset=\"UTF-8\">");
        out.println("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        out.println("  <title>Resultado IVA | Edmsoft</title>");
        out.println("  <link rel=\"stylesheet\" href=\"assets/css/output.css\">");
        out.println("</head>");
        out.println("<body class=\"min-h-screen bg-slate-950 text-slate-100 flex items-center justify-center p-4\">");
        out.println("  <main class=\"w-full max-w-md bg-slate-900 border border-slate-800 rounded-2xl shadow-xl p-8\">");
        out.println("    <span class=\"inline-block text-xs font-semibold uppercase tracking-wider text-emerald-400 bg-emerald-950/60 border border-emerald-800/60 px-3 py-1 rounded-full\">Cálculo Completado</span>");
        out.println("    <h1 class=\"mt-3 text-2xl font-bold text-white\">Resumen del Producto</h1>");
        out.println("    <div class=\"mt-6 divide-y divide-slate-800 border-y border-slate-800 text-sm\">");
        out.println("      <div class=\"py-3 flex justify-between\"><span class=\"text-slate-400\">Producto:</span><span class=\"font-medium text-white\">" + escaparHtml(res.nombreProducto()) + "</span></div>");
        out.println("      <div class=\"py-3 flex justify-between\"><span class=\"text-slate-400\">Costo original:</span><span class=\"font-medium text-slate-200\">$" + res.costoOriginal() + "</span></div>");
        out.println("      <div class=\"py-3 flex justify-between\"><span class=\"text-slate-400\">IVA (" + res.porcentajeIva() + "%):</span><span class=\"font-medium text-cyan-400\">$" + res.valorIva() + "</span></div>");
        out.println("      <div class=\"py-3.5 flex justify-between text-base\"><span class=\"font-semibold text-white\">Costo final:</span><span class=\"font-bold text-emerald-400\">$" + res.costoFinal() + "</span></div>");
        out.println("    </div>");
        out.println("    <a href=\"index.html\" class=\"mt-6 block w-full text-center rounded-lg bg-slate-800 hover:bg-slate-700 text-white font-medium py-2.5 text-sm transition\">Calcular otro producto</a>");
        out.println("  </main>");
        out.println("</body>");
        out.println("</html>");
    }

    private void renderizarError(PrintWriter out, String mensajeError) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"es\">");
        out.println("<head>");
        out.println("  <meta charset=\"UTF-8\">");
        out.println("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        out.println("  <title>Error de Validación | Edmsoft</title>");
        out.println("  <link rel=\"stylesheet\" href=\"assets/css/output.css\">");
        out.println("</head>");
        out.println("<body class=\"min-h-screen bg-slate-950 text-slate-100 flex items-center justify-center p-4\">");
        out.println("  <main class=\"w-full max-w-md bg-slate-900 border border-rose-900/60 rounded-2xl shadow-xl p-8\">");
        out.println("    <h1 class=\"text-xl font-bold text-rose-400\">Error en los datos</h1>");
        out.println("    <p class=\"mt-3 text-sm text-slate-300\">" + escaparHtml(mensajeError) + "</p>");
        out.println("    <a href=\"index.html\" class=\"mt-6 block w-full text-center rounded-lg bg-cyan-500 hover:bg-cyan-400 text-slate-950 font-semibold py-2.5 text-sm transition\">Volver al formulario</a>");
        out.println("  </main>");
        out.println("</body>");
        out.println("</html>");
    }

    private String escaparHtml(String texto) {
        return texto
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}