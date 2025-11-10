// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.util.ArrayList;
import java.util.List;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.PrincipalUtil;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Selector;

// Referenced classes of package org.bouncycastle.x509:
//            X509Util

public class AttributeCertificateHolder
    implements CertSelector, Selector
{

    AttributeCertificateHolder(ASN1Sequence asn1sequence)
    {
        holder = Holder.getInstance(asn1sequence);
    }

    public AttributeCertificateHolder(X509Principal x509principal, BigInteger biginteger)
    {
        holder = new Holder(new IssuerSerial(new GeneralNames(new DERSequence(new GeneralName(x509principal))), new DERInteger(biginteger)));
    }

    public AttributeCertificateHolder(X500Principal x500principal, BigInteger biginteger)
    {
        this(X509Util.convertPrincipal(x500principal), biginteger);
    }

    public AttributeCertificateHolder(X509Certificate x509certificate)
        throws CertificateParsingException
    {
        X509Principal x509principal;
        try
        {
            x509principal = PrincipalUtil.getIssuerX509Principal(x509certificate);
        }
        catch(Exception exception)
        {
            throw new CertificateParsingException(exception.getMessage());
        }
        holder = new Holder(new IssuerSerial(generateGeneralNames(x509principal), new DERInteger(x509certificate.getSerialNumber())));
    }

    public AttributeCertificateHolder(X509Principal x509principal)
    {
        holder = new Holder(generateGeneralNames(x509principal));
    }

    public AttributeCertificateHolder(X500Principal x500principal)
    {
        this(X509Util.convertPrincipal(x500principal));
    }

    public AttributeCertificateHolder(int i, String s, String s1, byte abyte0[])
    {
        holder = new Holder(new ObjectDigestInfo(i, s1, new AlgorithmIdentifier(s), Arrays.clone(abyte0)));
    }

    public int getDigestedObjectType()
    {
        if(holder.getObjectDigestInfo() != null)
            return holder.getObjectDigestInfo().getDigestedObjectType().getValue().intValue();
        else
            return -1;
    }

    public String getDigestAlgorithm()
    {
        if(holder.getObjectDigestInfo() != null)
            holder.getObjectDigestInfo().getDigestAlgorithm().getObjectId().getId();
        return null;
    }

    public byte[] getObjectDigest()
    {
        if(holder.getObjectDigestInfo() != null)
            holder.getObjectDigestInfo().getObjectDigest().getBytes();
        return null;
    }

    public String getOtherObjectTypeID()
    {
        if(holder.getObjectDigestInfo() != null)
            holder.getObjectDigestInfo().getOtherObjectTypeID().getId();
        return null;
    }

    private GeneralNames generateGeneralNames(X509Principal x509principal)
    {
        return new GeneralNames(new DERSequence(new GeneralName(x509principal)));
    }

    private boolean matchesDN(X509Principal x509principal, GeneralNames generalnames)
    {
        GeneralName ageneralname[];
        int i;
        ageneralname = generalnames.getNames();
        i = 0;
_L3:
        if(i == ageneralname.length) goto _L2; else goto _L1
_L1:
        GeneralName generalname;
        generalname = ageneralname[i];
        if(generalname.getTagNo() != 4)
            continue; /* Loop/switch isn't completed */
        if((new X509Principal(((ASN1Encodable)generalname.getName()).getEncoded())).equals(x509principal))
            return true;
        continue; /* Loop/switch isn't completed */
        IOException ioexception;
        ioexception;
        i++;
          goto _L3
_L2:
        return false;
    }

    private Object[] getNames(GeneralName ageneralname[])
    {
        ArrayList arraylist = new ArrayList(ageneralname.length);
        for(int i = 0; i != ageneralname.length; i++)
        {
            if(ageneralname[i].getTagNo() != 4)
                continue;
            try
            {
                arraylist.add(new X500Principal(((ASN1Encodable)ageneralname[i].getName()).getEncoded()));
            }
            catch(IOException ioexception)
            {
                throw new RuntimeException("badly formed Name object");
            }
        }

        return arraylist.toArray(new Object[arraylist.size()]);
    }

    private Principal[] getPrincipals(GeneralNames generalnames)
    {
        Object aobj[] = getNames(generalnames.getNames());
        ArrayList arraylist = new ArrayList();
        for(int i = 0; i != aobj.length; i++)
            if(aobj[i] instanceof Principal)
                arraylist.add(aobj[i]);

        return (Principal[])arraylist.toArray(new Principal[arraylist.size()]);
    }

    public Principal[] getEntityNames()
    {
        if(holder.getEntityName() != null)
            return getPrincipals(holder.getEntityName());
        else
            return null;
    }

    public Principal[] getIssuer()
    {
        if(holder.getBaseCertificateID() != null)
            return getPrincipals(holder.getBaseCertificateID().getIssuer());
        else
            return null;
    }

    public BigInteger getSerialNumber()
    {
        if(holder.getBaseCertificateID() != null)
            return holder.getBaseCertificateID().getSerial().getValue();
        else
            return null;
    }

    public Object clone()
    {
        return new AttributeCertificateHolder((ASN1Sequence)holder.toASN1Object());
    }

    public boolean match(Certificate certificate)
    {
        X509Certificate x509certificate;
        if(!(certificate instanceof X509Certificate))
            return false;
        x509certificate = (X509Certificate)certificate;
        if(holder.getBaseCertificateID() != null)
            return holder.getBaseCertificateID().getSerial().getValue().equals(x509certificate.getSerialNumber()) && matchesDN(PrincipalUtil.getIssuerX509Principal(x509certificate), holder.getBaseCertificateID().getIssuer());
        if(holder.getEntityName() != null && matchesDN(PrincipalUtil.getSubjectX509Principal(x509certificate), holder.getEntityName()))
            return true;
        if(holder.getObjectDigestInfo() == null)
            break MISSING_BLOCK_LABEL_210;
        Object obj = null;
        MessageDigest messagedigest;
        try
        {
            messagedigest = MessageDigest.getInstance(getDigestAlgorithm(), "BC");
        }
        catch(Exception exception)
        {
            return false;
        }
        switch(getDigestedObjectType())
        {
        case 0: // '\0'
            messagedigest.update(certificate.getPublicKey().getEncoded());
            break;

        case 1: // '\001'
            messagedigest.update(certificate.getEncoded());
            break;
        }
        if(!Arrays.areEqual(messagedigest.digest(), getObjectDigest()))
            return false;
        break MISSING_BLOCK_LABEL_210;
        CertificateEncodingException certificateencodingexception;
        certificateencodingexception;
        return false;
        return false;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof AttributeCertificateHolder))
        {
            return false;
        } else
        {
            AttributeCertificateHolder attributecertificateholder = (AttributeCertificateHolder)obj;
            return holder.equals(attributecertificateholder.holder);
        }
    }

    public int hashCode()
    {
        return holder.hashCode();
    }

    public boolean match(Object obj)
    {
        if(!(obj instanceof X509Certificate))
            return false;
        else
            return match((Certificate)obj);
    }

    final Holder holder;
}
