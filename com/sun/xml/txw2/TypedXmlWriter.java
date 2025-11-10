// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypedXmlWriter.java

package com.sun.xml.txw2;

import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.txw2:
//            Document

public interface TypedXmlWriter
{

    public abstract void commit();

    public abstract void commit(boolean flag);

    public abstract void block();

    public abstract Document getDocument();

    public abstract void _attribute(String s, Object obj);

    public abstract void _attribute(String s, String s1, Object obj);

    public abstract void _attribute(QName qname, Object obj);

    public abstract void _namespace(String s);

    public abstract void _namespace(String s, String s1);

    public abstract void _namespace(String s, boolean flag);

    public abstract void _pcdata(Object obj);

    public abstract void _cdata(Object obj);

    public abstract void _comment(Object obj)
        throws UnsupportedOperationException;

    public abstract TypedXmlWriter _element(String s, Class class1);

    public abstract TypedXmlWriter _element(String s, String s1, Class class1);

    public abstract TypedXmlWriter _element(QName qname, Class class1);

    public abstract TypedXmlWriter _element(Class class1);

    public abstract TypedXmlWriter _cast(Class class1);
}
