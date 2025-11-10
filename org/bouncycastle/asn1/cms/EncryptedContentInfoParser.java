// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class EncryptedContentInfoParser
{

    public EncryptedContentInfoParser(ASN1SequenceParser asn1sequenceparser)
        throws IOException
    {
        _contentType = (DERObjectIdentifier)asn1sequenceparser.readObject();
        _contentEncryptionAlgorithm = AlgorithmIdentifier.getInstance(asn1sequenceparser.readObject().getDERObject());
        _encryptedContent = (ASN1TaggedObjectParser)asn1sequenceparser.readObject();
    }

    public DERObjectIdentifier getContentType()
    {
        return _contentType;
    }

    public AlgorithmIdentifier getContentEncryptionAlgorithm()
    {
        return _contentEncryptionAlgorithm;
    }

    public DEREncodable getEncryptedContent(int i)
        throws IOException
    {
        return _encryptedContent.getObjectParser(i, false);
    }

    private DERObjectIdentifier _contentType;
    private AlgorithmIdentifier _contentEncryptionAlgorithm;
    private ASN1TaggedObjectParser _encryptedContent;
}
