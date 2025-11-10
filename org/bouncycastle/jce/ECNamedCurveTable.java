// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.nist.NISTNamedCurves;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves;
import org.bouncycastle.asn1.x9.X962NamedCurves;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;

public class ECNamedCurveTable
{

    public ECNamedCurveTable()
    {
    }

    public static ECNamedCurveParameterSpec getParameterSpec(String s)
    {
        X9ECParameters x9ecparameters = X962NamedCurves.getByName(s);
        if(x9ecparameters == null)
            try
            {
                x9ecparameters = X962NamedCurves.getByOID(new DERObjectIdentifier(s));
            }
            catch(IllegalArgumentException illegalargumentexception) { }
        if(x9ecparameters == null)
        {
            x9ecparameters = SECNamedCurves.getByName(s);
            if(x9ecparameters == null)
                try
                {
                    x9ecparameters = SECNamedCurves.getByOID(new DERObjectIdentifier(s));
                }
                catch(IllegalArgumentException illegalargumentexception1) { }
        }
        if(x9ecparameters == null)
        {
            x9ecparameters = TeleTrusTNamedCurves.getByName(s);
            if(x9ecparameters == null)
                try
                {
                    x9ecparameters = TeleTrusTNamedCurves.getByOID(new DERObjectIdentifier(s));
                }
                catch(IllegalArgumentException illegalargumentexception2) { }
        }
        if(x9ecparameters == null)
            x9ecparameters = NISTNamedCurves.getByName(s);
        if(x9ecparameters == null)
            return null;
        else
            return new ECNamedCurveParameterSpec(s, x9ecparameters.getCurve(), x9ecparameters.getG(), x9ecparameters.getN(), x9ecparameters.getH(), x9ecparameters.getSeed());
    }

    public static Enumeration getNames()
    {
        Vector vector = new Vector();
        addEnumeration(vector, X962NamedCurves.getNames());
        addEnumeration(vector, SECNamedCurves.getNames());
        addEnumeration(vector, NISTNamedCurves.getNames());
        addEnumeration(vector, TeleTrusTNamedCurves.getNames());
        return vector.elements();
    }

    private static void addEnumeration(Vector vector, Enumeration enumeration)
    {
        for(; enumeration.hasMoreElements(); vector.addElement(enumeration.nextElement()));
    }
}
