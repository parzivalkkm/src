// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            GeneralName, GeneralNames

public class RoleSyntax extends ASN1Encodable
{

    public static RoleSyntax getInstance(Object obj)
    {
        if(obj == null || (obj instanceof RoleSyntax))
            return (RoleSyntax)obj;
        if(obj instanceof ASN1Sequence)
            return new RoleSyntax((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Unknown object in RoleSyntax factory.");
    }

    public RoleSyntax(GeneralNames generalnames, GeneralName generalname)
    {
        if(generalname == null || generalname.getTagNo() != 6 || ((DERString)generalname.getName()).getString().equals(""))
        {
            throw new IllegalArgumentException("the role name MUST be non empty and MUST use the URI option of GeneralName");
        } else
        {
            roleAuthority = generalnames;
            roleName = generalname;
            return;
        }
    }

    public RoleSyntax(GeneralName generalname)
    {
        this(null, generalname);
    }

    public RoleSyntax(String s)
    {
        this(new GeneralName(6, s != null ? s : ""));
    }

    public RoleSyntax(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() < 1 || asn1sequence.size() > 2)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        for(int i = 0; i != asn1sequence.size(); i++)
        {
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(i));
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                roleAuthority = GeneralNames.getInstance(asn1taggedobject, false);
                break;

            case 1: // '\001'
                roleName = GeneralName.getInstance(asn1taggedobject, false);
                break;

            default:
                throw new IllegalArgumentException("Unknown tag in RoleSyntax");
            }
        }

    }

    public GeneralNames getRoleAuthority()
    {
        return roleAuthority;
    }

    public GeneralName getRoleName()
    {
        return roleName;
    }

    public String getRoleNameAsString()
    {
        DERString derstring = (DERString)roleName.getName();
        return derstring.getString();
    }

    public String[] getRoleAuthorityAsString()
    {
        if(roleAuthority == null)
            return new String[0];
        GeneralName ageneralname[] = roleAuthority.getNames();
        String as[] = new String[ageneralname.length];
        for(int i = 0; i < ageneralname.length; i++)
        {
            org.bouncycastle.asn1.DEREncodable derencodable = ageneralname[i].getName();
            if(derencodable instanceof DERString)
                as[i] = ((DERString)derencodable).getString();
            else
                as[i] = derencodable.toString();
        }

        return as;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(roleAuthority != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, roleAuthority));
        asn1encodablevector.add(new DERTaggedObject(false, 1, roleName));
        return new DERSequence(asn1encodablevector);
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer("Name: " + getRoleNameAsString() + " - Auth: ");
        if(roleAuthority == null || roleAuthority.getNames().length == 0)
        {
            stringbuffer.append("N/A");
        } else
        {
            String as[] = getRoleAuthorityAsString();
            stringbuffer.append('[').append(as[0]);
            for(int i = 1; i < as.length; i++)
                stringbuffer.append(", ").append(as[i]);

            stringbuffer.append(']');
        }
        return stringbuffer.toString();
    }

    private GeneralNames roleAuthority;
    private GeneralName roleName;
}
