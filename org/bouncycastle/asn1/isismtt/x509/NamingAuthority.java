// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.isismtt.ISISMTTObjectIdentifiers;
import org.bouncycastle.asn1.x500.DirectoryString;

public class NamingAuthority extends ASN1Encodable
{

    public static NamingAuthority getInstance(Object obj)
    {
        if(obj == null || (obj instanceof NamingAuthority))
            return (NamingAuthority)obj;
        if(obj instanceof ASN1Sequence)
            return new NamingAuthority((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static NamingAuthority getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    private NamingAuthority(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() > 3)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        Enumeration enumeration = asn1sequence.getObjects();
        if(enumeration.hasMoreElements())
        {
            DEREncodable derencodable = (DEREncodable)enumeration.nextElement();
            if(derencodable instanceof DERObjectIdentifier)
                namingAuthorityId = (DERObjectIdentifier)derencodable;
            else
            if(derencodable instanceof DERIA5String)
                namingAuthorityUrl = DERIA5String.getInstance(derencodable).getString();
            else
            if(derencodable instanceof DERString)
                namingAuthorityText = DirectoryString.getInstance(derencodable);
            else
                throw new IllegalArgumentException("Bad object encountered: " + derencodable.getClass());
        }
        if(enumeration.hasMoreElements())
        {
            DEREncodable derencodable1 = (DEREncodable)enumeration.nextElement();
            if(derencodable1 instanceof DERIA5String)
                namingAuthorityUrl = DERIA5String.getInstance(derencodable1).getString();
            else
            if(derencodable1 instanceof DERString)
                namingAuthorityText = DirectoryString.getInstance(derencodable1);
            else
                throw new IllegalArgumentException("Bad object encountered: " + derencodable1.getClass());
        }
        if(enumeration.hasMoreElements())
        {
            DEREncodable derencodable2 = (DEREncodable)enumeration.nextElement();
            if(derencodable2 instanceof DERString)
                namingAuthorityText = DirectoryString.getInstance(derencodable2);
            else
                throw new IllegalArgumentException("Bad object encountered: " + derencodable2.getClass());
        }
    }

    public DERObjectIdentifier getNamingAuthorityId()
    {
        return namingAuthorityId;
    }

    public DirectoryString getNamingAuthorityText()
    {
        return namingAuthorityText;
    }

    public String getNamingAuthorityUrl()
    {
        return namingAuthorityUrl;
    }

    public NamingAuthority(DERObjectIdentifier derobjectidentifier, String s, DirectoryString directorystring)
    {
        namingAuthorityId = derobjectidentifier;
        namingAuthorityUrl = s;
        namingAuthorityText = directorystring;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(namingAuthorityId != null)
            asn1encodablevector.add(namingAuthorityId);
        if(namingAuthorityUrl != null)
            asn1encodablevector.add(new DERIA5String(namingAuthorityUrl, true));
        if(namingAuthorityText != null)
            asn1encodablevector.add(namingAuthorityText);
        return new DERSequence(asn1encodablevector);
    }

    public static final DERObjectIdentifier id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern;
    private DERObjectIdentifier namingAuthorityId;
    private String namingAuthorityUrl;
    private DirectoryString namingAuthorityText;

    static 
    {
        id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern = new DERObjectIdentifier(ISISMTTObjectIdentifiers.id_isismtt_at_namingAuthorities + ".1");
    }
}
