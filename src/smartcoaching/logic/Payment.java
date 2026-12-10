/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartcoaching.logic;

/**
 *
 * @author alhas
 */
public class Payment {

    private String status = "pending";

    public String getStatus() {
        return status;
    }

    public boolean isPaid() {
        return status.equals("completed");
    
    }
    public void openPayPal() throws Exception {
    java.awt.Desktop.getDesktop().browse(
        new java.net.URI("https://www.sandbox.paypal.com/")
    );
}
}
