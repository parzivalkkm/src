// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Marker.java

package org.slf4j;

import java.io.Serializable;
import java.util.Iterator;

public interface Marker
    extends Serializable
{

    public abstract String getName();

    public abstract void add(Marker marker);

    public abstract boolean remove(Marker marker);

    /**
     * @deprecated Method hasChildren is deprecated
     */

    public abstract boolean hasChildren();

    public abstract boolean hasReferences();

    public abstract Iterator iterator();

    public abstract boolean contains(Marker marker);

    public abstract boolean contains(String s);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public static final String ANY_MARKER = "*";
    public static final String ANY_NON_NULL_MARKER = "+";
}
