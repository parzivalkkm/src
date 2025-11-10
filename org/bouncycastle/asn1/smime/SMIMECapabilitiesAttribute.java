// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.smime;

import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.cms.Attribute;

// Referenced classes of package org.bouncycastle.asn1.smime:
//            SMIMEAttributes, SMIMECapabilityVector

public class SMIMECapabilitiesAttribute extends Attribute
{

    public SMIMECapabilitiesAttribute(SMIMECapabilityVector smimecapabilityvector)
    {
        super(SMIMEAttributes.smimeCapabilities, new DERSet(new DERSequence(smimecapabilityvector.toDEREncodableVector())));
    }
}
