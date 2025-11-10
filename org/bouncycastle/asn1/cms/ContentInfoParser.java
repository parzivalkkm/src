// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.*;

public class ContentInfoParser
{

    public ContentInfoParser(ASN1SequenceParser asn1sequenceparser)
        throws IOException
    {
        contentType = (DERObjectIdentifier)asn1sequenceparser.readObject();
        content = (ASN1TaggedObjectParser)asn1sequenceparser.readObject();
    }

    public DERObjectIdentifier getContentType()
    {
        return contentType;
    }

    public DEREncodable getContent(int i)
        throws IOException
    {
        if(content != null)
            return content.getObjectParser(i, true);
        else
            return null;
    }

    private DERObjectIdentifier contentType;
    private ASN1TaggedObjectParser content;
}
