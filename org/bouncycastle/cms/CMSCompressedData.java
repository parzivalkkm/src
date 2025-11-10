// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.util.zip.InflaterInputStream;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.cms.CompressedData;
import org.bouncycastle.asn1.cms.ContentInfo;

// Referenced classes of package org.bouncycastle.cms:
//            CMSException, CMSUtils

public class CMSCompressedData
{

    public CMSCompressedData(byte abyte0[])
        throws CMSException
    {
        this(CMSUtils.readContentInfo(abyte0));
    }

    public CMSCompressedData(InputStream inputstream)
        throws CMSException
    {
        this(CMSUtils.readContentInfo(inputstream));
    }

    public CMSCompressedData(ContentInfo contentinfo)
        throws CMSException
    {
        contentInfo = contentinfo;
    }

    public byte[] getContent()
        throws CMSException
    {
        CompressedData compresseddata = CompressedData.getInstance(contentInfo.getContent());
        ContentInfo contentinfo = compresseddata.getEncapContentInfo();
        ASN1OctetString asn1octetstring = (ASN1OctetString)contentinfo.getContent();
        InflaterInputStream inflaterinputstream = new InflaterInputStream(new ByteArrayInputStream(asn1octetstring.getOctets()));
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        byte abyte0[] = new byte[1024];
        int i;
        try
        {
            while((i = inflaterinputstream.read(abyte0, 0, abyte0.length)) > 0) 
                bytearrayoutputstream.write(abyte0, 0, i);
        }
        catch(IOException ioexception)
        {
            throw new CMSException("exception reading compressed stream.", ioexception);
        }
        return bytearrayoutputstream.toByteArray();
    }

    public byte[] getEncoded()
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        asn1outputstream.writeObject(contentInfo);
        return bytearrayoutputstream.toByteArray();
    }

    ContentInfo contentInfo;
}
