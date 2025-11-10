// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodSorters.java

package org.junit.runners;

import java.util.Comparator;
import org.junit.internal.MethodSorter;

public final class MethodSorters extends Enum
{

    public static final MethodSorters[] values()
    {
        return (MethodSorters[])$VALUES.clone();
    }

    public static MethodSorters valueOf(String name)
    {
        return (MethodSorters)Enum.valueOf(org/junit/runners/MethodSorters, name);
    }

    private MethodSorters(String s, int i, Comparator comparator)
    {
        super(s, i);
        this.comparator = comparator;
    }

    public Comparator getComparator()
    {
        return comparator;
    }

    public static final MethodSorters NAME_ASCENDING;
    public static final MethodSorters JVM;
    public static final MethodSorters DEFAULT;
    private final Comparator comparator;
    private static final MethodSorters $VALUES[];

    static 
    {
        NAME_ASCENDING = new MethodSorters("NAME_ASCENDING", 0, MethodSorter.NAME_ASCENDING);
        JVM = new MethodSorters("JVM", 1, null);
        DEFAULT = new MethodSorters("DEFAULT", 2, MethodSorter.DEFAULT);
        $VALUES = (new MethodSorters[] {
            NAME_ASCENDING, JVM, DEFAULT
        });
    }
}
