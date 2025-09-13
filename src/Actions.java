public class Actions {
    int id;
    String accion;
    
    public Actions(int id, String accion) {
        this.id = id;
        this.accion = accion;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getAccion() {
        return accion;
    }
    public void setAccion(String accion) {
        this.accion = accion;
    }

    @Override
    public String toString() {
        return "Acciones: [id=" + id + ", acción=" + accion + "]";
    }

}
