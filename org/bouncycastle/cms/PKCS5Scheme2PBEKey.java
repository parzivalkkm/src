// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.generators.PKCS5S2ParametersGenerator;
import org.bouncycastle.crypto.params.KeyParameter;

// Referenced classes of package org.bouncycastle.cms:
//            CMSPBEKey, CMSEnvelopedHelper

public class PKCS5Scheme2PBEKey extends CMSPBEKey
{

    public PKCS5Scheme2PBEKey(char ac[], byte abyte0[], int i)
    {
        super(ac, abyte0, i);
    }

    byte[] getEncoded(String s)
    {
        PKCS5S2ParametersGenerator pkcs5s2parametersgenerator = new PKCS5S2ParametersGenerator();
        pkcs5s2parametersgenerator.init(PBEParametersGenerator.PKCS5PasswordToBytes(getPassword()), getSalt(), getIterationCount());
        return ((KeyParameter)pkcs5s2parametersgenerator.generateDerivedParameters(CMSEnvelopedHelper.INSTANCE.getKeySize(s))).getKey();
    }
}
