import javax.swing.JOptionPane;

public class VerificadorPrimoa {
    public static void main(String[] args) {
        // Pedimos el número usando la "ventanita"
        String entrada = JOptionPane.showInputDialog("Ingresa un número para verificar:");
        int numero = Integer.parseInt(entrada);

        // Llamamos al método que creamos abajo
        if (esPrimo(numero)) {
            JOptionPane.showMessageDialog(null, numero + " es un número primo.");
        } else {
            JOptionPane.showMessageDialog(null, numero + " NO es un número primo.");
        }
    }

    // Método que devuelve true si es primo y false si no [cite: 117]
    public static boolean esPrimo(int n) {
        if (n <= 1) return false;
        int contadorDivisores = 0;

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                contadorDivisores++;
            }
        }
        // Un número es primo si solo tiene 2 divisores: 1 y él mismo [cite: 136]
        return contadorDivisores == 2;
    }
}
