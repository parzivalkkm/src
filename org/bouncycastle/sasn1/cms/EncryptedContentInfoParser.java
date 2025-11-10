// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.sasn1.*;

/**
 * @deprecated Class EncryptedContentInfoParser is deprecated
 */

public class EncryptedContentInfoParser
{

    public EncryptedContentInfoParser(Asn1Sequence asn1sequence)
        throws IOException
    {
        _contentType = (Asn1ObjectIdentifier)asn1sequence.readObject();
        _contentEncryptionAlgorithm = AlgorithmIdentifier.getInstance((new ASN1InputStream(((DerSequence)asn1sequence.readObject()).getEncoded())).readObject());
        _encryptedContent = (Asn1TaggedObject)asn1sequence.readObject();
    }

    public Asn1ObjectIdentifier getContentType()
    {
        return _contentType;
    }

    public AlgorithmIdentifier getContentEncryptionAlgorithm()
    {
        return _contentEncryptionAlgorithm;
    }

    public Asn1Object getEncryptedContent(int i)
        throws IOException
    {
        return _encryptedContent.getObject(i, false);
    }

    private Asn1ObjectIdentifier _contentType;
    private AlgorithmIdentifier _contentEncryptionAlgorithm;
    private Asn1TaggedObject _encryptedContent;
}
