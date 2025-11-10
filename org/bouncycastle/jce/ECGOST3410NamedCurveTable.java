// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.util.Enumeration;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;

public class ECGOST3410NamedCurveTable
{

    public ECGOST3410NamedCurveTable()
    {
    }

    public static ECNamedCurveParameterSpec getParameterSpec(String s)
    {
        ECDomainParameters ecdomainparameters = ECGOST3410NamedCurves.getByName(s);
        if(ecdomainparameters == null)
            try
            {
                ecdomainparameters = ECGOST3410NamedCurves.getByOID(new DERObjectIdentifier(s));
            }
            catch(IllegalArgumentException illegalargumentexception)
            {
                return null;
            }
        if(ecdomainparameters == null)
            return null;
        else
            return new ECNamedCurveParameterSpec(s, ecdomainparameters.getCurve(), ecdomainparameters.getG(), ecdomainparameters.getN(), ecdomainparameters.getH(), ecdomainparameters.getSeed());
    }

    public static Enumeration getNames()
    {
        return ECGOST3410NamedCurves.getNames();
    }
}
