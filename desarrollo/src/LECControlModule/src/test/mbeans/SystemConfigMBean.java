package test.mbeans;

public interface SystemConfigMBean {

	// any method starting with get and set are considered
	// as attributes getter and setter methods, so I am
	// using do* for operation.
	public String generateXmlFromId(int dbId);
}
