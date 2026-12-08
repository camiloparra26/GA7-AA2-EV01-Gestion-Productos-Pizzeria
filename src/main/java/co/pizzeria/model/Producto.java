package co.pizzeria.model;
import java.math.BigDecimal;
public class Producto {
    private int id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private String categoria;
    public Producto(int id,String nombre,String descripcion,BigDecimal precio,String categoria) {
        this.id=id; this.nombre=nombre; this.descripcion=descripcion; this.precio=precio; this.categoria=categoria;
    }
    public Producto(String nombre,String descripcion,BigDecimal precio,String categoria) { this(0,nombre,descripcion,precio,categoria); }
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
    public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
    public BigDecimal getPrecio(){return precio;} public void setPrecio(BigDecimal v){precio=v;}
    public String getCategoria(){return categoria;} public void setCategoria(String v){categoria=v;}
}
