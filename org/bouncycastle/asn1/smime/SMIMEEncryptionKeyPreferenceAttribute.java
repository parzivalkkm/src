// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.smime;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;

// Referenced classes of package org.bouncycastle.asn1.smime:
//            SMIMEAttributes

public class SMIMEEncryptionKeyPreferenceAttribute extends Attribute
{

    public SMIMEEncryptionKeyPreferenceAttribute(IssuerAndSerialNumber issuerandserialnumber)
    {
        super(SMIMEAttributes.encrypKeyPref, new DERSet(new DERTaggedObject(false, 0, issuerandserialnumber)));
    }

    public SMIMEEncryptionKeyPreferenceAttribute(RecipientKeyIdentifier recipientkeyidentifier)
    {
        super(SMIMEAttributes.encrypKeyPref, new DERSet(new DERTaggedObject(false, 1, recipientkeyidentifier)));
    }

    public SMIMEEncryptionKeyPreferenceAttribute(ASN1OctetString asn1octetstring)
    {
        super(SMIMEAttributes.encrypKeyPref, new DERSet(new DERTaggedObject(false, 2, asn1octetstring)));
    }
}
