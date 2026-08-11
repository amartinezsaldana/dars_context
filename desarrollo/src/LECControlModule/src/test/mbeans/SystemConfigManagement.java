package test.mbeans;

import java.lang.management.ManagementFactory;

import javax.management.InstanceAlreadyExistsException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;
import javax.naming.InitialContext;

public class SystemConfigManagement {

	public static void main(String[] args) throws MalformedObjectNameException, InterruptedException,
			InstanceAlreadyExistsException, MBeanRegistrationException, NotCompliantMBeanException {
		// Get the MBean server

		try {
			MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();

			final InitialContext initialContext = new InitialContext();
			// final Context envContext = (Context)
			// initialContext.lookup("java:comp/env/jdbc/DataSourceRDHI");

			// MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
			// register the MBean
			SystemConfig mBean = new SystemConfig(initialContext);
			// ObjectName name = new ObjectName("com.journaldev.jmx:type=SystemConfig");
			ObjectName name = new ObjectName("dars.example.jmx:type=SystemConfig");
			mbs.registerMBean(mBean, name);
			/*
			 * do{ Thread.sleep(3000);
			 * System.out.println("Thread Count="+mBean.getThreadCount()+":::Schema Name="
			 * +mBean.getSchemaName()); }while(mBean.getThreadCount() !=0);
			 */

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
