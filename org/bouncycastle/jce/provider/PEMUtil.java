// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.util.encoders.Base64;

public class PEMUtil
{

    PEMUtil(String s)
    {
        _header1 = "-----BEGIN " + s + "-----";
        _header2 = "-----BEGIN X509 " + s + "-----";
        _footer1 = "-----END " + s + "-----";
        _footer2 = "-----END X509 " + s + "-----";
    }

    private String readLine(InputStream inputstream)
        throws IOException
    {
        StringBuffer stringbuffer = new StringBuffer();
        int i;
        do
            do
            {
                if((i = inputstream.read()) == 13 || i == 10 || i < 0)
                    break;
                if(i != 13)
                    stringbuffer.append((char)i);
            } while(true);
        while(i >= 0 && stringbuffer.length() == 0);
        if(i < 0)
            return null;
        else
            return stringbuffer.toString();
    }

    ASN1Sequence readPEMObject(InputStream inputstream)
        throws IOException
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s;
        while((s = readLine(inputstream)) != null && !s.equals(_header1) && !s.equals(_header2)) ;
        String s1;
        for(; (s1 = readLine(inputstream)) != null && !s1.equals(_footer1) && !s1.equals(_footer2); stringbuffer.append(s1));
        if(stringbuffer.length() != 0)
        {
            org.bouncycastle.asn1.DERObject derobject = (new ASN1InputStream(Base64.decode(stringbuffer.toString()))).readObject();
            if(!(derobject instanceof ASN1Sequence))
                throw new IOException("malformed PEM data encountered");
            else
                return (ASN1Sequence)derobject;
        } else
        {
            return null;
        }
    }

    private final String _header1;
    private final String _header2;
    private final String _footer1;
    private final String _footer2;
}
