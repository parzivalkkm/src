// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestedOnSupplier.java

package org.junit.experimental.theories.suppliers;

import java.util.ArrayList;
import java.util.List;
import org.junit.experimental.theories.*;

// Referenced classes of package org.junit.experimental.theories.suppliers:
//            TestedOn

public class TestedOnSupplier extends ParameterSupplier
{

    public TestedOnSupplier()
    {
    }

    public List getValueSources(ParameterSignature sig)
    {
        List list = new ArrayList();
        TestedOn testedOn = (TestedOn)sig.getAnnotation(org/junit/experimental/theories/suppliers/TestedOn);
        int ints[] = testedOn.ints();
        int arr$[] = ints;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            int i = arr$[i$];
            list.add(PotentialAssignment.forValue("ints", Integer.valueOf(i)));
        }

        return list;
    }
}
