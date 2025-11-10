// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.util.zip.DeflaterOutputStream;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.cms:
//            CMSException, CMSCompressedData, CMSProcessable

public class CMSCompressedDataGenerator
{

    public CMSCompressedDataGenerator()
    {
    }

    private DERObject makeObj(byte abyte0[])
        throws IOException
    {
        if(abyte0 == null)
        {
            return null;
        } else
        {
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
            ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
            return asn1inputstream.readObject();
        }
    }

    private AlgorithmIdentifier makeAlgId(String s, byte abyte0[])
        throws IOException
    {
        if(abyte0 != null)
            return new AlgorithmIdentifier(new DERObjectIdentifier(s), makeObj(abyte0));
        else
            return new AlgorithmIdentifier(new DERObjectIdentifier(s));
    }

    public CMSCompressedData generate(CMSProcessable cmsprocessable, String s)
        throws CMSException
    {
        AlgorithmIdentifier algorithmidentifier;
        BERConstructedOctetString berconstructedoctetstring;
        try
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DeflaterOutputStream deflateroutputstream = new DeflaterOutputStream(bytearrayoutputstream);
            cmsprocessable.write(deflateroutputstream);
            deflateroutputstream.close();
            algorithmidentifier = makeAlgId(s, null);
            berconstructedoctetstring = new BERConstructedOctetString(bytearrayoutputstream.toByteArray());
        }
        catch(IOException ioexception)
        {
            throw new CMSException("exception encoding data.", ioexception);
        }
        ContentInfo contentinfo = new ContentInfo(CMSObjectIdentifiers.data, berconstructedoctetstring);
        ContentInfo contentinfo1 = new ContentInfo(CMSObjectIdentifiers.compressedData, new CompressedData(algorithmidentifier, contentinfo));
        return new CMSCompressedData(contentinfo1);
    }

    public static final String ZLIB = "1.2.840.113549.1.9.16.3.8";
}
