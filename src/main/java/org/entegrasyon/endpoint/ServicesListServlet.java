package org.entegrasyon.endpoint;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class ServicesListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<html><body><h2>Edevlet Services</h2><ul>");
        out.println("<li>OnlineEDevletEntegrasyonWs");
        out.println("  <ul>");
        out.println("    <li><a href=\"services/OnlineEDevlet?wsdl\">WSDL</a>");
        out.println("      <ul>");
        out.println("        <li><code>beyanBilgisiSorgula</code></li>");
        out.println("        <li><code>sicilSorgulama</code></li>");
        out.println("        <li><code>borcSorgula</code></li>");
        out.println("        <li><code>tahakkukSorgula</code></li>");
        out.println("        <li><code>tahsilatSorgula</code></li>");
        out.println("      </ul>");
        out.println("    </li>");
        out.println("    <li><a href=\"services/OnlineEDevletOdeme?wsdl\">WSDL</a>");
        out.println("      <ul>");
        out.println("        <li><code>PreparePaymentOrder</code></li>");
        out.println("      </ul>");
        out.println("      <ul>");
        out.println("        <li><code>NotifyPayment</code></li>");
        out.println("      </ul>");
        out.println("      <ul>");
        out.println("        <li><code>GetMerchantPaymentDetails</code></li>");
        out.println("      </ul>");
        out.println("      <ul>");
        out.println("        <li><code>GetMerchantPaymentDetails</code></li>");
        out.println("      </ul>");
        out.println("      <ul>");
        out.println("        <li><code>DoGeneralReconciliation</code></li>");
        out.println("      </ul>");
        out.println("      <ul>");
        out.println("        <li><code>DoBankReconciliation</code></li>");
        out.println("      </ul>");
        out.println("      <ul>");
        out.println("        <li><code>DoTransactionTypeAndBankReconciliation</code></li>");
        out.println("      </ul>");
        out.println("      <ul>");
        out.println("        <li><code>GetPaymentsByBankAndTransactionType</code></li>");
        out.println("      </ul>");
        out.println("    </li>");
        out.println("  </ul>");
        out.println("</ul></body></html>");
    }
}
