// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.util.zip.InflaterInputStream;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.CompressedDataParser;
import org.bouncycastle.asn1.cms.ContentInfoParser;

// Referenced classes of package org.bouncycastle.cms:
//            CMSContentInfoParser, CMSTypedStream, CMSException

public class CMSCompressedDataParser extends CMSContentInfoParser
{

    public CMSCompressedDataParser(byte abyte0[])
        throws CMSException
    {
        this(((InputStream) (new ByteArrayInputStream(abyte0))));
    }

    public CMSCompressedDataParser(InputStream inputstream)
        throws CMSException
    {
        super(inputstream);
    }

    public CMSTypedStream getContent()
        throws CMSException
    {
        ContentInfoParser contentinfoparser;
        ASN1OctetStringParser asn1octetstringparser;
        CompressedDataParser compresseddataparser = new CompressedDataParser((ASN1SequenceParser)_contentInfo.getContent(16));
        contentinfoparser = compresseddataparser.getEncapContentInfo();
        asn1octetstringparser = (ASN1OctetStringParser)contentinfoparser.getContent(4);
        return new CMSTypedStream(contentinfoparser.getContentType().toString(), new InflaterInputStream(asn1octetstringparser.getOctetStream()));
        IOException ioexception;
        ioexception;
        throw new CMSException("IOException reading compressed content.", ioexception);
    }
}
