package utilities;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.TimeZone;

/**
 * Esta clase describe un objeto Calendario el cual representará fechas y horas
 * @see BDobject
 */
public class Calendario {
    private GregorianCalendar time;
    private Locale locale =  new Locale("ES","es");
    private SimpleDateFormat formatoSoloFecha = new SimpleDateFormat("dd/MM/yyyy",locale);
    private SimpleDateFormat formatoSoloFecha2 = new SimpleDateFormat("yyyy-MM-dd",locale);
    private SimpleDateFormat formatoFechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm",locale);
    private SimpleDateFormat formatoSoloHora = new SimpleDateFormat("HH:mm:ss",locale);
    private SimpleDateFormat formatoCodigo = new SimpleDateFormat("ddMMyy",locale);
    private SimpleDateFormat formatoClave14 = new SimpleDateFormat("yyyyMMddHHmmss",locale);
    private SimpleDateFormat formatoClave17 = new SimpleDateFormat("yyyyMMddHHmmssS",locale);
    private SimpleDateFormat formatoFechaHora2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss",locale);
    //private SimpleDateFormat otro = new SimpleDateFormat("EEEE E MMMM M yyyy/MM/dd hh:mm:ss aa zz : zzzzzz",locale);
    private SimpleDateFormat otro = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss +0000",locale);
    private TimeZone pdt	= TimeZone.getTimeZone("Europe/Madrid"); // GMT+01:00



	/**
     * Método utilizado para devolver el número de días del mes
     * @return
     */
    public int getDiasMes(){
    	return this.time.getActualMaximum(Calendar.DAY_OF_MONTH);
    }

    /**
     * Constructor de la clase
     * @param  milis Construye un calendario a partir de un objeto Date

     */

    public Calendario() {
        this(new Date());
    }

    /**
     * Constructor de la clase
     * @param  milis Construye un calendario a partir de un objeto Date

     */

    public Calendario(java.util.Date date) {
        this.time=(GregorianCalendar) GregorianCalendar.getInstance(pdt);
        this.time.setTime(date);
    }

    /**
     * Constructor de la clase
     * @param  milis Construye un calendario a partir del número de milisegundos.

     */
    public Calendario(long milis) {
        this.time=(GregorianCalendar) GregorianCalendar.getInstance(pdt);
        this.time.setTime(new Date(milis));
    }

    /**
     * Constructor de la clase
     * @param  milis Construye un calendario a partir de un GregorianCalendar

     */
    public Calendario(GregorianCalendar calendar) {

        this.time=(GregorianCalendar) GregorianCalendar.getInstance(pdt);
        this.time.setTime(calendar.getTime());
    }

    /**
     * Devuelve una clave de 14 caracteres basada en la fecha

     */
    public String getClave() {
        return formatoClave14.format(this.time.getTime());
    }

    /**
     * Devuelve una clave de 17 caracteres basada en la fecha

     */
    public String getClaveLiid() {
        return formatoClave17.format(this.time.getTime());
    }


    /**
     * Devuelve el dia con formato 0d

     */
    public String getDiaFormateando(){
        SimpleDateFormat formatoDia = new SimpleDateFormat("dd",locale);
        return formatoDia.format(this.time.getTime());
    }

    public int getUltimoDiaMes(){
        return this.time.getActualMaximum(GregorianCalendar.DAY_OF_MONTH);
    }

    /**
     * Devuelve el mes con formato 0m

     */
    public String getMesFormateando(){
        SimpleDateFormat formatoMes = new SimpleDateFormat("MM",locale);
        return formatoMes.format(this.time.getTime());
    }

    /**
     * Devuelve el año con formato yyyy

     */
    public String getAnoFormateando(){
        SimpleDateFormat formatoMes = new SimpleDateFormat("yyyy",locale);
        return formatoMes.format(this.time.getTime());
    }

    /**
     * Devuelve el orden en la semana, se realizan cambios para ajustar semana empieza en lunes

     */
    public int getDiaSemana(){
        int diaSemana=time.get(Calendar.DAY_OF_WEEK);
        if (diaSemana==1) diaSemana=7;
        else diaSemana--;
        return (diaSemana);
    }

    public int getDiaMes(){
        int diaMes=time.get(Calendar.DAY_OF_MONTH);
        return (diaMes);
    }

    public int getDiaAnio(){
        int diaMes=time.get(Calendar.DAY_OF_YEAR);
        return (diaMes);
    }


    /**
     * Devuelve el orden del mes, recordando que comienza en 0

     */
    public int getMes(){
        int mes=time.get(Calendar.MONTH)+1;
        return mes;
    }

    /**
     * Devuelve el la hora en formato numerico, recordando que comienza en 0

     */
    public int getNumHora(){
        int hora=time.get(Calendar.HOUR_OF_DAY);
        return hora;
    }

    /**
     * Devuelve el literal del mes

     */
    public String getNombreMes(){
        SimpleDateFormat nombreMes = new SimpleDateFormat("MMMM",locale);
        nombreMes.setTimeZone(pdt);
        return nombreMes.format(this.time.getTime());
    }

    /**
     * Devuelve el año

     */
    public int getAno(){
        int ano=time.get(Calendar.YEAR);
        return ano;
    }

    /**
     * Devuelve el literal del dia de la semana

     */
    public String getNombreDia(){
        SimpleDateFormat nombreDia = new SimpleDateFormat("EEEE",locale);
        nombreDia.setTimeZone(pdt);
        return nombreDia.format(this.time.getTime());
    }

    /**
     * Este metodo publico, Es el encargado de devolver la fecha del calendario, en cualquier formato que le especifiquemos teniendo en cuente que:<br>
     *
     *					y .- Representa los dígitos del año.<br>
     *					M.- Representa los dígitos del mes.<br>
     *					d .- Representa los dígitos de los dias.<br>
     *					H.- Representa los dígitos de las horas.<br>
     *					m.- Representa los dígitos de los minutos.<br>
     *					s .-	Representa los dígitos de los segundos.<br><br>
     *
     *					Ej.-		objXCECalendar.getFechaFormato("dd/MM/yyy HH:mm:ss");<br>
     *
     * @param String <code>formato</code> Formato al que deseamos formatear la fecha de nuestro calendario.

     */
    public String getFechaFormato(String formato) {
        SimpleDateFormat fechaFormato = new SimpleDateFormat(formato, locale);
        fechaFormato.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
        return fechaFormato.format(this.time.getTime());
    }

    /**
     * Constructor de la clase, a partir de una cadena que representa una fecha/hora.
     * Esta fecha/hora debe tener los siguientes formatos: dd/mm/aaaa hh24:mi:ss ó dd/mm/aaaa
     * @param  fechaHora cadena que representa una fecha hora.

     */
    public Calendario(String fechaHora) throws IOException{
        this.time=(GregorianCalendar) GregorianCalendar.getInstance(pdt);
        setFecha(fechaHora);
    }

    public void setFecha(String fechaHora) throws IOException{
        int _day=0,_month=0,_year=0,_horas=0,_minutos=0,_segundos=0;
        StringTokenizer _separadorFechaHora = new StringTokenizer(fechaHora," ");
        if (_separadorFechaHora.countTokens()==2){
            String _fecha=_separadorFechaHora.nextToken();
            StringTokenizer _separadorFecha = new StringTokenizer(_fecha,"/");
            _day=new Integer(_separadorFecha.nextToken()).intValue();
            _month=new Integer(_separadorFecha.nextToken()).intValue();
            String _s=_separadorFecha.nextToken();
            if (_s.length()!=4)
                throw new IOException("Utilizando este constructor de fecha el anyo debe de ser de cuatro digitos, si dispone de solo dos digitos para el anyo utilize el constructor que hay con Date ");
            _year=new Integer(_s).intValue();
            String _hora=_separadorFechaHora.nextToken();
            StringTokenizer _separadorHora = new StringTokenizer(_hora,":");
            if(_separadorHora.hasMoreElements())
            	_horas=new Integer(_separadorHora.nextToken()).intValue();
            if(_separadorHora.hasMoreElements())
            	_minutos=new Integer(_separadorHora.nextToken()).intValue();
            if(_separadorHora.hasMoreElements())
            	_segundos=new Integer(_separadorHora.nextToken()).intValue();
        }
        else if (_separadorFechaHora.countTokens()==1){
            String _fecha=_separadorFechaHora.nextToken();
            StringTokenizer _separadorFecha = new StringTokenizer(_fecha,"/");
            _day=new Integer(_separadorFecha.nextToken()).intValue();
            _month=new Integer(_separadorFecha.nextToken()).intValue();
            String _s=_separadorFecha.nextToken();
            if (_s.length()!=4)
                throw new IOException("Utilizando este constructor de fecha el anyo debe de ser de cuatro digitos, si dispone de solo dos digitos para el anyo utilize el constructor que hay con Date ");
            _year=new Integer(_s).intValue();
            _horas=0;
            _minutos=0;
            _segundos=0;
        }

        setFecha(_year,_month,_day,_horas,_minutos,_segundos);

    }


    /**
     * Metodo que pone el dia mes y año del calendario
     * @param  dia
     * @param  mes
     * @param  ano

     */
    public void setFecha(int aaaa,int mm, int dd, int hh, int mi, int ss) throws IOException {
        this.time.set(aaaa,mm-1,dd,hh,mi,ss);
    }


    /**
     * Metodo que ajusta la hora a la siguiente hora 0 minutos
     * @param  dia
     * @param  mes
     * @param  ano

     */
    public void ajustarASiguienteHora() throws IOException {
        Calendario ahora = new Calendario();
        //Ajustamos la hora a la siguiente
        this.time.set(Calendar.HOUR_OF_DAY,(ahora.getNumHora()+1));
        //Ponemos los minutos a 00
        this.time.set(Calendar.MINUTE,0);
    }


    /**
     * Metodo añade dias al calendario
     * @param  numeroDias

     */
    public void sumarAnyos(int numeroAnyos) {
        this.time.add(Calendar.YEAR,numeroAnyos);
    }

    public void sumarDia(int numeroDias) {
        this.time.add(Calendar.DATE,numeroDias);
    }

    public void sumarMinutos(int minutos) {
        this.time.add(Calendar.MINUTE,minutos);
    }


    /**
     * Devuelve el valor del atributo time
     * @return Un Objeto Calendar en la franja horaria correspondiente a España

     */
    public Calendar getTime(){
        return this.time;
    }

    /**
     * Devuelve la fecha segun el formato especificado en atributo formatoFechaHora
     * @return Una cadena que representa al caledario con el formato dd/mm/aaaa hh24:mi:ss

     */
    public String toString(){
    	String fecha = this.otro.format(this.time.getTime());
    	fecha = fecha.replaceAll("á","a");
    	fecha = fecha.replaceAll("é","e");
    	fecha = fecha.replaceAll("í","i");
    	fecha = fecha.replaceAll("ó","o");
    	fecha = fecha.replaceAll("ú","u");
    	return fecha;
    }

    /**
     * Devuelve la fecha segun el formato especificado en atributo formatoSoloFecha
     * @return Una cadena que representa al caledario con el formato dd/mm/aaaa

     */
    public String getFecha(){

        return this.formatoSoloFecha.format(this.time.getTime());
    }
    /**
     * Devuelve la fecha segun el formato especificado en atributo formatoSoloFecha
     * @return Una cadena que representa al caledario con el formato dd/mm/aaaa

     */
    public String getFecha2(){

        return this.formatoSoloFecha2.format(this.time.getTime());
    }
    /**
     * Devuelve la fecha segun el formato especificado en atributo formatoSoloHora
     * @return Una cadena que representa al caledario con el formato hh24:mi:ss

     */
    public String getHora(){
        return this.formatoSoloHora.format(this.time.getTime());
    }

    /**
     * Devuelve la solo la hora en formato hh24
     * @return

     */
    public String getHoraFormateada(){
        SimpleDateFormat horaFormateada = new SimpleDateFormat("HH",locale);
        return horaFormateada.format(this.time.getTime());
    }
    /**
     * Devuelve la solo los minutos mm
     * @return

     */
    public String getMinutoFormateada(){
        SimpleDateFormat minutoFormateada = new SimpleDateFormat("mm",locale);
        return minutoFormateada.format(this.time.getTime());
    }
    /**
     * Devuelve la solo la hora y los minutos con formato hh24:mi
     * @return

     */
    public String getHoraMinutosFormateados(){
        SimpleDateFormat horasMinutoFormateada = new SimpleDateFormat("HH:mm",locale);
        return horasMinutoFormateada.format(this.time.getTime());
    }
    /**
     * Devuelve la solo la hora en formato hh24:mi
     * @return

     */
    public String getHoraMinutoFormateada(){
        SimpleDateFormat horaMinuto = new SimpleDateFormat("HH:mm",locale);
        return horaMinuto.format(this.time.getTime());
    }

    /**
     * Devuelve la fecha segun el formato especificado en atributo formatoCodigo
     * @return Una cadena que representa al caledario con el formato ddmmaa

     */
    public String getFormatoCodigo(){
        return this.formatoCodigo.format(this.time.getTime());
    }

    /**
     * Devuelve la fecha segun el formato especificado en atributo formatoCodigo
     * @return Una cadena que representa al caledario con el formato ddmmaa

     */
    public String getFormatoFechaHora(){
        return this.formatoFechaHora.format(this.time.getTime());
    }
    public String getFormatoFechaHora2(){
        return this.formatoFechaHora2.format(this.time.getTime());
    }

    /**
     * Devuelve la fecha en formato SQL para facilitar el trabajo con base de datos
     * El formato de la cadena que devuelve es por ej. to_date('01/12/2002 23:00:00','dd/mm/yyyy hh24:mi:ss')
     * @return una cadena que representa la hora para insertar/modificar en la BB.DD.

     */
    public String getSQLFormat(){
        return "to_date('" +this.getFormatoFechaHora() + "','dd/mm/yyyy hh24:mi:ss')";
    }

    /**
     * Compara con otro objeto calendario devoviendo true si
     * @return boolean a true si el calendario enviado es antes

     */
    public boolean isBefore(Calendario cal){
        return this.getTime().before(cal.getTime());
    }

    public boolean isAfter(Calendario cal){
        return this.getTime().after(cal.getTime());
    }



    /**
     *Devuelve el número de días habiles dadas 2 fechas
     * @param ini
     * @param fin
     * @return
     */
	public static synchronized int getDiasHabiles(Calendario ini, Calendario fin){

		int dias = fin.getDiaAnio()-ini.getDiaAnio();
		int festivos=0;
		while (ini.getDiaAnio()<fin.getDiaAnio()){
			int weekday = ini.getDiaSemana();
			int suma = 6-weekday; //6 es el sabado
			if (weekday>5)
				festivos++;
			if(suma<1)
				suma=1;
		   ini.sumarDia(suma);
		}

		return dias-festivos;
	}

}