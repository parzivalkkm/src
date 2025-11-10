// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanSupplier.java

package org.junit.experimental.theories.internal;

import java.util.Arrays;
import java.util.List;
import org.junit.experimental.theories.*;

public class BooleanSupplier extends ParameterSupplier
{

    public BooleanSupplier()
    {
    }

    public List getValueSources(ParameterSignature sig)
    {
        return Arrays.asList(new PotentialAssignment[] {
            PotentialAssignment.forValue("true", Boolean.valueOf(true)), PotentialAssignment.forValue("false", Boolean.valueOf(false))
        });
    }
}
