// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.agreement.kdf;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.params.KDFParameters;

// Referenced classes of package org.bouncycastle.crypto.agreement.kdf:
//            DHKDFParameters

public class ECDHKEKGenerator
    implements DerivationFunction
{

    public ECDHKEKGenerator(Digest digest)
    {
        kdf = new KDF2BytesGenerator(digest);
    }

    public void init(DerivationParameters derivationparameters)
    {
        DHKDFParameters dhkdfparameters = (DHKDFParameters)derivationparameters;
        algorithm = dhkdfparameters.getAlgorithm();
        keySize = dhkdfparameters.getKeySize();
        z = dhkdfparameters.getZ();
    }

    public Digest getDigest()
    {
        return kdf.getDigest();
    }

    public int generateBytes(byte abyte0[], int i, int j)
        throws DataLengthException, IllegalArgumentException
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(new AlgorithmIdentifier(algorithm, new DERNull()));
        asn1encodablevector.add(new DERTaggedObject(true, 2, new DEROctetString(integerToBytes(keySize))));
        kdf.init(new KDFParameters(z, (new DERSequence(asn1encodablevector)).getDEREncoded()));
        return kdf.generateBytes(abyte0, i, j);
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

    private DerivationFunction kdf;
    private DERObjectIdentifier algorithm;
    private int keySize;
    private byte z[];
}
