// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;


// Referenced classes of package org.bouncycastle.crypto.params:
//            AsymmetricKeyParameter, DHParameters

public class DHKeyParameters extends AsymmetricKeyParameter
{

    protected DHKeyParameters(boolean flag, DHParameters dhparameters)
    {
        super(flag);
        params = dhparameters;
    }

    public DHParameters getParameters()
    {
        return params;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof DHKeyParameters))
            return false;
        DHKeyParameters dhkeyparameters = (DHKeyParameters)obj;
        if(params == null)
            return dhkeyparameters.getParameters() == null;
        else
            return params.equals(dhkeyparameters.getParameters());
    }

    public int hashCode()
    {
        int i = isPrivate() ? 0 : 1;
        if(params != null)
            i ^= params.hashCode();
        return i;
    }

    private DHParameters params;
}
