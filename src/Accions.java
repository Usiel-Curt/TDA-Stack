public class Accions {
   protected int ID;
   protected String accion;

    public int getid(){return ID;}
    public void setid(int id){this.ID = id;}

    public String getAccion(){return accion;}
    public void setAccion(String accion){this.accion= accion;}

    public Accions(int id, String accion){
        this.ID = id;
        this.accion = accion;

    }

    void mostrarInfo(){
        System.out.println("Id: " + this.ID + " accion:"+this.accion);
    }
}
