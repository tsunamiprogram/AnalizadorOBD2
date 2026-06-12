
/**
 *
 * @author BGLDev
 */
public class SerialConnection {
    //Conexion con ELM327
     private boolean conectado = false;
    public boolean conectarPuerto(String nombrePuerto) {
        // Simula la apertura del puerto COM serial
        this.conectado = true;
        return true;
    }
    
    public void enviarComando(String comando) {
        System.out.println("Enviando al coche: " + comando);
    }
}
