// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationElement.java

package org.jf.dexlib2.iface;

import org.jf.dexlib2.iface.value.EncodedValue;

public interface AnnotationElement
    extends Comparable
{

    public abstract String getName();

    public abstract EncodedValue getValue();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract int compareTo(AnnotationElement annotationelement);

    public volatile int compareTo(Object obj)
    {
        return compareTo((AnnotationElement)obj);
    }
}
