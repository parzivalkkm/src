// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            CMSObjectIdentifiers

public class ContentInfo extends ASN1Encodable
    implements CMSObjectIdentifiers
{

    public static ContentInfo getInstance(Object obj)
    {
        if(obj instanceof ContentInfo)
            return (ContentInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new ContentInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public ContentInfo(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        contentType = (DERObjectIdentifier)enumeration.nextElement();
        if(enumeration.hasMoreElements())
            content = ((ASN1TaggedObject)enumeration.nextElement()).getObject();
    }

    public ContentInfo(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        contentType = derobjectidentifier;
        content = derencodable;
    }

    public DERObjectIdentifier getContentType()
    {
        return contentType;
    }

    public DEREncodable getContent()
    {
        return content;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(contentType);
        if(content != null)
            asn1encodablevector.add(new BERTaggedObject(0, content));
        return new BERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier contentType;
    private DEREncodable content;
}
