// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Coordinator.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.v2.ClassFactory;
import java.util.HashMap;
import javax.xml.bind.*;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.bind.helpers.ValidationEventImpl;
import org.xml.sax.*;

public abstract class Coordinator
    implements ErrorHandler, ValidationEventHandler
{

    public Coordinator()
    {
    }

    public final XmlAdapter putAdapter(Class c, XmlAdapter a)
    {
        if(a == null)
            return (XmlAdapter)adapters.remove(c);
        else
            return (XmlAdapter)adapters.put(c, a);
    }

    public final XmlAdapter getAdapter(Class key)
    {
        XmlAdapter v = (XmlAdapter)key.cast(adapters.get(key));
        if(v == null)
        {
            v = (XmlAdapter)ClassFactory.create(key);
            putAdapter(key, v);
        }
        return v;
    }

    public boolean containsAdapter(Class type)
    {
        return adapters.containsKey(type);
    }

    protected final void pushCoordinator()
    {
        old = (Coordinator)activeTable.get();
        activeTable.set(this);
    }

    protected final void popCoordinator()
    {
        if(old != null)
            activeTable.set(old);
        else
            activeTable.remove();
        old = null;
    }

    public static Coordinator _getInstance()
    {
        return (Coordinator)activeTable.get();
    }

    protected abstract ValidationEventLocator getLocation();

    public final void error(SAXParseException exception)
        throws SAXException
    {
        propagateEvent(1, exception);
    }

    public final void warning(SAXParseException exception)
        throws SAXException
    {
        propagateEvent(0, exception);
    }

    public final void fatalError(SAXParseException exception)
        throws SAXException
    {
        propagateEvent(2, exception);
    }

    private void propagateEvent(int severity, SAXParseException saxException)
        throws SAXException
    {
        ValidationEventImpl ve = new ValidationEventImpl(severity, saxException.getMessage(), getLocation());
        Exception e = saxException.getException();
        if(e != null)
            ve.setLinkedException(e);
        else
            ve.setLinkedException(saxException);
        boolean result = handleEvent(ve);
        if(!result)
            throw saxException;
        else
            return;
    }

    private final HashMap adapters = new HashMap();
    private static final ThreadLocal activeTable = new ThreadLocal();
    private Coordinator old;

}
