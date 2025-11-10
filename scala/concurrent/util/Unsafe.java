// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unsafe.java

package scala.concurrent.util;

import java.lang.reflect.Field;

public final class Unsafe
{

    public Unsafe()
    {
    }

    public static final sun.misc.Unsafe instance;

    static 
    {
        try
        {
            sun.misc.Unsafe found = null;
            Field arr$[] = sun/misc/Unsafe.getDeclaredFields();
            int len$ = arr$.length;
            int i$ = 0;
            do
            {
                if(i$ >= len$)
                    break;
                Field field = arr$[i$];
                if(field.getType() == sun/misc/Unsafe)
                {
                    field.setAccessible(true);
                    found = (sun.misc.Unsafe)field.get(null);
                    break;
                }
                i$++;
            } while(true);
            if(found == null)
                throw new IllegalStateException("Can't find instance of sun.misc.Unsafe");
            instance = found;
        }
        catch(Throwable t)
        {
            throw new ExceptionInInitializerError(t);
        }
    }
}
