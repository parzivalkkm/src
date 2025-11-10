// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            GeneralName

public class GeneralSubtree extends ASN1Encodable
{

    public GeneralSubtree(ASN1Sequence asn1sequence)
    {
        base = GeneralName.getInstance(asn1sequence.getObjectAt(0));
        switch(asn1sequence.size())
        {
        case 1: // '\001'
            break;

        case 2: // '\002'
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(1));
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                minimum = DERInteger.getInstance(asn1taggedobject, false);
                break;

            case 1: // '\001'
                maximum = DERInteger.getInstance(asn1taggedobject, false);
                break;

            default:
                throw new IllegalArgumentException("Bad tag number: " + asn1taggedobject.getTagNo());
            }
            break;

        case 3: // '\003'
            minimum = DERInteger.getInstance(ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(1)));
            maximum = DERInteger.getInstance(ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(2)));
            break;

        default:
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        }
    }

    public GeneralSubtree(GeneralName generalname, BigInteger biginteger, BigInteger biginteger1)
    {
        base = generalname;
        if(biginteger1 != null)
            maximum = new DERInteger(biginteger1);
        if(biginteger == null)
            minimum = null;
        else
            minimum = new DERInteger(biginteger);
    }

    public GeneralSubtree(GeneralName generalname)
    {
        this(generalname, null, null);
    }

    public static GeneralSubtree getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return new GeneralSubtree(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static GeneralSubtree getInstance(Object obj)
    {
        if(obj == null)
            return null;
        if(obj instanceof GeneralSubtree)
            return (GeneralSubtree)obj;
        else
            return new GeneralSubtree(ASN1Sequence.getInstance(obj));
    }

    public GeneralName getBase()
    {
        return base;
    }

    public BigInteger getMinimum()
    {
        if(minimum == null)
            return ZERO;
        else
            return minimum.getValue();
    }

    public BigInteger getMaximum()
    {
        if(maximum == null)
            return null;
        else
            return maximum.getValue();
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(base);
        if(minimum != null && !minimum.getValue().equals(ZERO))
            asn1encodablevector.add(new DERTaggedObject(false, 0, minimum));
        if(maximum != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, maximum));
        return new DERSequence(asn1encodablevector);
    }

    private static final BigInteger ZERO = BigInteger.valueOf(0L);
    private GeneralName base;
    private DERInteger minimum;
    private DERInteger maximum;

}
