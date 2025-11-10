// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1SequenceParser;
import org.bouncycastle.asn1.ASN1StreamParser;
import org.bouncycastle.asn1.cms.ContentInfoParser;

// Referenced classes of package org.bouncycastle.cms:
//            CMSException, CMSUtils

public class CMSContentInfoParser
{

    protected CMSContentInfoParser(InputStream inputstream)
        throws CMSException
    {
        _data = inputstream;
        try
        {
            ASN1StreamParser asn1streamparser = new ASN1StreamParser(inputstream, CMSUtils.getMaximumMemory());
            _contentInfo = new ContentInfoParser((ASN1SequenceParser)asn1streamparser.readObject());
        }
        catch(IOException ioexception)
        {
            throw new CMSException("IOException reading content.", ioexception);
        }
        catch(ClassCastException classcastexception)
        {
            throw new CMSException("Unexpected object reading content.", classcastexception);
        }
    }

    public void close()
        throws IOException
    {
        _data.close();
    }

    protected ContentInfoParser _contentInfo;
    protected InputStream _data;
}
