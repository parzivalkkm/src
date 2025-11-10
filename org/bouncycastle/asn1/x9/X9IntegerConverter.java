// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;

public class X9IntegerConverter
{

    public X9IntegerConverter()
    {
    }

    public int getByteLength(ECCurve eccurve)
    {
        return (eccurve.getFieldSize() + 7) / 8;
    }

    public int getByteLength(ECFieldElement ecfieldelement)
    {
        return (ecfieldelement.getFieldSize() + 7) / 8;
    }

    public byte[] integerToBytes(BigInteger biginteger, int i)
    {
        byte abyte0[] = biginteger.toByteArray();
        if(i < abyte0.length)
        {
            byte abyte1[] = new byte[i];
            System.arraycopy(abyte0, abyte0.length - abyte1.length, abyte1, 0, abyte1.length);
            return abyte1;
        }
        if(i > abyte0.length)
        {
            byte abyte2[] = new byte[i];
            System.arraycopy(abyte0, 0, abyte2, abyte2.length - abyte0.length, abyte0.length);
            return abyte2;
        } else
        {
            return abyte0;
        }
    }
}
