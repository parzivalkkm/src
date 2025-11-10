// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

public class PKIStatus extends ASN1Encodable
{

    private PKIStatus(int i)
    {
        this(new DERInteger(i));
    }

    private PKIStatus(DERInteger derinteger)
    {
        value = derinteger;
    }

    public static PKIStatus getInstance(Object obj)
    {
        if(obj instanceof PKIStatus)
            return (PKIStatus)obj;
        if(obj instanceof DERInteger)
            return new PKIStatus((DERInteger)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERObject toASN1Object()
    {
        return value;
    }

    public static final int GRANTED = 0;
    public static final int GRANTED_WITH_MODS = 1;
    public static final int REJECTION = 2;
    public static final int WAITING = 3;
    public static final int REVOCATION_WARNING = 4;
    public static final int REVOCATION_NOTIFICATION = 5;
    public static final int KEY_UPDATE_WARNING = 6;
    public static final PKIStatus granted = new PKIStatus(0);
    public static final PKIStatus grantedWithMods = new PKIStatus(1);
    public static final PKIStatus rejection = new PKIStatus(2);
    public static final PKIStatus waiting = new PKIStatus(3);
    public static final PKIStatus revocationWarning = new PKIStatus(4);
    public static final PKIStatus revocationNotification = new PKIStatus(5);
    public static final PKIStatus keyUpdateWaiting = new PKIStatus(6);
    private DERInteger value;

}
