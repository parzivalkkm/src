// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.Principal;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.X509Name;

public class X509Principal extends X509Name
    implements Principal
{

    private static ASN1Sequence readSequence(ASN1InputStream asn1inputstream)
        throws IOException
    {
        return ASN1Sequence.getInstance(asn1inputstream.readObject());
        IllegalArgumentException illegalargumentexception;
        illegalargumentexception;
        throw new IOException("not an ASN.1 Sequence: " + illegalargumentexception);
    }

    public X509Principal(byte abyte0[])
        throws IOException
    {
        super(readSequence(new ASN1InputStream(abyte0)));
    }

    public X509Principal(X509Name x509name)
    {
        super((ASN1Sequence)x509name.getDERObject());
    }

    public X509Principal(Hashtable hashtable)
    {
        super(hashtable);
    }

    public X509Principal(Vector vector, Hashtable hashtable)
    {
        super(vector, hashtable);
    }

    public X509Principal(Vector vector, Vector vector1)
    {
        super(vector, vector1);
    }

    public X509Principal(String s)
    {
        super(s);
    }

    public X509Principal(boolean flag, String s)
    {
        super(flag, s);
    }

    public X509Principal(boolean flag, Hashtable hashtable, String s)
    {
        super(flag, hashtable, s);
    }

    public String getName()
    {
        return toString();
    }

    public byte[] getEncoded()
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        try
        {
            deroutputstream.writeObject(this);
        }
        catch(IOException ioexception)
        {
            throw new RuntimeException(ioexception.toString());
        }
        return bytearrayoutputstream.toByteArray();
    }
}
