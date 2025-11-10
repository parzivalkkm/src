// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509.sigi;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x500.DirectoryString;

// Referenced classes of package org.bouncycastle.asn1.x509.sigi:
//            NameOrPseudonym

public class PersonalData extends ASN1Encodable
{

    public static PersonalData getInstance(Object obj)
    {
        if(obj == null || (obj instanceof PersonalData))
            return (PersonalData)obj;
        if(obj instanceof ASN1Sequence)
            return new PersonalData((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private PersonalData(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() < 1)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        Enumeration enumeration = asn1sequence.getObjects();
        nameOrPseudonym = NameOrPseudonym.getInstance(enumeration.nextElement());
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(enumeration.nextElement());
            int i = asn1taggedobject.getTagNo();
            switch(i)
            {
            case 0: // '\0'
                nameDistinguisher = DERInteger.getInstance(asn1taggedobject, false).getValue();
                break;

            case 1: // '\001'
                dateOfBirth = DERGeneralizedTime.getInstance(asn1taggedobject, false);
                break;

            case 2: // '\002'
                placeOfBirth = DirectoryString.getInstance(asn1taggedobject, true);
                break;

            case 3: // '\003'
                gender = DERPrintableString.getInstance(asn1taggedobject, false).getString();
                break;

            case 4: // '\004'
                postalAddress = DirectoryString.getInstance(asn1taggedobject, true);
                break;

            default:
                throw new IllegalArgumentException("Bad tag number: " + asn1taggedobject.getTagNo());
            }
        } while(true);
    }

    public PersonalData(NameOrPseudonym nameorpseudonym, BigInteger biginteger, DERGeneralizedTime dergeneralizedtime, DirectoryString directorystring, String s, DirectoryString directorystring1)
    {
        nameOrPseudonym = nameorpseudonym;
        dateOfBirth = dergeneralizedtime;
        gender = s;
        nameDistinguisher = biginteger;
        postalAddress = directorystring1;
        placeOfBirth = directorystring;
    }

    public NameOrPseudonym getNameOrPseudonym()
    {
        return nameOrPseudonym;
    }

    public BigInteger getNameDistinguisher()
    {
        return nameDistinguisher;
    }

    public DERGeneralizedTime getDateOfBirth()
    {
        return dateOfBirth;
    }

    public DirectoryString getPlaceOfBirth()
    {
        return placeOfBirth;
    }

    public String getGender()
    {
        return gender;
    }

    public DirectoryString getPostalAddress()
    {
        return postalAddress;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(nameOrPseudonym);
        if(nameDistinguisher != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, new DERInteger(nameDistinguisher)));
        if(dateOfBirth != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, dateOfBirth));
        if(placeOfBirth != null)
            asn1encodablevector.add(new DERTaggedObject(true, 2, placeOfBirth));
        if(gender != null)
            asn1encodablevector.add(new DERTaggedObject(false, 3, new DERPrintableString(gender, true)));
        if(postalAddress != null)
            asn1encodablevector.add(new DERTaggedObject(true, 4, postalAddress));
        return new DERSequence(asn1encodablevector);
    }

    private NameOrPseudonym nameOrPseudonym;
    private BigInteger nameDistinguisher;
    private DERGeneralizedTime dateOfBirth;
    private DirectoryString placeOfBirth;
    private String gender;
    private DirectoryString postalAddress;
}
