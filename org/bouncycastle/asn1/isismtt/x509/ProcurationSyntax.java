// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x500.DirectoryString;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.IssuerSerial;

public class ProcurationSyntax extends ASN1Encodable
{

    public static ProcurationSyntax getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ProcurationSyntax))
            return (ProcurationSyntax)obj;
        if(obj instanceof ASN1Sequence)
            return new ProcurationSyntax((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private ProcurationSyntax(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() < 1 || asn1sequence.size() > 3)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        Enumeration enumeration = asn1sequence.getObjects();
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(enumeration.nextElement());
            switch(asn1taggedobject.getTagNo())
            {
            case 1: // '\001'
                country = DERPrintableString.getInstance(asn1taggedobject, true).getString();
                break;

            case 2: // '\002'
                typeOfSubstitution = DirectoryString.getInstance(asn1taggedobject, true);
                break;

            case 3: // '\003'
                DERObject derobject = asn1taggedobject.getObject();
                if(derobject instanceof ASN1TaggedObject)
                    thirdPerson = GeneralName.getInstance(derobject);
                else
                    certRef = IssuerSerial.getInstance(derobject);
                break;

            default:
                throw new IllegalArgumentException("Bad tag number: " + asn1taggedobject.getTagNo());
            }
        } while(true);
    }

    public ProcurationSyntax(String s, DirectoryString directorystring, IssuerSerial issuerserial)
    {
        country = s;
        typeOfSubstitution = directorystring;
        thirdPerson = null;
        certRef = issuerserial;
    }

    public ProcurationSyntax(String s, DirectoryString directorystring, GeneralName generalname)
    {
        country = s;
        typeOfSubstitution = directorystring;
        thirdPerson = generalname;
        certRef = null;
    }

    public String getCountry()
    {
        return country;
    }

    public DirectoryString getTypeOfSubstitution()
    {
        return typeOfSubstitution;
    }

    public GeneralName getThirdPerson()
    {
        return thirdPerson;
    }

    public IssuerSerial getCertRef()
    {
        return certRef;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(country != null)
            asn1encodablevector.add(new DERTaggedObject(true, 1, new DERPrintableString(country, true)));
        if(typeOfSubstitution != null)
            asn1encodablevector.add(new DERTaggedObject(true, 2, typeOfSubstitution));
        if(thirdPerson != null)
            asn1encodablevector.add(new DERTaggedObject(true, 3, thirdPerson));
        else
            asn1encodablevector.add(new DERTaggedObject(true, 3, certRef));
        return new DERSequence(asn1encodablevector);
    }

    private String country;
    private DirectoryString typeOfSubstitution;
    private GeneralName thirdPerson;
    private IssuerSerial certRef;
}
