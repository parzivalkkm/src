// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.io.IOException;
import org.bouncycastle.asn1.*;
import org.bouncycastle.util.Strings;

public abstract class X509NameEntryConverter
{

    public X509NameEntryConverter()
    {
    }

    protected DERObject convertHexEncoded(String s, int i)
        throws IOException
    {
        s = Strings.toLowerCase(s);
        byte abyte0[] = new byte[(s.length() - i) / 2];
        for(int j = 0; j != abyte0.length; j++)
        {
            char c = s.charAt(j * 2 + i);
            char c1 = s.charAt(j * 2 + i + 1);
            if(c < 'a')
                abyte0[j] = (byte)(c - 48 << 4);
            else
                abyte0[j] = (byte)((c - 97) + 10 << 4);
            if(c1 < 'a')
                abyte0[j] |= (byte)(c1 - 48);
            else
                abyte0[j] |= (byte)((c1 - 97) + 10);
        }

        ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
        return asn1inputstream.readObject();
    }

    protected boolean canBePrintable(String s)
    {
        return DERPrintableString.isPrintableString(s);
    }

    public abstract DERObject getConvertedValue(DERObjectIdentifier derobjectidentifier, String s);
}
