// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.math.BigInteger;
import java.security.cert.X509CertSelector;
import org.bouncycastle.util.Arrays;

public class RecipientId extends X509CertSelector
{

    public RecipientId()
    {
        keyIdentifier = null;
    }

    public void setKeyIdentifier(byte abyte0[])
    {
        keyIdentifier = abyte0;
    }

    public byte[] getKeyIdentifier()
    {
        return keyIdentifier;
    }

    public int hashCode()
    {
        int i = Arrays.hashCode(keyIdentifier) ^ Arrays.hashCode(getSubjectKeyIdentifier());
        BigInteger biginteger = getSerialNumber();
        if(biginteger != null)
            i ^= biginteger.hashCode();
        String s = getIssuerAsString();
        if(s != null)
            i ^= s.hashCode();
        return i;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof RecipientId))
        {
            return false;
        } else
        {
            RecipientId recipientid = (RecipientId)obj;
            return Arrays.areEqual(keyIdentifier, recipientid.keyIdentifier) && Arrays.areEqual(getSubjectKeyIdentifier(), recipientid.getSubjectKeyIdentifier()) && equalsObj(getSerialNumber(), recipientid.getSerialNumber()) && equalsObj(getIssuerAsString(), recipientid.getIssuerAsString());
        }
    }

    private boolean equalsObj(Object obj, Object obj1)
    {
        return obj == null ? obj1 == null : obj.equals(obj1);
    }

    byte keyIdentifier[];
}
