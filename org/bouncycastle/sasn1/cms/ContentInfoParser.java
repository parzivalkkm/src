// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1.cms;

import java.io.IOException;
import org.bouncycastle.sasn1.*;

/**
 * @deprecated Class ContentInfoParser is deprecated
 */

public class ContentInfoParser
{

    public ContentInfoParser(Asn1Sequence asn1sequence)
        throws IOException
    {
        contentType = (Asn1ObjectIdentifier)asn1sequence.readObject();
        content = (Asn1TaggedObject)asn1sequence.readObject();
    }

    public Asn1ObjectIdentifier getContentType()
    {
        return contentType;
    }

    public Asn1Object getContent(int i)
        throws IOException
    {
        if(content != null)
            return content.getObject(i, true);
        else
            return null;
    }

    private Asn1ObjectIdentifier contentType;
    private Asn1TaggedObject content;
}
