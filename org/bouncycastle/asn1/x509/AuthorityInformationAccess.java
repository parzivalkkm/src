// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509Extension, AccessDescription, GeneralName

public class AuthorityInformationAccess extends ASN1Encodable
{

    public static AuthorityInformationAccess getInstance(Object obj)
    {
        if(obj instanceof AuthorityInformationAccess)
            return (AuthorityInformationAccess)obj;
        if(obj instanceof ASN1Sequence)
            return new AuthorityInformationAccess((ASN1Sequence)obj);
        if(obj instanceof X509Extension)
            return getInstance(X509Extension.convertValueToObject((X509Extension)obj));
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public AuthorityInformationAccess(ASN1Sequence asn1sequence)
    {
        descriptions = new AccessDescription[asn1sequence.size()];
        for(int i = 0; i != asn1sequence.size(); i++)
            descriptions[i] = AccessDescription.getInstance(asn1sequence.getObjectAt(i));

    }

    public AuthorityInformationAccess(DERObjectIdentifier derobjectidentifier, GeneralName generalname)
    {
        descriptions = new AccessDescription[1];
        descriptions[0] = new AccessDescription(derobjectidentifier, generalname);
    }

    public AccessDescription[] getAccessDescriptions()
    {
        return descriptions;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(int i = 0; i != descriptions.length; i++)
            asn1encodablevector.add(descriptions[i]);

        return new DERSequence(asn1encodablevector);
    }

    public String toString()
    {
        return "AuthorityInformationAccess: Oid(" + descriptions[0].getAccessMethod().getId() + ")";
    }

    private AccessDescription descriptions[];
}
