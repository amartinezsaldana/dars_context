package utilities;

import java.sql.Connection;

public class ConexionDebug {

    private Connection con;
    private String fecha;
    private String clase;

    /**
     * @param con
     * @param fecha
     * @param clase
     */
    public ConexionDebug(Connection con, String fecha, String clase) {
        super();
        this.con = con;
        this.fecha = fecha;
        this.clase = clase;
    }


    /**
     * @return Devuelve el valor de clase.
     */
    public String getClase() {
        return clase;
    }
    /**
     * @param Asigna a clase el valor de clase.
     */
    public void setClase(String clase) {
        this.clase = clase;
    }
    /**
     * @return Devuelve el valor de con.
     */
    public Connection getCon() {
        return con;
    }
    /**
     * @param Asigna a con el valor de con.
     */
    public void setCon(Connection con) {
        this.con = con;
    }
    /**
     * @return Devuelve el valor de fecha.
     */
    public String getFecha() {
        return fecha;
    }
    /**
     * @param Asigna a fecha el valor de fecha.
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}