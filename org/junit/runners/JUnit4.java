// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnit4.java

package org.junit.runners;

import org.junit.runners.model.InitializationError;

// Referenced classes of package org.junit.runners:
//            BlockJUnit4ClassRunner

public final class JUnit4 extends BlockJUnit4ClassRunner
{

    public JUnit4(Class klass)
        throws InitializationError
    {
        super(klass);
    }
}
