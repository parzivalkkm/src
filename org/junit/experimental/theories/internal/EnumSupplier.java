// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumSupplier.java

package org.junit.experimental.theories.internal;

import java.util.ArrayList;
import java.util.List;
import org.junit.experimental.theories.*;

public class EnumSupplier extends ParameterSupplier
{

    public EnumSupplier(Class enumType)
    {
        this.enumType = enumType;
    }

    public List getValueSources(ParameterSignature sig)
    {
        Object enumValues[] = enumType.getEnumConstants();
        List assignments = new ArrayList();
        Object arr$[] = enumValues;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Object value = arr$[i$];
            assignments.add(PotentialAssignment.forValue(value.toString(), value));
        }

        return assignments;
    }

    private Class enumType;
}
