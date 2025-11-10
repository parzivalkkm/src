// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.esf:
//            SignaturePolicyId

public class SignaturePolicyIdentifier extends ASN1Encodable
{

    public static SignaturePolicyIdentifier getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SignaturePolicyIdentifier))
            return (SignaturePolicyIdentifier)obj;
        if(obj instanceof ASN1Sequence)
            return new SignaturePolicyIdentifier(SignaturePolicyId.getInstance(obj));
        if(obj instanceof ASN1Null)
            return new SignaturePolicyIdentifier();
        else
            throw new IllegalArgumentException("unknown object in 'SignaturePolicyIdentifier' factory: " + obj.getClass().getName() + ".");
    }

    public SignaturePolicyIdentifier()
    {
        isSignaturePolicyImplied = true;
    }

    public SignaturePolicyIdentifier(SignaturePolicyId signaturepolicyid)
    {
        signaturePolicyId = signaturepolicyid;
        isSignaturePolicyImplied = false;
    }

    public SignaturePolicyId getSignaturePolicyId()
    {
        return signaturePolicyId;
    }

    public boolean isSignaturePolicyImplied()
    {
        return isSignaturePolicyImplied;
    }

    public DERObject toASN1Object()
    {
        if(isSignaturePolicyImplied)
            return new DERNull();
        else
            return signaturePolicyId.getDERObject();
    }

    private SignaturePolicyId signaturePolicyId;
    private boolean isSignaturePolicyImplied;
}
