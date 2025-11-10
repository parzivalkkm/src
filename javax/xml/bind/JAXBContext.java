// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXBContext.java

package javax.xml.bind;

import java.io.IOException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.Map;
import org.w3c.dom.Node;

// Referenced classes of package javax.xml.bind:
//            JAXBException, ContextFinder, Unmarshaller, Marshaller, 
//            Validator, Binder, JAXBIntrospector, SchemaOutputResolver

public abstract class JAXBContext
{

    protected JAXBContext()
    {
    }

    public static JAXBContext newInstance(String contextPath)
        throws JAXBException
    {
        return newInstance(contextPath, getContextClassLoader());
    }

    public static JAXBContext newInstance(String contextPath, ClassLoader classLoader)
        throws JAXBException
    {
        return newInstance(contextPath, classLoader, Collections.emptyMap());
    }

    public static JAXBContext newInstance(String contextPath, ClassLoader classLoader, Map properties)
        throws JAXBException
    {
        return ContextFinder.find("javax.xml.bind.JAXBContextFactory", contextPath, classLoader, properties);
    }

    public static transient JAXBContext newInstance(Class classesToBeBound[])
        throws JAXBException
    {
        return newInstance(classesToBeBound, Collections.emptyMap());
    }

    public static JAXBContext newInstance(Class classesToBeBound[], Map properties)
        throws JAXBException
    {
        if(classesToBeBound == null)
            throw new IllegalArgumentException();
        for(int i = classesToBeBound.length - 1; i >= 0; i--)
            if(classesToBeBound[i] == null)
                throw new IllegalArgumentException();

        return ContextFinder.find(classesToBeBound, properties);
    }

    public abstract Unmarshaller createUnmarshaller()
        throws JAXBException;

    public abstract Marshaller createMarshaller()
        throws JAXBException;

    /**
     * @deprecated Method createValidator is deprecated
     */

    public abstract Validator createValidator()
        throws JAXBException;

    public Binder createBinder(Class domType)
    {
        throw new UnsupportedOperationException();
    }

    public Binder createBinder()
    {
        return createBinder(org/w3c/dom/Node);
    }

    public JAXBIntrospector createJAXBIntrospector()
    {
        throw new UnsupportedOperationException();
    }

    public void generateSchema(SchemaOutputResolver outputResolver)
        throws IOException
    {
        throw new UnsupportedOperationException();
    }

    private static ClassLoader getContextClassLoader()
    {
        if(System.getSecurityManager() == null)
            return Thread.currentThread().getContextClassLoader();
        else
            return (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

                public ClassLoader run()
                {
                    return Thread.currentThread().getContextClassLoader();
                }

                public volatile Object run()
                {
                    return run();
                }

            }
);
    }

    public static final String JAXB_CONTEXT_FACTORY = "javax.xml.bind.JAXBContextFactory";
}
