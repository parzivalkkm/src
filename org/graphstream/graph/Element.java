// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Element.java

package org.graphstream.graph;

import java.util.*;

public interface Element
{

    public abstract String getId();

    public abstract int getIndex();

    public abstract Object getAttribute(String s);

    public transient abstract Object getFirstAttributeOf(String as[]);

    public abstract Object getAttribute(String s, Class class1);

    public transient abstract Object getFirstAttributeOf(Class class1, String as[]);

    public abstract CharSequence getLabel(String s);

    public abstract double getNumber(String s);

    public abstract ArrayList getVector(String s);

    public abstract Object[] getArray(String s);

    public abstract HashMap getHash(String s);

    public abstract boolean hasAttribute(String s);

    public abstract boolean hasAttribute(String s, Class class1);

    public abstract boolean hasLabel(String s);

    public abstract boolean hasNumber(String s);

    public abstract boolean hasVector(String s);

    public abstract boolean hasArray(String s);

    public abstract boolean hasHash(String s);

    public abstract Iterator getAttributeKeyIterator();

    public abstract Iterable getEachAttributeKey();

    public abstract Collection getAttributeKeySet();

    public abstract void clearAttributes();

    public transient abstract void addAttribute(String s, Object aobj[]);

    public transient abstract void changeAttribute(String s, Object aobj[]);

    public transient abstract void setAttribute(String s, Object aobj[]);

    public abstract void addAttributes(Map map);

    public abstract void removeAttribute(String s);

    public abstract int getAttributeCount();
}
