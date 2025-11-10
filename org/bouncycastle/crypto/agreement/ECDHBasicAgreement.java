// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint;

public class ECDHBasicAgreement
    implements BasicAgreement
{

    public ECDHBasicAgreement()
    {
    }

    public void init(CipherParameters cipherparameters)
    {
        key = (ECPrivateKeyParameters)cipherparameters;
    }

    public BigInteger calculateAgreement(CipherParameters cipherparameters)
    {
        ECPublicKeyParameters ecpublickeyparameters = (ECPublicKeyParameters)cipherparameters;
        ECPoint ecpoint = ecpublickeyparameters.getQ().multiply(key.getD());
        return ecpoint.getX().toBigInteger();
    }

    private ECPrivateKeyParameters key;
}
