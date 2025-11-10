// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.ocsp;

import java.math.BigInteger;
import java.text.ParseException;
import java.util.Date;
import org.bouncycastle.asn1.DERGeneralizedTime;
import org.bouncycastle.asn1.ocsp.RevokedInfo;
import org.bouncycastle.asn1.x509.CRLReason;

// Referenced classes of package org.bouncycastle.ocsp:
//            CertificateStatus

public class RevokedStatus
    implements CertificateStatus
{

    public RevokedStatus(RevokedInfo revokedinfo)
    {
        info = revokedinfo;
    }

    public RevokedStatus(Date date, int i)
    {
        info = new RevokedInfo(new DERGeneralizedTime(date), new CRLReason(i));
    }

    public Date getRevocationTime()
    {
        return info.getRevocationTime().getDate();
        ParseException parseexception;
        parseexception;
        throw new IllegalStateException("ParseException:" + parseexception.getMessage());
    }

    public boolean hasRevocationReason()
    {
        return info.getRevocationReason() != null;
    }

    public int getRevocationReason()
    {
        if(info.getRevocationReason() == null)
            throw new IllegalStateException("attempt to get a reason where none is available");
        else
            return info.getRevocationReason().getValue().intValue();
    }

    RevokedInfo info;
}
