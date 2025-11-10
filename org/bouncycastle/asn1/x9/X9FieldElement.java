// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;
import org.bouncycastle.math.ec.ECFieldElement;

// Referenced classes of package org.bouncycastle.asn1.x9:
//            X9IntegerConverter

public class X9FieldElement extends ASN1Encodable
{

    public X9FieldElement(ECFieldElement ecfieldelement)
    {
        f = ecfieldelement;
    }

    public X9FieldElement(BigInteger biginteger, ASN1OctetString asn1octetstring)
    {
        this(((ECFieldElement) (new org.bouncycastle.math.ec.ECFieldElement.Fp(biginteger, new BigInteger(1, asn1octetstring.getOctets())))));
    }

    public X9FieldElement(int i, int j, int k, int l, ASN1OctetString asn1octetstring)
    {
        this(((ECFieldElement) (new org.bouncycastle.math.ec.ECFieldElement.F2m(i, j, k, l, new BigInteger(1, asn1octetstring.getOctets())))));
    }

    public ECFieldElement getValue()
    {
        return f;
    }

    public DERObject toASN1Object()
    {
        int i = converter.getByteLength(f);
        byte abyte0[] = converter.integerToBytes(f.toBigInteger(), i);
        return new DEROctetString(abyte0);
    }

    protected ECFieldElement f;
    private static X9IntegerConverter converter = new X9IntegerConverter();

}
