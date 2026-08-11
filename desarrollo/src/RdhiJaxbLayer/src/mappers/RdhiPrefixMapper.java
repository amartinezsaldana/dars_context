package mappers;

import utilities.constants.XmlFileConstants;

import com.sun.xml.internal.bind.marshaller.NamespacePrefixMapper;
 

public class RdhiPrefixMapper extends NamespacePrefixMapper {
 
    @Override
    public String getPreferredPrefix(String uri, String suggestion, boolean requirePrefix) { 
    	if(uri.equals(XmlFileConstants.RDHI_URL_NAMESPACE_ETSI))
    		return XmlFileConstants.RDHI_PREFFIX_NAMESPACE_ETSI;
    	else if(uri.equals(XmlFileConstants.RDHI_URL_NAMESPACE_DSIGNATURE))
    		return XmlFileConstants.RDHI_PREFFIX_NAMESPACE_DSIGNATURE;
    	else if(uri.equals(XmlFileConstants.RDHI_URL_NAMESPACE_XSD))
    		return XmlFileConstants.RDHI_PREFFIX_NAMESPACE_XSD;
    	else
    		return XmlFileConstants.RDHI_PREFFIX_NAMESPACE_MAIN;
    }
 
    @Override
    public String[] getPreDeclaredNamespaceUris() {
        return new String[] {XmlFileConstants.RDHI_URL_NAMESPACE_ETSI, XmlFileConstants.RDHI_URL_NAMESPACE_DSIGNATURE, XmlFileConstants.RDHI_URL_NAMESPACE_MAIN, XmlFileConstants.RDHI_URL_NAMESPACE_XSD};
    }
 
}