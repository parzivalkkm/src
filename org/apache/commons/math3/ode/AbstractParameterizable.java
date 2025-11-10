// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractParameterizable.java

package org.apache.commons.math3.ode;

import java.util.*;

// Referenced classes of package org.apache.commons.math3.ode:
//            UnknownParameterException, Parameterizable

public abstract class AbstractParameterizable
    implements Parameterizable
{

    protected transient AbstractParameterizable(String names[])
    {
        parametersNames = new ArrayList();
        String arr$[] = names;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            String name = arr$[i$];
            parametersNames.add(name);
        }

    }

    protected AbstractParameterizable(Collection names)
    {
        parametersNames = new ArrayList();
        parametersNames.addAll(names);
    }

    public Collection getParametersNames()
    {
        return parametersNames;
    }

    public boolean isSupported(String name)
    {
        for(Iterator i$ = parametersNames.iterator(); i$.hasNext();)
        {
            String supportedName = (String)i$.next();
            if(supportedName.equals(name))
                return true;
        }

        return false;
    }

    public void complainIfNotSupported(String name)
        throws UnknownParameterException
    {
        if(!isSupported(name))
            throw new UnknownParameterException(name);
        else
            return;
    }

    private final Collection parametersNames;
}
