// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x500.DirectoryString;

// Referenced classes of package org.bouncycastle.asn1.isismtt.x509:
//            NamingAuthority

public class ProfessionInfo extends ASN1Encodable
{

    public static ProfessionInfo getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ProfessionInfo))
            return (ProfessionInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new ProfessionInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private ProfessionInfo(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() > 5)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        Enumeration enumeration = asn1sequence.getObjects();
        DEREncodable derencodable = (DEREncodable)enumeration.nextElement();
        if(derencodable instanceof ASN1TaggedObject)
        {
            if(((ASN1TaggedObject)derencodable).getTagNo() != 0)
                throw new IllegalArgumentException("Bad tag number: " + ((ASN1TaggedObject)derencodable).getTagNo());
            namingAuthority = NamingAuthority.getInstance((ASN1TaggedObject)derencodable, true);
            derencodable = (DEREncodable)enumeration.nextElement();
        }
        professionItems = ASN1Sequence.getInstance(derencodable);
        if(enumeration.hasMoreElements())
        {
            DEREncodable derencodable1 = (DEREncodable)enumeration.nextElement();
            if(derencodable1 instanceof ASN1Sequence)
                professionOIDs = ASN1Sequence.getInstance(derencodable1);
            else
            if(derencodable1 instanceof DERPrintableString)
                registrationNumber = DERPrintableString.getInstance(derencodable1).getString();
            else
            if(derencodable1 instanceof ASN1OctetString)
                addProfessionInfo = ASN1OctetString.getInstance(derencodable1);
            else
                throw new IllegalArgumentException("Bad object encountered: " + derencodable1.getClass());
        }
        if(enumeration.hasMoreElements())
        {
            DEREncodable derencodable2 = (DEREncodable)enumeration.nextElement();
            if(derencodable2 instanceof DERPrintableString)
                registrationNumber = DERPrintableString.getInstance(derencodable2).getString();
            else
            if(derencodable2 instanceof DEROctetString)
                addProfessionInfo = (DEROctetString)derencodable2;
            else
                throw new IllegalArgumentException("Bad object encountered: " + derencodable2.getClass());
        }
        if(enumeration.hasMoreElements())
        {
            DEREncodable derencodable3 = (DEREncodable)enumeration.nextElement();
            if(derencodable3 instanceof DEROctetString)
                addProfessionInfo = (DEROctetString)derencodable3;
            else
                throw new IllegalArgumentException("Bad object encountered: " + derencodable3.getClass());
        }
    }

    public ProfessionInfo(NamingAuthority namingauthority, DirectoryString adirectorystring[], DERObjectIdentifier aderobjectidentifier[], String s, ASN1OctetString asn1octetstring)
    {
        namingAuthority = namingauthority;
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(int i = 0; i != adirectorystring.length; i++)
            asn1encodablevector.add(adirectorystring[i]);

        professionItems = new DERSequence(asn1encodablevector);
        if(aderobjectidentifier != null)
        {
            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            for(int j = 0; j != aderobjectidentifier.length; j++)
                asn1encodablevector1.add(aderobjectidentifier[j]);

            professionOIDs = new DERSequence(asn1encodablevector1);
        }
        registrationNumber = s;
        addProfessionInfo = asn1octetstring;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(namingAuthority != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, namingAuthority));
        asn1encodablevector.add(professionItems);
        if(professionOIDs != null)
            asn1encodablevector.add(professionOIDs);
        if(registrationNumber != null)
            asn1encodablevector.add(new DERPrintableString(registrationNumber, true));
        if(addProfessionInfo != null)
            asn1encodablevector.add(addProfessionInfo);
        return new DERSequence(asn1encodablevector);
    }

    public ASN1OctetString getAddProfessionInfo()
    {
        return addProfessionInfo;
    }

    public NamingAuthority getNamingAuthority()
    {
        return namingAuthority;
    }

    public DirectoryString[] getProfessionItems()
    {
        DirectoryString adirectorystring[] = new DirectoryString[professionItems.size()];
        int i = 0;
        for(Enumeration enumeration = professionItems.getObjects(); enumeration.hasMoreElements();)
            adirectorystring[i++] = DirectoryString.getInstance(enumeration.nextElement());

        return adirectorystring;
    }

    public DERObjectIdentifier[] getProfessionOIDs()
    {
        if(professionOIDs == null)
            return new DERObjectIdentifier[0];
        DERObjectIdentifier aderobjectidentifier[] = new DERObjectIdentifier[professionOIDs.size()];
        int i = 0;
        for(Enumeration enumeration = professionOIDs.getObjects(); enumeration.hasMoreElements();)
            aderobjectidentifier[i++] = DERObjectIdentifier.getInstance(enumeration.nextElement());

        return aderobjectidentifier;
    }

    public String getRegistrationNumber()
    {
        return registrationNumber;
    }

    public static final DERObjectIdentifier Rechtsanwltin;
    public static final DERObjectIdentifier Rechtsanwalt;
    public static final DERObjectIdentifier Rechtsbeistand;
    public static final DERObjectIdentifier Steuerberaterin;
    public static final DERObjectIdentifier Steuerberater;
    public static final DERObjectIdentifier Steuerbevollmchtigte;
    public static final DERObjectIdentifier Steuerbevollmchtigter;
    public static final DERObjectIdentifier Notarin;
    public static final DERObjectIdentifier Notar;
    public static final DERObjectIdentifier Notarvertreterin;
    public static final DERObjectIdentifier Notarvertreter;
    public static final DERObjectIdentifier Notariatsverwalterin;
    public static final DERObjectIdentifier Notariatsverwalter;
    public static final DERObjectIdentifier Wirtschaftsprferin;
    public static final DERObjectIdentifier Wirtschaftsprfer;
    public static final DERObjectIdentifier VereidigteBuchprferin;
    public static final DERObjectIdentifier VereidigterBuchprfer;
    public static final DERObjectIdentifier Patentanwltin;
    public static final DERObjectIdentifier Patentanwalt;
    private NamingAuthority namingAuthority;
    private ASN1Sequence professionItems;
    private ASN1Sequence professionOIDs;
    private String registrationNumber;
    private ASN1OctetString addProfessionInfo;

    static 
    {
        Rechtsanwltin = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".1");
        Rechtsanwalt = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".2");
        Rechtsbeistand = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".3");
        Steuerberaterin = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".4");
        Steuerberater = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".5");
        Steuerbevollmchtigte = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".6");
        Steuerbevollmchtigter = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".7");
        Notarin = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".8");
        Notar = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".9");
        Notarvertreterin = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".10");
        Notarvertreter = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".11");
        Notariatsverwalterin = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".12");
        Notariatsverwalter = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".13");
        Wirtschaftsprferin = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".14");
        Wirtschaftsprfer = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".15");
        VereidigteBuchprferin = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".16");
        VereidigterBuchprfer = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".17");
        Patentanwltin = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".18");
        Patentanwalt = new DERObjectIdentifier(NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern + ".19");
    }
}
