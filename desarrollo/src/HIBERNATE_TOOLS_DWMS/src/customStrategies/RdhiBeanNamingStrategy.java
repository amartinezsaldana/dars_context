package customStrategies;

import org.hibernate.cfg.reveng.DelegatingReverseEngineeringStrategy;
import org.hibernate.cfg.reveng.ReverseEngineeringSettings;
import org.hibernate.cfg.reveng.ReverseEngineeringStrategy;
import org.hibernate.cfg.reveng.TableIdentifier;

public class RdhiBeanNamingStrategy extends DelegatingReverseEngineeringStrategy {
	
private ReverseEngineeringSettings settings;

 public RdhiBeanNamingStrategy (ReverseEngineeringStrategy delegate) {
  super(delegate);
 }

 
//Queremos que las propiedades de las clases generadas sean mayusculas
 public String columnToPropertyName(TableIdentifier table, String column) {
	 return column.toUpperCase();  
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