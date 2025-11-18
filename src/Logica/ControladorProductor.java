package Logica;
import BaseDatos.ProductorDao;
import java.util.List;

/**
 *
 * @author BRAYAN
 */
public class ControladorProductor {

    private final ProductorDao productorDao = new ProductorDao();

    
    public String registrarProductor(Productor productor) {
    try {
        if (productorDao.existeProductor(productor.getNit())) {
            return " Ya existe un productor registrado con ese NIT.";
        }else{
            productorDao.insertarProductor(productor);
            return "Productor registrado correctamente.";
        }
    } catch (Exception e) {
        return "Error inesperado " + e.getMessage();
    }
}
    
    public Productor iniciarSesion(int nit, String clave) {
    Productor productor = productorDao.obtenerProductorPorNIT(nit);
    
    if (productor != null && (productor.getClave().equals(clave) && productor.getNit()==nit)) {
        return productor; 
    }
    return null; 
    }
    
    public boolean actualizarProductor(Productor productor) {
        if (productor == null){
            return false;
        }
        return productorDao.actualizarProductor(productor);
    }

    public void actualizarEstado(int nit, String estado){
        productorDao.actualizarEstado(nit, estado);
    }
    
    public List<Productor> listarProductores() {
        
        return productorDao.obtenerProductores();
        
    }
}
