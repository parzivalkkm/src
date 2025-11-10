// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1.cms;

import java.io.IOException;
import org.bouncycastle.sasn1.*;

// Referenced classes of package org.bouncycastle.sasn1.cms:
//            EncryptedContentInfoParser

/**
 * @deprecated Class EnvelopedDataParser is deprecated
 */

public class EnvelopedDataParser
{

    public EnvelopedDataParser(Asn1Sequence asn1sequence)
        throws IOException
    {
        _seq = asn1sequence;
        _version = (Asn1Integer)asn1sequence.readObject();
    }

    public Asn1Integer getVersion()
    {
        return _version;
    }

    public Asn1Set getCertificates()
        throws IOException
    {
        _nextObject = _seq.readObject();
        if((_nextObject instanceof Asn1TaggedObject) && ((Asn1TaggedObject)_nextObject).getTagNumber() == 0)
        {
            Asn1Set asn1set = (Asn1Set)((Asn1TaggedObject)_nextObject).getObject(17, false);
            _nextObject = null;
            return asn1set;
        } else
        {
            return null;
        }
    }

    public Asn1Set getCrls()
        throws IOException
    {
        if(_nextObject == null)
            _nextObject = _seq.readObject();
        if((_nextObject instanceof Asn1TaggedObject) && ((Asn1TaggedObject)_nextObject).getTagNumber() == 1)
        {
            Asn1Set asn1set = (Asn1Set)((Asn1TaggedObject)_nextObject).getObject(17, false);
            _nextObject = null;
            return asn1set;
        } else
        {
            return null;
        }
    }

    public Asn1Set getRecipientInfos()
        throws IOException
    {
        return (Asn1Set)_seq.readObject();
    }

    public EncryptedContentInfoParser getEncryptedContentInfo()
        throws IOException
    {
        return new EncryptedContentInfoParser((Asn1Sequence)_seq.readObject());
    }

    public Asn1Set getUnprotectedAttrs()
        throws IOException
    {
        Asn1Object asn1object = _seq.readObject();
        if(asn1object != null)
            return (Asn1Set)((Asn1TaggedObject)asn1object).getObject(17, false);
        else
            return null;
    }

    private Asn1Sequence _seq;
    private Asn1Integer _version;
    private Asn1Object _nextObject;
}
