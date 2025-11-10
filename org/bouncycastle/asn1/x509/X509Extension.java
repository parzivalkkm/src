// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.io.IOException;
import org.bouncycastle.asn1.*;

public class X509Extension
{

    public X509Extension(DERBoolean derboolean, ASN1OctetString asn1octetstring)
    {
        critical = derboolean.isTrue();
        value = asn1octetstring;
    }

    public X509Extension(boolean flag, ASN1OctetString asn1octetstring)
    {
        critical = flag;
        value = asn1octetstring;
    }

    public boolean isCritical()
    {
        return critical;
    }

    public ASN1OctetString getValue()
    {
        return value;
    }

    public int hashCode()
    {
        if(isCritical())
            return getValue().hashCode();
        else
            return ~getValue().hashCode();
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof X509Extension))
        {
            return false;
        } else
        {
            X509Extension x509extension = (X509Extension)obj;
            return x509extension.getValue().equals(getValue()) && x509extension.isCritical() == isCritical();
        }
    }

    public static ASN1Object convertValueToObject(X509Extension x509extension)
        throws IllegalArgumentException
    {
        return ASN1Object.fromByteArray(x509extension.getValue().getOctets());
        IOException ioexception;
        ioexception;
        throw new IllegalArgumentException("can't convert extension: " + ioexception);
    }

    boolean critical;
    ASN1OctetString value;
}
