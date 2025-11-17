package ExcepcionesPrograma;

public class DoesNotExistException extends RuntimeException{
    private boolean Existe;
    public DoesNotExistException (boolean existencialismo){
        this.Existe=existencialismo;
    }
    public boolean getExistencia(){
        return Existe;
    }
}
