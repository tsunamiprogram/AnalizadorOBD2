
/**
 *
 * @author BGLDev
 */
public class OBDProcessor {

    public int calcularRPM(int byteA, int byteB) {
        return ((byteA * 256) + byteB) / 4;
    }
}
