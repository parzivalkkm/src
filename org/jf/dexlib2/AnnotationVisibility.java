// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationVisibility.java

package org.jf.dexlib2;

import org.jf.util.ExceptionWithContext;

public final class AnnotationVisibility
{

    public static String getVisibility(int visibility)
    {
        if(visibility < 0 || visibility >= NAMES.length)
            throw new ExceptionWithContext("Invalid annotation visibility %d", new Object[] {
                Integer.valueOf(visibility)
            });
        else
            return NAMES[visibility];
    }

    public static int getVisibility(String visibility)
    {
        visibility = visibility.toLowerCase();
        if(visibility.equals("build"))
            return 0;
        if(visibility.equals("runtime"))
            return 1;
        if(visibility.equals("system"))
            return 2;
        else
            throw new ExceptionWithContext("Invalid annotation visibility: %s", new Object[] {
                visibility
            });
    }

    private AnnotationVisibility()
    {
    }

    public static final int BUILD = 0;
    public static final int RUNTIME = 1;
    public static final int SYSTEM = 2;
    private static String NAMES[] = {
        "build", "runtime", "system"
    };

}
