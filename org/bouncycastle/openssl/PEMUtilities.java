// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.openssl;

import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.*;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.generators.OpenSSLPBEParametersGenerator;
import org.bouncycastle.crypto.params.KeyParameter;

final class PEMUtilities
{

    PEMUtilities()
    {
    }

    static byte[] crypt(boolean flag, String s, byte abyte0[], char ac[], String s1, byte abyte1[])
        throws IOException
    {
        Object obj;
        SecretKey secretkey;
        String s5;
        obj = new IvParameterSpec(abyte1);
        String s3 = "CBC";
        String s4 = "PKCS5Padding";
        if(s1.endsWith("-CFB"))
        {
            s3 = "CFB";
            s4 = "NoPadding";
        }
        if(s1.endsWith("-ECB") || "DES-EDE".equals(s1) || "DES-EDE3".equals(s1))
        {
            s3 = "ECB";
            obj = null;
        }
        if(s1.endsWith("-OFB"))
        {
            s3 = "OFB";
            s4 = "NoPadding";
        }
        String s2;
        if(s1.startsWith("DES-EDE"))
        {
            s2 = "DESede";
            boolean flag1 = !s1.startsWith("DES-EDE3");
            secretkey = getKey(ac, s2, 24, abyte1, flag1);
        } else
        if(s1.startsWith("DES-"))
        {
            s2 = "DES";
            secretkey = getKey(ac, s2, 8, abyte1);
        } else
        if(s1.startsWith("BF-"))
        {
            s2 = "Blowfish";
            secretkey = getKey(ac, s2, 16, abyte1);
        } else
        if(s1.startsWith("RC2-"))
        {
            s2 = "RC2";
            char c = '\200';
            if(s1.startsWith("RC2-40-"))
                c = '(';
            else
            if(s1.startsWith("RC2-64-"))
                c = '@';
            secretkey = getKey(ac, s2, c / 8, abyte1);
            if(obj == null)
                obj = new RC2ParameterSpec(c);
            else
                obj = new RC2ParameterSpec(c, abyte1);
        } else
        if(s1.startsWith("AES-"))
        {
            s2 = "AES";
            byte abyte2[] = abyte1;
            if(abyte2.length > 8)
            {
                abyte2 = new byte[8];
                System.arraycopy(abyte1, 0, abyte2, 0, 8);
            }
            char c1;
            if(s1.startsWith("AES-128-"))
                c1 = '\200';
            else
            if(s1.startsWith("AES-192-"))
                c1 = '\300';
            else
            if(s1.startsWith("AES-256-"))
                c1 = '\u0100';
            else
                throw new IOException("unknown AES encryption with private key");
            secretkey = getKey(ac, "AES", c1 / 8, abyte2);
        } else
        {
            throw new IOException("unknown encryption with private key");
        }
        s5 = s2 + "/" + s3 + "/" + s4;
        Cipher cipher;
        cipher = Cipher.getInstance(s5, s);
        byte byte0 = ((byte)(flag ? 1 : 2));
        if(obj == null)
            cipher.init(byte0, secretkey);
        else
            cipher.init(byte0, secretkey, ((java.security.spec.AlgorithmParameterSpec) (obj)));
        return cipher.doFinal(abyte0);
        Exception exception;
        exception;
        throw new IOException("exception using cipher: " + exception.toString());
    }

    private static SecretKey getKey(char ac[], String s, int i, byte abyte0[])
        throws IOException
    {
        return getKey(ac, s, i, abyte0, false);
    }

    private static SecretKey getKey(char ac[], String s, int i, byte abyte0[], boolean flag)
        throws IOException
    {
        OpenSSLPBEParametersGenerator opensslpbeparametersgenerator = new OpenSSLPBEParametersGenerator();
        opensslpbeparametersgenerator.init(PBEParametersGenerator.PKCS5PasswordToBytes(ac), abyte0);
        KeyParameter keyparameter = (KeyParameter)opensslpbeparametersgenerator.generateDerivedParameters(i * 8);
        byte abyte1[] = keyparameter.getKey();
        if(flag && abyte1.length >= 24)
            System.arraycopy(abyte1, 0, abyte1, 16, 8);
        return new SecretKeySpec(abyte1, s);
    }
}
