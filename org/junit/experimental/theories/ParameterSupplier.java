// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterSupplier.java

package org.junit.experimental.theories;

import java.util.List;

// Referenced classes of package org.junit.experimental.theories:
//            ParameterSignature

public abstract class ParameterSupplier
{

    public ParameterSupplier()
    {
    }

    public abstract List getValueSources(ParameterSignature parametersignature)
        throws Throwable;
}
