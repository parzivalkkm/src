// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;

public class DeclarationOfMajority extends ASN1Encodable
    implements ASN1Choice
{

    public DeclarationOfMajority(int i)
    {
        declaration = new DERTaggedObject(false, 0, new DERInteger(i));
    }

    public DeclarationOfMajority(boolean flag, String s)
    {
        if(s.length() > 2)
            throw new IllegalArgumentException("country can only be 2 characters");
        if(flag)
        {
            declaration = new DERTaggedObject(false, 1, new DERSequence(new DERPrintableString(s, true)));
        } else
        {
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            asn1encodablevector.add(DERBoolean.FALSE);
            asn1encodablevector.add(new DERPrintableString(s, true));
            declaration = new DERTaggedObject(false, 1, new DERSequence(asn1encodablevector));
        }
    }

    public DeclarationOfMajority(DERGeneralizedTime dergeneralizedtime)
    {
        declaration = new DERTaggedObject(false, 2, dergeneralizedtime);
    }

    public static DeclarationOfMajority getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DeclarationOfMajority))
            return (DeclarationOfMajority)obj;
        if(obj instanceof ASN1TaggedObject)
            return new DeclarationOfMajority((ASN1TaggedObject)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private DeclarationOfMajority(ASN1TaggedObject asn1taggedobject)
    {
        if(asn1taggedobject.getTagNo() > 2)
        {
            throw new IllegalArgumentException("Bad tag number: " + asn1taggedobject.getTagNo());
        } else
        {
            declaration = asn1taggedobject;
            return;
        }
    }

    public DERObject toASN1Object()
    {
        return declaration;
    }

    public int getType()
    {
        return declaration.getTagNo();
    }

    public int notYoungerThan()
    {
        if(declaration.getTagNo() != 0)
            return -1;
        else
            return DERInteger.getInstance(declaration, false).getValue().intValue();
    }

    public ASN1Sequence fullAgeAtCountry()
    {
        if(declaration.getTagNo() != 1)
            return null;
        else
            return ASN1Sequence.getInstance(declaration, false);
    }

    public DERGeneralizedTime getDateOfBirth()
    {
        if(declaration.getTagNo() != 2)
            return null;
        else
            return DERGeneralizedTime.getInstance(declaration, false);
    }

    public static final int notYoungerThan = 0;
    public static final int fullAgeAtCountry = 1;
    public static final int dateOfBirth = 2;
    private ASN1TaggedObject declaration;
}
