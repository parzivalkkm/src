// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509.sigi;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x500.DirectoryString;

public class NameOrPseudonym extends ASN1Encodable
    implements ASN1Choice
{

    public static NameOrPseudonym getInstance(Object obj)
    {
        if(obj == null || (obj instanceof NameOrPseudonym))
            return (NameOrPseudonym)obj;
        if(obj instanceof DERString)
            return new NameOrPseudonym(DirectoryString.getInstance(obj));
        if(obj instanceof ASN1Sequence)
            return new NameOrPseudonym((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public NameOrPseudonym(DirectoryString directorystring)
    {
        pseudonym = directorystring;
    }

    private NameOrPseudonym(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        if(!(asn1sequence.getObjectAt(0) instanceof DERString))
        {
            throw new IllegalArgumentException("Bad object encountered: " + asn1sequence.getObjectAt(0).getClass());
        } else
        {
            surname = DirectoryString.getInstance(asn1sequence.getObjectAt(0));
            givenName = ASN1Sequence.getInstance(asn1sequence.getObjectAt(1));
            return;
        }
    }

    public NameOrPseudonym(String s)
    {
        this(new DirectoryString(s));
    }

    public NameOrPseudonym(DirectoryString directorystring, ASN1Sequence asn1sequence)
    {
        surname = directorystring;
        givenName = asn1sequence;
    }

    public DirectoryString getPseudonym()
    {
        return pseudonym;
    }

    public DirectoryString getSurname()
    {
        return surname;
    }

    public DirectoryString[] getGivenName()
    {
        DirectoryString adirectorystring[] = new DirectoryString[givenName.size()];
        int i = 0;
        for(Enumeration enumeration = givenName.getObjects(); enumeration.hasMoreElements();)
            adirectorystring[i++] = DirectoryString.getInstance(enumeration.nextElement());

        return adirectorystring;
    }

    public DERObject toASN1Object()
    {
        if(pseudonym != null)
        {
            return pseudonym.toASN1Object();
        } else
        {
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            asn1encodablevector.add(surname);
            asn1encodablevector.add(givenName);
            return new DERSequence(asn1encodablevector);
        }
    }

    private DirectoryString pseudonym;
    private DirectoryString surname;
    private ASN1Sequence givenName;
}
