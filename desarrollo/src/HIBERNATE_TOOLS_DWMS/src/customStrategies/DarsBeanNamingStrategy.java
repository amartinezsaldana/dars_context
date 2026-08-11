package customStrategies;

import org.hibernate.cfg.reveng.DelegatingReverseEngineeringStrategy;
import org.hibernate.cfg.reveng.ReverseEngineeringSettings;
import org.hibernate.cfg.reveng.ReverseEngineeringStrategy;
import org.hibernate.cfg.reveng.TableIdentifier;

public class DarsBeanNamingStrategy extends DelegatingReverseEngineeringStrategy {
	
@SuppressWarnings("unused")
private ReverseEngineeringSettings settings;

 public DarsBeanNamingStrategy (ReverseEngineeringStrategy delegate) {
  super(delegate);
 }

 
//Queremos que las propiedades de las clases generadas sean mayusculas
 public String columnToPropertyName(TableIdentifier table, String column) {
	 return column.toUpperCase();
 }
 
 public String tableToCompositeIdName(TableIdentifier tableIdentifier) {
	 String className = super.tableToClassName(tableIdentifier);
     return className+"Bean"+"ID";
 }
 
//Añadimos el Sufijo "Bean" al nombre de la clase
 public String tableToClassName(TableIdentifier tableIdentifier) {
       String className = super.tableToClassName(tableIdentifier);
       return className+"Bean";
}



@Override
public void setSettings(ReverseEngineeringSettings settings)
{ 
	settings.setCreateManyToOneForForeignKey(false); 
	settings.setCreateCollectionForForeignKey(false); 
	this.settings = settings; 
	super.setSettings(settings); 

}

}