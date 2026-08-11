package restMethods.app;

import java.util.HashSet;
import java.util.Set;

import javax.ws.rs.core.Application;

import restMethods.ChangePwdAD;
import restMethods.CheckActionChangeOwnPwd;
import restMethods.CheckPwdAD;
import restMethods.GetPassExpirationTime;
import restMethods.login.HiLoginAD;
import restMethods.menu.FacebookMenu;
import restMethods.menu.GeoIpMenu;
import restMethods.menu.Hi1Menu;
import restMethods.menu.HiAdminLEAsMenu;
import restMethods.menu.HiAdminUsersMenu;
import restMethods.menu.HiLeMenu;
import restMethods.menu.HiMenu;
import restMethods.menu.LecMenu;
import restMethods.menu.MetadataPictureMenu;
import restMethods.menu.OficioMenu;
import restMethods.menu.PreAltasMenu;
import restMethods.menu.PredatorMenu;
import restMethods.menu.SgiMenu;
import restMethods.menu.TwitterMenu;
import restMethods.menu.WarrantMenu;
import restMethods.userUtils.CleanDataOnExit;
import restMethods.userUtils.GetUserRoles;


/**
 * Clase que indicará cuales son los metodos que se </br>
 * incluiran en nuestro servicio rest. </br>
 * </br>
 * En caso de querer añadir un nuevo metodo a nuestro </br>
 * servicio tendremos que seguir los siguientes pasos: </br>
 * </br>
 * 1- Crear la clase dentro de restMethods(configurando correctamente el parametro de clase @Path) </br>
 * 2- Implementar la nueva clase creada </br>
 * 3- Añadir a la variable Classes la nueva clase creada</br>
 * </br>
 * @author Alvaro
 *
 */
public class RestApplication extends Application {
	
	@Override
	public Set<Class<?>> getClasses() {
		Set<Class<?>> classes = new HashSet<Class<?>>();

		/*****************Menus****************/
		classes.add(PreAltasMenu.class);
		classes.add(HiAdminUsersMenu.class);
		classes.add(HiMenu.class);
		classes.add(Hi1Menu.class);
		classes.add(HiLeMenu.class);
		classes.add(HiAdminLEAsMenu.class);
		classes.add(WarrantMenu.class);
		classes.add(SgiMenu.class);
		
		/*****************Menus UAH****************/
		classes.add(FacebookMenu.class);
		classes.add(GeoIpMenu.class);
		classes.add(MetadataPictureMenu.class);
		classes.add(TwitterMenu.class);
		classes.add(PredatorMenu.class);
		
		/*****************Login****************/
		classes.add(HiLoginAD.class);
		classes.add(GetUserRoles.class);
		
		/****************ExpirationTime****************/
		classes.add(GetPassExpirationTime.class);
		
		/************Borrado de datos**********/
		classes.add(CleanDataOnExit.class);
		
		/***********Cambio de Password*********/
		classes.add(ChangePwdAD.class);
		classes.add(CheckPwdAD.class);
		
		/****************LECRIM*******************/
		classes.add(LecMenu.class);
		classes.add(OficioMenu.class);
		
		/**********Comprobacion de Acciones de Usuario********/
		classes.add(CheckActionChangeOwnPwd.class);
		
		return classes;
	}

}
