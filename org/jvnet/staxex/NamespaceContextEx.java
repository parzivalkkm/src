// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamespaceContextEx.java

package org.jvnet.staxex;

import java.util.Iterator;
import javax.xml.namespace.NamespaceContext;

public interface NamespaceContextEx
    extends NamespaceContext, Iterable
{
    public static interface Binding
    {

        public abstract String getPrefix();

        public abstract String getNamespaceURI();
    }


    public abstract Iterator iterator();
}
