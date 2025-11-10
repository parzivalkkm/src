// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.sasn1.*;

// Referenced classes of package org.bouncycastle.sasn1.cms:
//            ContentInfoParser

/**
 * @deprecated Class CompressedDataParser is deprecated
 */

public class CompressedDataParser
{

    public CompressedDataParser(Asn1Sequence asn1sequence)
        throws IOException
    {
        _version = (Asn1Integer)asn1sequence.readObject();
        _compressionAlgorithm = AlgorithmIdentifier.getInstance((new ASN1InputStream(((DerSequence)asn1sequence.readObject()).getEncoded())).readObject());
        _encapContentInfo = new ContentInfoParser((Asn1Sequence)asn1sequence.readObject());
    }

    public Asn1Integer getVersion()
    {
        return _version;
    }

    public AlgorithmIdentifier getCompressionAlgorithmIdentifier()
    {
        return _compressionAlgorithm;
    }

    public ContentInfoParser getEncapContentInfo()
    {
        return _encapContentInfo;
    }

    private Asn1Integer _version;
    private AlgorithmIdentifier _compressionAlgorithm;
    private ContentInfoParser _encapContentInfo;
}
