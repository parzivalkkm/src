// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.xpath;


// Referenced classes of package javax.xml.xpath:
//            XPathFactoryConfigurationException, XPathFactoryFinder, SecuritySupport, XPathVariableResolver, 
//            XPathFunctionResolver, XPath

public abstract class XPathFactory
{

    protected XPathFactory()
    {
    }

    public static final XPathFactory newInstance()
    {
        try
        {
            return newInstance("http://java.sun.com/jaxp/xpath/dom");
        }
        catch(XPathFactoryConfigurationException xpathfactoryconfigurationexception)
        {
            throw new RuntimeException("XPathFactory#newInstance() failed to create an XPathFactory for the default object model: http://java.sun.com/jaxp/xpath/dom with the XPathFactoryConfigurationException: " + xpathfactoryconfigurationexception.toString());
        }
    }

    public static final XPathFactory newInstance(String s)
        throws XPathFactoryConfigurationException
    {
        if(s == null)
            throw new NullPointerException("XPathFactory#newInstance(String uri) cannot be called with uri == null");
        if(s.length() == 0)
            throw new IllegalArgumentException("XPathFactory#newInstance(String uri) cannot be called with uri == \"\"");
        ClassLoader classloader = SecuritySupport.getContextClassLoader();
        if(classloader == null)
            classloader = (javax.xml.xpath.XPathFactory.class).getClassLoader();
        XPathFactory xpathfactory = (new XPathFactoryFinder(classloader)).newFactory(s);
        if(xpathfactory == null)
            throw new XPathFactoryConfigurationException("No XPathFctory implementation found for the object model: " + s);
        else
            return xpathfactory;
    }

    public abstract boolean isObjectModelSupported(String s);

    public abstract void setFeature(String s, boolean flag)
        throws XPathFactoryConfigurationException;

    public abstract boolean getFeature(String s)
        throws XPathFactoryConfigurationException;

    public abstract void setXPathVariableResolver(XPathVariableResolver xpathvariableresolver);

    public abstract void setXPathFunctionResolver(XPathFunctionResolver xpathfunctionresolver);

    public abstract XPath newXPath();

    public static final String DEFAULT_PROPERTY_NAME = "javax.xml.xpath.XPathFactory";
    public static final String DEFAULT_OBJECT_MODEL_URI = "http://java.sun.com/jaxp/xpath/dom";
}
