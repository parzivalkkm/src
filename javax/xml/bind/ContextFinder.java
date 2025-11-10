// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextFinder.java

package javax.xml.bind;

import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.security.*;
import java.util.Map;
import java.util.Properties;
import java.util.logging.*;

// Referenced classes of package javax.xml.bind:
//            JAXBException, Messages, JAXBContext, JAXBContextFactory, 
//            GetPropertyAction, ServiceLoaderUtil, ModuleUtil

class ContextFinder
{

    ContextFinder()
    {
    }

    private static Throwable handleInvocationTargetException(InvocationTargetException x)
        throws JAXBException
    {
        Throwable t = x.getTargetException();
        if(t != null)
        {
            if(t instanceof JAXBException)
                throw (JAXBException)t;
            if(t instanceof RuntimeException)
                throw (RuntimeException)t;
            if(t instanceof Error)
                throw (Error)t;
            else
                return t;
        } else
        {
            return x;
        }
    }

    private static JAXBException handleClassCastException(Class originalType, Class targetType)
    {
        URL targetTypeURL = which(targetType);
        return new JAXBException(Messages.format("JAXBContext.IllegalCast", getClassClassLoader(originalType).getResource("javax/xml/bind/JAXBContext.class"), targetTypeURL));
    }

    static JAXBContext newInstance(String contextPath, Class contextPathClasses[], String className, ClassLoader classLoader, Map properties)
        throws JAXBException
    {
        try
        {
            Class spFactory = ServiceLoaderUtil.safeLoadClass(className, "com.sun.xml.internal.bind.v2.ContextFactory", classLoader);
            return newInstance(contextPath, contextPathClasses, spFactory, classLoader, properties);
        }
        catch(ClassNotFoundException x)
        {
            throw new JAXBException(Messages.format("ContextFinder.DefaultProviderNotFound"), x);
        }
        catch(Exception x)
        {
            throw x;
        }
        catch(Exception x)
        {
            throw new JAXBException(Messages.format("ContextFinder.CouldNotInstantiate", className, x), x);
        }
    }

    static JAXBContext newInstance(String contextPath, Class contextPathClasses[], Class spFactory, ClassLoader classLoader, Map properties)
        throws JAXBException
    {
        Throwable e;
        try
        {
            ModuleUtil.delegateAddOpensToImplModule(contextPathClasses, spFactory);
            Object context = null;
            try
            {
                Method m = spFactory.getMethod("createContext", new Class[] {
                    java/lang/String, java/lang/ClassLoader, java/util/Map
                });
                Object obj = instantiateProviderIfNecessary(spFactory);
                context = m.invoke(obj, new Object[] {
                    contextPath, classLoader, properties
                });
            }
            catch(NoSuchMethodException nosuchmethodexception) { }
            if(context == null)
            {
                Method m = spFactory.getMethod("createContext", new Class[] {
                    java/lang/String, java/lang/ClassLoader
                });
                Object obj = instantiateProviderIfNecessary(spFactory);
                context = m.invoke(obj, new Object[] {
                    contextPath, classLoader
                });
            }
            if(!(context instanceof JAXBContext))
                throw handleClassCastException(context.getClass(), javax/xml/bind/JAXBContext);
            else
                return (JAXBContext)context;
        }
        catch(InvocationTargetException x)
        {
            e = handleInvocationTargetException(x);
        }
        catch(Exception x)
        {
            throw new JAXBException(Messages.format("ContextFinder.CouldNotInstantiate", spFactory, x), x);
        }
        throw new JAXBException(Messages.format("ContextFinder.CouldNotInstantiate", spFactory, e), e);
    }

    private static Object instantiateProviderIfNecessary(final Class implClass)
        throws JAXBException
    {
        try
        {
            if(javax/xml/bind/JAXBContextFactory.isAssignableFrom(implClass))
                return AccessController.doPrivileged(new PrivilegedExceptionAction() {

                    public Object run()
                        throws Exception
                    {
                        return implClass.newInstance();
                    }

                    final Class val$implClass;

            
            {
                implClass = class1;
                super();
            }
                }
);
        }
        catch(PrivilegedActionException x)
        {
            Throwable e = ((Throwable) (x.getCause() != null ? x.getCause() : ((Throwable) (x))));
            throw new JAXBException(Messages.format("ContextFinder.CouldNotInstantiate", implClass, e), e);
        }
        return null;
    }

    static JAXBContext newInstance(Class classes[], Map properties, String className)
        throws JAXBException
    {
        Class spi;
        try
        {
            spi = ServiceLoaderUtil.safeLoadClass(className, "com.sun.xml.internal.bind.v2.ContextFactory", getContextClassLoader());
        }
        catch(ClassNotFoundException e)
        {
            throw new JAXBException(Messages.format("ContextFinder.DefaultProviderNotFound"), e);
        }
        if(logger.isLoggable(Level.FINE))
            logger.log(Level.FINE, "loaded {0} from {1}", new Object[] {
                className, which(spi)
            });
        return newInstance(classes, properties, spi);
    }

    static JAXBContext newInstance(Class classes[], Map properties, Class spFactory)
        throws JAXBException
    {
        Throwable x;
        try
        {
            ModuleUtil.delegateAddOpensToImplModule(classes, spFactory);
            Method m = spFactory.getMethod("createContext", new Class[] {
                [Ljava/lang/Class;, java/util/Map
            });
            Object obj = instantiateProviderIfNecessary(spFactory);
            Object context = m.invoke(obj, new Object[] {
                classes, properties
            });
            if(!(context instanceof JAXBContext))
                throw handleClassCastException(context.getClass(), javax/xml/bind/JAXBContext);
            else
                return (JAXBContext)context;
        }
        catch(ReflectiveOperationException e)
        {
            throw new JAXBException(e);
        }
        catch(InvocationTargetException e)
        {
            x = handleInvocationTargetException(e);
        }
        throw new JAXBException(x);
    }

    static JAXBContext find(String factoryId, String contextPath, ClassLoader classLoader, Map properties)
        throws JAXBException
    {
        if(contextPath == null || contextPath.isEmpty())
            throw new JAXBException(Messages.format("ContextFinder.NoPackageInContextPath"));
        Class contextPathClasses[] = ModuleUtil.getClassesFromContextPath(contextPath, classLoader);
        String factoryClassName = jaxbProperties(contextPath, classLoader, factoryId);
        if(factoryClassName == null && contextPathClasses != null)
            factoryClassName = jaxbProperties(contextPathClasses, factoryId);
        if(factoryClassName != null)
            return newInstance(contextPath, contextPathClasses, factoryClassName, classLoader, properties);
        String factoryName = classNameFromSystemProperties();
        if(factoryName != null)
            return newInstance(contextPath, contextPathClasses, factoryName, classLoader, properties);
        JAXBContextFactory obj = (JAXBContextFactory)ServiceLoaderUtil.firstByServiceLoader(javax/xml/bind/JAXBContextFactory, logger, EXCEPTION_HANDLER);
        if(obj != null)
        {
            ModuleUtil.delegateAddOpensToImplModule(contextPathClasses, obj.getClass());
            return obj.createContext(contextPath, classLoader, properties);
        }
        factoryName = firstByServiceLoaderDeprecated(javax/xml/bind/JAXBContext, classLoader);
        if(factoryName != null)
            return newInstance(contextPath, contextPathClasses, factoryName, classLoader, properties);
        Class ctxFactory = (Class)ServiceLoaderUtil.lookupUsingOSGiServiceLoader("javax.xml.bind.JAXBContext", logger);
        if(ctxFactory != null)
        {
            return newInstance(contextPath, contextPathClasses, ctxFactory, classLoader, properties);
        } else
        {
            logger.fine("Trying to create the platform default provider");
            return newInstance(contextPath, contextPathClasses, "com.sun.xml.internal.bind.v2.ContextFactory", classLoader, properties);
        }
    }

    static JAXBContext find(Class classes[], Map properties)
        throws JAXBException
    {
        logger.fine("Searching jaxb.properties");
        Class aclass[] = classes;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class c = aclass[j];
            if(c.getPackage() == null)
                continue;
            URL jaxbPropertiesUrl = getResourceUrl(c, "jaxb.properties");
            if(jaxbPropertiesUrl != null)
            {
                String factoryClassName = classNameFromPackageProperties(jaxbPropertiesUrl, new String[] {
                    "javax.xml.bind.JAXBContextFactory", "javax.xml.bind.context.factory"
                });
                return newInstance(classes, properties, factoryClassName);
            }
        }

        String factoryClassName = classNameFromSystemProperties();
        if(factoryClassName != null)
            return newInstance(classes, properties, factoryClassName);
        JAXBContextFactory factory = (JAXBContextFactory)ServiceLoaderUtil.firstByServiceLoader(javax/xml/bind/JAXBContextFactory, logger, EXCEPTION_HANDLER);
        if(factory != null)
        {
            ModuleUtil.delegateAddOpensToImplModule(classes, factory.getClass());
            return factory.createContext(classes, properties);
        }
        String className = firstByServiceLoaderDeprecated(javax/xml/bind/JAXBContext, getContextClassLoader());
        if(className != null)
            return newInstance(classes, properties, className);
        logger.fine("Trying to create the platform default provider");
        Class ctxFactoryClass = (Class)ServiceLoaderUtil.lookupUsingOSGiServiceLoader("javax.xml.bind.JAXBContext", logger);
        if(ctxFactoryClass != null)
        {
            return newInstance(classes, properties, ctxFactoryClass);
        } else
        {
            logger.fine("Trying to create the platform default provider");
            return newInstance(classes, properties, "com.sun.xml.internal.bind.v2.ContextFactory");
        }
    }

    private static transient String classNameFromPackageProperties(URL packagePropertiesUrl, String factoryIds[])
        throws JAXBException
    {
        logger.log(Level.FINE, "Trying to locate {0}", packagePropertiesUrl.toString());
        Properties props = loadJAXBProperties(packagePropertiesUrl);
        String as[] = factoryIds;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String factoryId = as[j];
            if(props.containsKey(factoryId))
                return props.getProperty(factoryId);
        }

        String propertiesUrl = packagePropertiesUrl.toExternalForm();
        String packageName = propertiesUrl.substring(0, propertiesUrl.indexOf("/jaxb.properties"));
        throw new JAXBException(Messages.format("ContextFinder.MissingProperty", packageName, factoryIds[0]));
    }

    private static String classNameFromSystemProperties()
        throws JAXBException
    {
        String factoryClassName = getSystemProperty("javax.xml.bind.JAXBContextFactory");
        if(factoryClassName != null)
            return factoryClassName;
        factoryClassName = getDeprecatedSystemProperty("javax.xml.bind.context.factory");
        if(factoryClassName != null)
            return factoryClassName;
        factoryClassName = getDeprecatedSystemProperty(javax/xml/bind/JAXBContext.getName());
        if(factoryClassName != null)
            return factoryClassName;
        else
            return null;
    }

    private static String getDeprecatedSystemProperty(String property)
    {
        String value = getSystemProperty(property);
        if(value != null)
            logger.log(Level.WARNING, "Using non-standard property: {0}. Property {1} should be used instead.", new Object[] {
                property, "javax.xml.bind.JAXBContextFactory"
            });
        return value;
    }

    private static String getSystemProperty(String property)
    {
        logger.log(Level.FINE, "Checking system property {0}", property);
        String value = (String)AccessController.doPrivileged(new GetPropertyAction(property));
        if(value != null)
            logger.log(Level.FINE, "  found {0}", value);
        else
            logger.log(Level.FINE, "  not found");
        return value;
    }

    private static Properties loadJAXBProperties(URL url)
        throws JAXBException
    {
        try
        {
            logger.log(Level.FINE, "loading props from {0}", url);
            Properties props = new Properties();
            InputStream is = url.openStream();
            props.load(is);
            is.close();
            return props;
        }
        catch(IOException ioe)
        {
            logger.log(Level.FINE, (new StringBuilder()).append("Unable to load ").append(url.toString()).toString(), ioe);
            throw new JAXBException(ioe.toString(), ioe);
        }
    }

    private static URL getResourceUrl(ClassLoader classLoader, String resourceName)
    {
        URL url;
        if(classLoader == null)
            url = ClassLoader.getSystemResource(resourceName);
        else
            url = classLoader.getResource(resourceName);
        return url;
    }

    private static URL getResourceUrl(Class clazz, String resourceName)
    {
        return clazz.getResource(resourceName);
    }

    static URL which(Class clazz, ClassLoader loader)
    {
        String classnameAsResource = (new StringBuilder()).append(clazz.getName().replace('.', '/')).append(".class").toString();
        if(loader == null)
            loader = getSystemClassLoader();
        return loader.getResource(classnameAsResource);
    }

    static URL which(Class clazz)
    {
        return which(clazz, getClassClassLoader(clazz));
    }

    private static ClassLoader getContextClassLoader()
    {
        if(System.getSecurityManager() == null)
            return Thread.currentThread().getContextClassLoader();
        else
            return (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

                public Object run()
                {
                    return Thread.currentThread().getContextClassLoader();
                }

            }
);
    }

    private static ClassLoader getClassClassLoader(final Class c)
    {
        if(System.getSecurityManager() == null)
            return c.getClassLoader();
        else
            return (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

                public Object run()
                {
                    return c.getClassLoader();
                }

                final Class val$c;

            
            {
                c = class1;
                super();
            }
            }
);
    }

    private static ClassLoader getSystemClassLoader()
    {
        if(System.getSecurityManager() == null)
            return ClassLoader.getSystemClassLoader();
        else
            return (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

                public Object run()
                {
                    return ClassLoader.getSystemClassLoader();
                }

            }
);
    }

    /**
     * @deprecated Method firstByServiceLoaderDeprecated is deprecated
     */

    static String firstByServiceLoaderDeprecated(Class spiClass, ClassLoader classLoader)
        throws JAXBException
    {
        BufferedReader r;
        String resource;
        String jaxbContextFQCN = spiClass.getName();
        logger.fine("Searching META-INF/services");
        r = null;
        resource = (new StringBuilder()).append("META-INF/services/").append(jaxbContextFQCN).toString();
        String s1;
        InputStream resourceStream = classLoader != null ? classLoader.getResourceAsStream(resource) : ClassLoader.getSystemResourceAsStream(resource);
        if(resourceStream == null)
            break MISSING_BLOCK_LABEL_166;
        r = new BufferedReader(new InputStreamReader(resourceStream, "UTF-8"));
        String factoryClassName = r.readLine();
        if(factoryClassName != null)
            factoryClassName = factoryClassName.trim();
        r.close();
        logger.log(Level.FINE, "Configured factorty class:{0}", factoryClassName);
        s1 = factoryClassName;
        try
        {
            if(r != null)
                r.close();
        }
        catch(IOException ex)
        {
            logger.log(Level.SEVERE, (new StringBuilder()).append("Unable to close resource: ").append(resource).toString(), ex);
        }
        return s1;
        String s;
        try
        {
            logger.log(Level.FINE, "Unable to load:{0}", resource);
            s = null;
        }
        catch(IOException e)
        {
            throw new JAXBException(e);
        }
        try
        {
            if(r != null)
                r.close();
        }
        catch(IOException ex)
        {
            logger.log(Level.SEVERE, (new StringBuilder()).append("Unable to close resource: ").append(resource).toString(), ex);
        }
        return s;
        Exception exception;
        exception;
        try
        {
            if(r != null)
                r.close();
        }
        catch(IOException ex)
        {
            logger.log(Level.SEVERE, (new StringBuilder()).append("Unable to close resource: ").append(resource).toString(), ex);
        }
        throw exception;
    }

    private static String jaxbProperties(String contextPath, ClassLoader classLoader, String factoryId)
        throws JAXBException
    {
        String packages[] = contextPath.split(":");
        String as[] = packages;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String pkg = as[j];
            String pkgUrl = pkg.replace('.', '/');
            URL jaxbPropertiesUrl = getResourceUrl(classLoader, (new StringBuilder()).append(pkgUrl).append("/jaxb.properties").toString());
            if(jaxbPropertiesUrl != null)
                return classNameFromPackageProperties(jaxbPropertiesUrl, new String[] {
                    factoryId, "javax.xml.bind.context.factory"
                });
        }

        return null;
    }

    private static String jaxbProperties(Class classesFromContextPath[], String factoryId)
        throws JAXBException
    {
        Class aclass[] = classesFromContextPath;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class c = aclass[j];
            URL jaxbPropertiesUrl = getResourceUrl(c, "jaxb.properties");
            if(jaxbPropertiesUrl != null)
                return classNameFromPackageProperties(jaxbPropertiesUrl, new String[] {
                    factoryId, "javax.xml.bind.context.factory"
                });
        }

        return null;
    }

    private static final String PLATFORM_DEFAULT_FACTORY_CLASS = "com.sun.xml.internal.bind.v2.ContextFactory";
    private static final String JAXB_CONTEXT_FACTORY_DEPRECATED = "javax.xml.bind.context.factory";
    private static final Logger logger;
    private static ServiceLoaderUtil.ExceptionHandler EXCEPTION_HANDLER = new ServiceLoaderUtil.ExceptionHandler() {

        public JAXBException createException(Throwable throwable, String message)
        {
            return new JAXBException(message, throwable);
        }

        public volatile Exception createException(Throwable throwable1, String s)
        {
            return createException(throwable1, s);
        }

    }
;

    static 
    {
        logger = Logger.getLogger("javax.xml.bind");
        try
        {
            if(AccessController.doPrivileged(new GetPropertyAction("jaxb.debug")) != null)
            {
                logger.setUseParentHandlers(false);
                logger.setLevel(Level.ALL);
                ConsoleHandler handler = new ConsoleHandler();
                handler.setLevel(Level.ALL);
                logger.addHandler(handler);
            }
        }
        catch(Throwable throwable) { }
    }
}
