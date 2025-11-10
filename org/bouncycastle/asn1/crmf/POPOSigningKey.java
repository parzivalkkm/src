// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.crmf:
//            POPOSigningKeyInput

public class POPOSigningKey extends ASN1Encodable
{

    private POPOSigningKey(ASN1Sequence asn1sequence)
    {
        int i = 0;
        if(asn1sequence.getObjectAt(0) instanceof ASN1TaggedObject)
            poposkInput = POPOSigningKeyInput.getInstance(asn1sequence.getObjectAt(i++));
        algorithmIdentifier = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(i++));
        signature = DERBitString.getInstance(asn1sequence.getObjectAt(i));
    }

    public static POPOSigningKey getInstance(Object obj)
    {
        if(obj instanceof POPOSigningKey)
            return (POPOSigningKey)obj;
        if(obj instanceof ASN1Sequence)
            return new POPOSigningKey((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(poposkInput != null)
            asn1encodablevector.add(poposkInput);
        asn1encodablevector.add(algorithmIdentifier);
        asn1encodablevector.add(signature);
        return new DERSequence(asn1encodablevector);
    }

    private POPOSigningKeyInput poposkInput;
    private AlgorithmIdentifier algorithmIdentifier;
    private DERBitString signature;
}
