// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.agreement.kdf;

import org.bouncycastle.asn1.*;
import org.bouncycastle.crypto.*;

// Referenced classes of package org.bouncycastle.crypto.agreement.kdf:
//            DHKDFParameters

public class DHKEKGenerator
    implements DerivationFunction
{

    public DHKEKGenerator(Digest digest1)
    {
        digest = digest1;
    }

    public void init(DerivationParameters derivationparameters)
    {
        DHKDFParameters dhkdfparameters = (DHKDFParameters)derivationparameters;
        algorithm = dhkdfparameters.getAlgorithm();
        keySize = dhkdfparameters.getKeySize();
        z = dhkdfparameters.getZ();
        partyAInfo = dhkdfparameters.getExtraInfo();
    }

    public Digest getDigest()
    {
        return digest;
    }

    public int generateBytes(byte abyte0[], int i, int j)
        throws DataLengthException, IllegalArgumentException
    {
        if(abyte0.length - j < i)
            throw new DataLengthException("output buffer too small");
        long l = j;
        int k = digest.getDigestSize();
        if(l > 0x1ffffffffL)
            throw new IllegalArgumentException("Output length too large");
        int i1 = (int)(((l + (long)k) - 1L) / (long)k);
        byte abyte1[] = new byte[digest.getDigestSize()];
        int j1 = 1;
        for(int k1 = 0; k1 < i1; k1++)
        {
            digest.update(z, 0, z.length);
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            asn1encodablevector1.add(algorithm);
            asn1encodablevector1.add(new DEROctetString(integerToBytes(j1)));
            asn1encodablevector.add(new DERSequence(asn1encodablevector1));
            if(partyAInfo != null)
                asn1encodablevector.add(new DERTaggedObject(true, 0, new DEROctetString(partyAInfo)));
            asn1encodablevector.add(new DERTaggedObject(true, 2, new DEROctetString(integerToBytes(keySize))));
            byte abyte2[] = (new DERSequence(asn1encodablevector)).getDEREncoded();
            digest.update(abyte2, 0, abyte2.length);
            digest.doFinal(abyte1, 0);
            if(j > k)
            {
                System.arraycopy(abyte1, 0, abyte0, i, k);
                i += k;
                j -= k;
            } else
            {
                System.arraycopy(abyte1, 0, abyte0, i, j);
            }
            j1++;
        }

        digest.reset();
        return j;
    }

    private byte[] integerToBytes(int i)
    {
        byte abyte0[] = new byte[4];
        abyte0[0] = (byte)(i >> 24);
        abyte0[1] = (byte)(i >> 16);
        abyte0[2] = (byte)(i >> 8);
        abyte0[3] = (byte)i;
        return abyte0;
    }

    private final Digest digest;
    private DERObjectIdentifier algorithm;
    private int keySize;
    private byte z[];
    private byte partyAInfo[];
}
