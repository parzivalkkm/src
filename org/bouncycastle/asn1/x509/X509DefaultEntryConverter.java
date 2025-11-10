// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.io.IOException;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509NameEntryConverter, X509Name

public class X509DefaultEntryConverter extends X509NameEntryConverter
{

    public X509DefaultEntryConverter()
    {
    }

    public DERObject getConvertedValue(DERObjectIdentifier derobjectidentifier, String s)
    {
        if(s.length() == 0 || s.charAt(0) != '#')
            break MISSING_BLOCK_LABEL_55;
        return convertHexEncoded(s, 1);
        IOException ioexception;
        ioexception;
        throw new RuntimeException("can't recode value for oid " + derobjectidentifier.getId());
        if(derobjectidentifier.equals(X509Name.EmailAddress) || derobjectidentifier.equals(X509Name.DC))
            return new DERIA5String(s);
        if(derobjectidentifier.equals(X509Name.DATE_OF_BIRTH))
            return new DERGeneralizedTime(s);
        if(derobjectidentifier.equals(X509Name.C) || derobjectidentifier.equals(X509Name.SN) || derobjectidentifier.equals(X509Name.DN_QUALIFIER))
            return new DERPrintableString(s);
        else
            return new DERUTF8String(s);
    }
}
