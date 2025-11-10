// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.math.BigInteger;
import java.security.cert.X509CertSelector;
import org.bouncycastle.util.Arrays;

public class SignerId extends X509CertSelector
{

    public SignerId()
    {
    }

    public int hashCode()
    {
        int i = Arrays.hashCode(getSubjectKeyIdentifier());
        if(getSerialNumber() != null)
            i ^= getSerialNumber().hashCode();
        if(getIssuerAsString() != null)
            i ^= getIssuerAsString().hashCode();
        return i;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof SignerId))
        {
            return false;
        } else
        {
            SignerId signerid = (SignerId)obj;
            return Arrays.areEqual(getSubjectKeyIdentifier(), signerid.getSubjectKeyIdentifier()) && equalsObj(getSerialNumber(), signerid.getSerialNumber()) && equalsObj(getIssuerAsString(), signerid.getIssuerAsString());
        }
    }

    private boolean equalsObj(Object obj, Object obj1)
    {
        return obj == null ? obj1 == null : obj.equals(obj1);
    }
}
