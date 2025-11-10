// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            ContentInfoParser

public class CompressedDataParser
{

    public CompressedDataParser(ASN1SequenceParser asn1sequenceparser)
        throws IOException
    {
        _version = (DERInteger)asn1sequenceparser.readObject();
        _compressionAlgorithm = AlgorithmIdentifier.getInstance(asn1sequenceparser.readObject().getDERObject());
        _encapContentInfo = new ContentInfoParser((ASN1SequenceParser)asn1sequenceparser.readObject());
    }

    public DERInteger getVersion()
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

    private DERInteger _version;
    private AlgorithmIdentifier _compressionAlgorithm;
    private ContentInfoParser _encapContentInfo;
}
