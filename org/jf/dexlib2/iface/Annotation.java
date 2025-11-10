// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Annotation.java

package org.jf.dexlib2.iface;

import java.util.Set;

// Referenced classes of package org.jf.dexlib2.iface:
//            BasicAnnotation

public interface Annotation
    extends BasicAnnotation, Comparable
{

    public abstract int getVisibility();

    public abstract String getType();

    public abstract Set getElements();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract int compareTo(Annotation annotation);

    public volatile int compareTo(Object obj)
    {
        return compareTo((Annotation)obj);
    }
}
