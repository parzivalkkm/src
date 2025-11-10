// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommandInfo.java

package javax.activation;

import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;

// Referenced classes of package javax.activation:
//            CommandObject, DataHandler

public class CommandInfo
{
    private static final class Beans
    {

        static Object instantiate(ClassLoader loader, String cn)
            throws IOException, ClassNotFoundException
        {
            Exception exception;
            if(instantiateMethod != null)
            {
                try
                {
                    return instantiateMethod.invoke(null, new Object[] {
                        loader, cn
                    });
                }
                catch(InvocationTargetException e)
                {
                    exception = e;
                }
                catch(IllegalAccessException e)
                {
                    exception = e;
                }
            } else
            {
                SecurityManager security = System.getSecurityManager();
                if(security != null)
                {
                    String cname = cn.replace('/', '.');
                    if(cname.startsWith("["))
                    {
                        int b = cname.lastIndexOf('[') + 2;
                        if(b > 1 && b < cname.length())
                            cname = cname.substring(b);
                    }
                    int i = cname.lastIndexOf('.');
                    if(i != -1)
                        security.checkPackageAccess(cname.substring(0, i));
                }
                if(loader == null)
                    loader = (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

                        public Object run()
                        {
                            ClassLoader cl = null;
                            try
                            {
                                cl = ClassLoader.getSystemClassLoader();
                            }
                            catch(SecurityException securityexception) { }
                            return cl;
                        }

                    }
);
                Class beanClass = Class.forName(cn, true, loader);
                try
                {
                    return beanClass.newInstance();
                }
                catch(Exception ex)
                {
                    throw new ClassNotFoundException((new StringBuilder()).append(beanClass).append(": ").append(ex).toString(), ex);
                }
            }
            return null;
        }

        static final Method instantiateMethod;

        static 
        {
            Method m;
            try
            {
                Class c = Class.forName("java.beans.Beans");
                m = c.getDeclaredMethod("instantiate", new Class[] {
                    java/lang/ClassLoader, java/lang/String
                });
            }
            catch(ClassNotFoundException e)
            {
                m = null;
            }
            catch(NoSuchMethodException e)
            {
                m = null;
            }
            instantiateMethod = m;
        }

        private Beans()
        {
        }
    }


    public CommandInfo(String verb, String className)
    {
        this.verb = verb;
        this.className = className;
    }

    public String getCommandName()
    {
        return verb;
    }

    public String getCommandClass()
    {
        return className;
    }

    public Object getCommandObject(DataHandler dh, ClassLoader loader)
        throws IOException, ClassNotFoundException
    {
        Object new_bean = null;
        new_bean = Beans.instantiate(loader, className);
        if(new_bean != null)
            if(new_bean instanceof CommandObject)
                ((CommandObject)new_bean).setCommandContext(verb, dh);
            else
            if((new_bean instanceof Externalizable) && dh != null)
            {
                java.io.InputStream is = dh.getInputStream();
                if(is != null)
                    ((Externalizable)new_bean).readExternal(new ObjectInputStream(is));
            }
        return new_bean;
    }

    private String verb;
    private String className;
}
