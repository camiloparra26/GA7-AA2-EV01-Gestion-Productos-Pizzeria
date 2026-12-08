package co.pizzeria.ui;
import co.pizzeria.dao.ProductoDAO;
import co.pizzeria.model.Producto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
public class ProductoFrame extends JFrame {
    private final ProductoDAO dao=new ProductoDAO();
    private final JTextField nombre=new JTextField(14), descripcion=new JTextField(14), precio=new JTextField(8), categoria=new JTextField(10);
    private final DefaultTableModel modelo=new DefaultTableModel(new String[]{"ID","Nombre","Descripcion","Precio","Categoria"},0) {
        public boolean isCellEditable(int r,int c){return false;}
    };
    private final JTable tabla=new JTable(modelo);
    public ProductoFrame() {
        setTitle("FORNO - Gestion de productos"); setSize(850,520); setLocationRelativeTo(null); setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel formulario=new JPanel(new GridLayout(0,4,8,8)); formulario.setBorder(BorderFactory.createTitledBorder("Datos del producto"));
        formulario.add(new JLabel("Nombre")); formulario.add(nombre); formulario.add(new JLabel("Descripcion")); formulario.add(descripcion);
        formulario.add(new JLabel("Precio")); formulario.add(precio); formulario.add(new JLabel("Categoria")); formulario.add(categoria);
        JButton crear=new JButton("Registrar"), editar=new JButton("Actualizar"), borrar=new JButton("Eliminar"), limpiar=new JButton("Limpiar"), recargar=new JButton("Consultar");
        JPanel botones=new JPanel(); for(JButton b:new JButton[]{crear,editar,borrar,limpiar,recargar}) botones.add(b);
        JPanel arriba=new JPanel(new BorderLayout()); arriba.add(formulario,BorderLayout.CENTER); arriba.add(botones,BorderLayout.SOUTH);
        add(arriba,BorderLayout.NORTH); add(new JScrollPane(tabla),BorderLayout.CENTER);
        crear.addActionListener(e->insertar()); editar.addActionListener(e->actualizar()); borrar.addActionListener(e->eliminar()); limpiar.addActionListener(e->limpiar()); recargar.addActionListener(e->cargar());
        tabla.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting()) cargarSeleccion();});
        cargar();
    }
    private Producto leer() {
        if(nombre.getText().isBlank()||precio.getText().isBlank()||categoria.getText().isBlank()) throw new IllegalArgumentException("Nombre, precio y categoria son obligatorios.");
        BigDecimal valor=new BigDecimal(precio.getText().trim().replace(",",".")); if(valor.signum()<0) throw new IllegalArgumentException("El precio no puede ser negativo.");
        return new Producto(nombre.getText().trim(),descripcion.getText().trim(),valor,categoria.getText().trim());
    }
    private int idSeleccionado(){int f=tabla.getSelectedRow(); return f<0?-1:Integer.parseInt(modelo.getValueAt(f,0).toString());}
    private void insertar(){try{dao.insertar(leer()); aviso("Producto registrado."); limpiar(); cargar();}catch(Exception ex){error(ex);}}
    private void actualizar(){try{int id=idSeleccionado(); if(id<0) throw new IllegalArgumentException("Selecciona un producto."); Producto p=leer(); p.setId(id); if(dao.actualizar(p)) aviso("Producto actualizado."); limpiar(); cargar();}catch(Exception ex){error(ex);}}
    private void eliminar(){try{int id=idSeleccionado(); if(id<0) throw new IllegalArgumentException("Selecciona un producto."); if(JOptionPane.showConfirmDialog(this,"Confirmas eliminarlo?")==JOptionPane.YES_OPTION){dao.eliminar(id); cargar(); limpiar();}}catch(Exception ex){error(ex);}}
    private void cargar(){try{modelo.setRowCount(0); for(Producto p:dao.obtenerTodos()) modelo.addRow(new Object[]{p.getId(),p.getNombre(),p.getDescripcion(),p.getPrecio(),p.getCategoria()});}catch(SQLException ex){JOptionPane.showMessageDialog(this,"Error JDBC/MySQL: "+ex.getMessage());}}
    private void cargarSeleccion(){int f=tabla.getSelectedRow(); if(f>=0){nombre.setText(modelo.getValueAt(f,1).toString()); descripcion.setText(String.valueOf(modelo.getValueAt(f,2))); precio.setText(modelo.getValueAt(f,3).toString()); categoria.setText(modelo.getValueAt(f,4).toString());}}
    private void limpiar(){nombre.setText(""); descripcion.setText(""); precio.setText(""); categoria.setText(""); tabla.clearSelection();}
    private void aviso(String m){JOptionPane.showMessageDialog(this,m);}
    private void error(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);}
}
