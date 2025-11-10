// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            GeneralSubtree

public class NameConstraints extends ASN1Encodable
{

    public NameConstraints(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(enumeration.nextElement());
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                permitted = ASN1Sequence.getInstance(asn1taggedobject, false);
                break;

            case 1: // '\001'
                excluded = ASN1Sequence.getInstance(asn1taggedobject, false);
                break;
            }
        } while(true);
    }

    public NameConstraints(Vector vector, Vector vector1)
    {
        if(vector != null)
            permitted = createSequence(vector);
        if(vector1 != null)
            excluded = createSequence(vector1);
    }

    private DERSequence createSequence(Vector vector)
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(Enumeration enumeration = vector.elements(); enumeration.hasMoreElements(); asn1encodablevector.add((GeneralSubtree)enumeration.nextElement()));
        return new DERSequence(asn1encodablevector);
    }

    public ASN1Sequence getPermittedSubtrees()
    {
        return permitted;
    }

    public ASN1Sequence getExcludedSubtrees()
    {
        return excluded;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(permitted != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, permitted));
        if(excluded != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, excluded));
        return new DERSequence(asn1encodablevector);
    }

    private ASN1Sequence permitted;
    private ASN1Sequence excluded;
}
