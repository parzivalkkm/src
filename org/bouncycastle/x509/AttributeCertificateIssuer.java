// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.Principal;
import java.security.cert.*;
import java.util.ArrayList;
import java.util.List;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.util.Selector;

public class AttributeCertificateIssuer
    implements CertSelector, Selector
{

    AttributeCertificateIssuer(AttCertIssuer attcertissuer)
    {
        form = attcertissuer.getIssuer();
    }

    public AttributeCertificateIssuer(X500Principal x500principal)
        throws IOException
    {
        this(new X509Principal(x500principal.getEncoded()));
    }

    public AttributeCertificateIssuer(X509Principal x509principal)
    {
        form = new V2Form(new GeneralNames(new DERSequence(new GeneralName(x509principal))));
    }

    private Object[] getNames()
    {
        GeneralNames generalnames;
        if(form instanceof V2Form)
            generalnames = ((V2Form)form).getIssuerName();
        else
            generalnames = (GeneralNames)form;
        GeneralName ageneralname[] = generalnames.getNames();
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

    public Principal[] getPrincipals()
    {
        Object aobj[] = getNames();
        ArrayList arraylist = new ArrayList();
        for(int i = 0; i != aobj.length; i++)
            if(aobj[i] instanceof Principal)
                arraylist.add(aobj[i]);

        return (Principal[])arraylist.toArray(new Principal[arraylist.size()]);
    }

    private boolean matchesDN(X500Principal x500principal, GeneralNames generalnames)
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
        if((new X500Principal(((ASN1Encodable)generalname.getName()).getEncoded())).equals(x500principal))
            return true;
        continue; /* Loop/switch isn't completed */
        IOException ioexception;
        ioexception;
        i++;
          goto _L3
_L2:
        return false;
    }

    public Object clone()
    {
        return new AttributeCertificateIssuer(AttCertIssuer.getInstance(form));
    }

    public boolean match(Certificate certificate)
    {
        if(!(certificate instanceof X509Certificate))
            return false;
        X509Certificate x509certificate = (X509Certificate)certificate;
        if(form instanceof V2Form)
        {
            V2Form v2form = (V2Form)form;
            if(v2form.getBaseCertificateID() != null)
                return v2form.getBaseCertificateID().getSerial().getValue().equals(x509certificate.getSerialNumber()) && matchesDN(x509certificate.getIssuerX500Principal(), v2form.getBaseCertificateID().getIssuer());
            GeneralNames generalnames1 = v2form.getIssuerName();
            if(matchesDN(x509certificate.getSubjectX500Principal(), generalnames1))
                return true;
        } else
        {
            GeneralNames generalnames = (GeneralNames)form;
            if(matchesDN(x509certificate.getSubjectX500Principal(), generalnames))
                return true;
        }
        return false;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof AttributeCertificateIssuer))
        {
            return false;
        } else
        {
            AttributeCertificateIssuer attributecertificateissuer = (AttributeCertificateIssuer)obj;
            return form.equals(attributecertificateissuer.form);
        }
    }

    public int hashCode()
    {
        return form.hashCode();
    }

    public boolean match(Object obj)
    {
        if(!(obj instanceof X509Certificate))
            return false;
        else
            return match((Certificate)obj);
    }

    final ASN1Encodable form;
}
