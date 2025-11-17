package ExcepcionesPrograma;

public class AlreadyExistsException extends RuntimeException {

        private  boolean YaExiste;

        public AlreadyExistsException (boolean existencialismo){
            this.YaExiste=existencialismo;

        }



    public AlreadyExistsException(String message) {
        super(message);
    }
}
