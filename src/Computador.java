public class Computador {
    private int serial;
    private String marca;
    private float precio;

    public Computador() {

    }

    public Computador(int serial, String marca, float precio) {
        this.serial = serial;
        this.marca = marca;
        this.precio = precio;
    }

    public int getSerial() {
        return serial;
    }

    @Override
    public String toString() {
        return "Computador{" +
                "serial::" + serial +
                ", marca:'" + marca  +
                ", precio:" + precio + "\n";
    }
}
