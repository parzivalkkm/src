// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;

// Referenced classes of package org.bouncycastle.asn1.x9:
//            X9FieldElement, X9ObjectIdentifiers, X9FieldID

public class X9Curve extends ASN1Encodable
    implements X9ObjectIdentifiers
{

    public X9Curve(ECCurve eccurve)
    {
        fieldIdentifier = null;
        curve = eccurve;
        seed = null;
        setFieldIdentifier();
    }

    public X9Curve(ECCurve eccurve, byte abyte0[])
    {
        fieldIdentifier = null;
        curve = eccurve;
        seed = abyte0;
        setFieldIdentifier();
    }

    public X9Curve(X9FieldID x9fieldid, ASN1Sequence asn1sequence)
    {
        fieldIdentifier = null;
        fieldIdentifier = x9fieldid.getIdentifier();
        if(fieldIdentifier.equals(X9ObjectIdentifiers.prime_field))
        {
            BigInteger biginteger = ((DERInteger)x9fieldid.getParameters()).getValue();
            X9FieldElement x9fieldelement = new X9FieldElement(biginteger, (ASN1OctetString)asn1sequence.getObjectAt(0));
            X9FieldElement x9fieldelement1 = new X9FieldElement(biginteger, (ASN1OctetString)asn1sequence.getObjectAt(1));
            curve = new org.bouncycastle.math.ec.ECCurve.Fp(biginteger, x9fieldelement.getValue().toBigInteger(), x9fieldelement1.getValue().toBigInteger());
        } else
        if(fieldIdentifier.equals(X9ObjectIdentifiers.characteristic_two_field))
        {
            DERSequence dersequence = (DERSequence)x9fieldid.getParameters();
            int i = ((DERInteger)dersequence.getObjectAt(0)).getValue().intValue();
            DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)dersequence.getObjectAt(1);
            int j = 0;
            int k = 0;
            int l = 0;
            if(derobjectidentifier.equals(X9ObjectIdentifiers.tpBasis))
            {
                j = ((DERInteger)dersequence.getObjectAt(2)).getValue().intValue();
            } else
            {
                DERSequence dersequence1 = (DERSequence)dersequence.getObjectAt(2);
                j = ((DERInteger)dersequence1.getObjectAt(0)).getValue().intValue();
                k = ((DERInteger)dersequence1.getObjectAt(1)).getValue().intValue();
                l = ((DERInteger)dersequence1.getObjectAt(2)).getValue().intValue();
            }
            X9FieldElement x9fieldelement2 = new X9FieldElement(i, j, k, l, (ASN1OctetString)asn1sequence.getObjectAt(0));
            X9FieldElement x9fieldelement3 = new X9FieldElement(i, j, k, l, (ASN1OctetString)asn1sequence.getObjectAt(1));
            curve = new org.bouncycastle.math.ec.ECCurve.F2m(i, j, k, l, x9fieldelement2.getValue().toBigInteger(), x9fieldelement3.getValue().toBigInteger());
        }
        if(asn1sequence.size() == 3)
            seed = ((DERBitString)asn1sequence.getObjectAt(2)).getBytes();
    }

    private void setFieldIdentifier()
    {
        if(curve instanceof org.bouncycastle.math.ec.ECCurve.Fp)
            fieldIdentifier = X9ObjectIdentifiers.prime_field;
        else
        if(curve instanceof org.bouncycastle.math.ec.ECCurve.F2m)
            fieldIdentifier = X9ObjectIdentifiers.characteristic_two_field;
        else
            throw new IllegalArgumentException("This type of ECCurve is not implemented");
    }

    public ECCurve getCurve()
    {
        return curve;
    }

    public byte[] getSeed()
    {
        return seed;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(fieldIdentifier.equals(X9ObjectIdentifiers.prime_field))
        {
            asn1encodablevector.add((new X9FieldElement(curve.getA())).getDERObject());
            asn1encodablevector.add((new X9FieldElement(curve.getB())).getDERObject());
        } else
        if(fieldIdentifier.equals(X9ObjectIdentifiers.characteristic_two_field))
        {
            asn1encodablevector.add((new X9FieldElement(curve.getA())).getDERObject());
            asn1encodablevector.add((new X9FieldElement(curve.getB())).getDERObject());
        }
        if(seed != null)
            asn1encodablevector.add(new DERBitString(seed));
        return new DERSequence(asn1encodablevector);
    }

    private ECCurve curve;
    private byte seed[];
    private DERObjectIdentifier fieldIdentifier;
}
