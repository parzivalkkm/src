// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealSystem.java

package org.junit.internal;

import java.io.PrintStream;

// Referenced classes of package org.junit.internal:
//            JUnitSystem

public class RealSystem
    implements JUnitSystem
{

    public RealSystem()
    {
    }

    /**
     * @deprecated Method exit is deprecated
     */

    public void exit(int code)
    {
        System.exit(code);
    }

    public PrintStream out()
    {
        return System.out;
    }
}
