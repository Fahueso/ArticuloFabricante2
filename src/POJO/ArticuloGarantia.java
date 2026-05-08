package POJO;

public class ArticuloGarantia extends Articulo{
    private int duracion;


    public ArticuloGarantia(int idArticulo, String nombre, int precio, boolean activo, Fabricante fabricante, int duracion) {
        super(idArticulo, nombre, precio, activo, fabricante);
        this.duracion = duracion;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    @Override
    public String toString() {
        return "ArticuloGarantia{" +
                "duracion=" + duracion +
                super.toString()+
                '}';
    }
}
