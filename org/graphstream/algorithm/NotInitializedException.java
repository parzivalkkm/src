// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotInitializedException.java

package org.graphstream.algorithm;


// Referenced classes of package org.graphstream.algorithm:
//            Algorithm

public class NotInitializedException extends RuntimeException
{

    public NotInitializedException(Algorithm algo)
    {
        super(String.format("Algorithm %s has not been initialized", new Object[] {
            algo.getClass().getName()
        }));
    }

    private static final long serialVersionUID = 0x68ee571f06750e96L;
}
