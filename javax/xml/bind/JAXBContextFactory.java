// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXBContextFactory.java

package javax.xml.bind;

import java.util.Map;

// Referenced classes of package javax.xml.bind:
//            JAXBException, JAXBContext

public interface JAXBContextFactory
{

    public abstract JAXBContext createContext(Class aclass[], Map map)
        throws JAXBException;

    public abstract JAXBContext createContext(String s, ClassLoader classloader, Map map)
        throws JAXBException;
}
