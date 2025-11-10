// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnitSystem.java

package org.junit.internal;

import java.io.PrintStream;

public interface JUnitSystem
{

    /**
     * @deprecated Method exit is deprecated
     */

    public abstract void exit(int i);

    public abstract PrintStream out();
}
