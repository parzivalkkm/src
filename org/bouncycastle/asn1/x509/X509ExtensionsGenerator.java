// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509Extension, X509Extensions

public class X509ExtensionsGenerator
{

    public X509ExtensionsGenerator()
    {
        extensions = new Hashtable();
        extOrdering = new Vector();
    }

    public void reset()
    {
        extensions = new Hashtable();
        extOrdering = new Vector();
    }

    public void addExtension(DERObjectIdentifier derobjectidentifier, boolean flag, DEREncodable derencodable)
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        try
        {
            deroutputstream.writeObject(derencodable);
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("error encoding value: " + ioexception);
        }
        addExtension(derobjectidentifier, flag, bytearrayoutputstream.toByteArray());
    }

    public void addExtension(DERObjectIdentifier derobjectidentifier, boolean flag, byte abyte0[])
    {
        if(extensions.containsKey(derobjectidentifier))
        {
            throw new IllegalArgumentException("extension " + derobjectidentifier + " already added");
        } else
        {
            extOrdering.addElement(derobjectidentifier);
            extensions.put(derobjectidentifier, new X509Extension(flag, new DEROctetString(abyte0)));
            return;
        }
    }

    public boolean isEmpty()
    {
        return extOrdering.isEmpty();
    }

    public X509Extensions generate()
    {
        return new X509Extensions(extOrdering, extensions);
    }

    private Hashtable extensions;
    private Vector extOrdering;
}
