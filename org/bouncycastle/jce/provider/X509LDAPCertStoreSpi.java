// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.*;
import java.util.*;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.x509.CertificatePair;
import org.bouncycastle.asn1.x509.X509CertificateStructure;
import org.bouncycastle.jce.X509LDAPCertStoreParameters;

public class X509LDAPCertStoreSpi extends CertStoreSpi
{

    public X509LDAPCertStoreSpi(CertStoreParameters certstoreparameters)
        throws InvalidAlgorithmParameterException
    {
        super(certstoreparameters);
        if(!(certstoreparameters instanceof X509LDAPCertStoreParameters))
        {
            throw new InvalidAlgorithmParameterException("org.bouncycastle.jce.provider.LDAPCertStoreSpi: parameter must be a LDAPCertStoreParameters object\n" + certstoreparameters.toString());
        } else
        {
            params = (X509LDAPCertStoreParameters)certstoreparameters;
            return;
        }
    }

    private DirContext connectLDAP()
        throws NamingException
    {
        Properties properties = new Properties();
        properties.setProperty("java.naming.factory.initial", LDAP_PROVIDER);
        properties.setProperty("java.naming.batchsize", "0");
        properties.setProperty("java.naming.provider.url", params.getLdapURL());
        properties.setProperty("java.naming.factory.url.pkgs", "com.sun.jndi.url");
        properties.setProperty("java.naming.referral", REFERRALS_IGNORE);
        properties.setProperty("java.naming.security.authentication", "none");
        InitialDirContext initialdircontext = new InitialDirContext(properties);
        return initialdircontext;
    }

    private String parseDN(String s, String s1)
    {
        String s2 = s;
        int i = s2.toLowerCase().indexOf(s1.toLowerCase());
        s2 = s2.substring(i + s1.length());
        int j = s2.indexOf(',');
        if(j == -1)
            j = s2.length();
        do
        {
            if(s2.charAt(j - 1) != '\\')
                break;
            j = s2.indexOf(',', j + 1);
            if(j == -1)
                j = s2.length();
        } while(true);
        s2 = s2.substring(0, j);
        i = s2.indexOf('=');
        s2 = s2.substring(i + 1);
        if(s2.charAt(0) == ' ')
            s2 = s2.substring(1);
        if(s2.startsWith("\""))
            s2 = s2.substring(1);
        if(s2.endsWith("\""))
            s2 = s2.substring(0, s2.length() - 1);
        return s2;
    }

    public Collection engineGetCertificates(CertSelector certselector)
        throws CertStoreException
    {
        if(!(certselector instanceof X509CertSelector))
            throw new CertStoreException("selector is not a X509CertSelector");
        X509CertSelector x509certselector = (X509CertSelector)certselector;
        HashSet hashset = new HashSet();
        Set set = getEndCertificates(x509certselector);
        set.addAll(getCACertificates(x509certselector));
        set.addAll(getCrossCertificates(x509certselector));
        Iterator iterator = set.iterator();
        try
        {
            CertificateFactory certificatefactory = CertificateFactory.getInstance("X.509", "BC");
            while(iterator.hasNext()) 
            {
                byte abyte0[] = (byte[])iterator.next();
                ArrayList arraylist = new ArrayList();
                arraylist.add(abyte0);
                try
                {
                    CertificatePair certificatepair = CertificatePair.getInstance((new ASN1InputStream(abyte0)).readObject());
                    arraylist.clear();
                    if(certificatepair.getForward() != null)
                        arraylist.add(certificatepair.getForward().getEncoded());
                    if(certificatepair.getReverse() != null)
                        arraylist.add(certificatepair.getReverse().getEncoded());
                }
                catch(IOException ioexception) { }
                catch(IllegalArgumentException illegalargumentexception) { }
                Iterator iterator1 = arraylist.iterator();
                while(iterator1.hasNext()) 
                {
                    ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream((byte[])iterator1.next());
                    try
                    {
                        java.security.cert.Certificate certificate = certificatefactory.generateCertificate(bytearrayinputstream);
                        if(x509certselector.match(certificate))
                            hashset.add(certificate);
                    }
                    catch(Exception exception1) { }
                }
            }
        }
        catch(Exception exception)
        {
            throw new CertStoreException("certificate cannot be constructed from LDAP result: " + exception);
        }
        return hashset;
    }

    private Set certSubjectSerialSearch(X509CertSelector x509certselector, String as[], String s, String s1)
        throws CertStoreException
    {
        HashSet hashset = new HashSet();
        try
        {
            if(x509certselector.getSubjectAsBytes() != null || x509certselector.getSubjectAsString() != null || x509certselector.getCertificate() != null)
            {
                String s2 = null;
                String s3 = null;
                if(x509certselector.getCertificate() != null)
                {
                    s2 = x509certselector.getCertificate().getSubjectX500Principal().getName("RFC1779");
                    s3 = x509certselector.getCertificate().getSerialNumber().toString();
                } else
                if(x509certselector.getSubjectAsBytes() != null)
                    s2 = (new X500Principal(x509certselector.getSubjectAsBytes())).getName("RFC1779");
                else
                    s2 = x509certselector.getSubjectAsString();
                String s4 = parseDN(s2, s1);
                hashset.addAll(search(s, "*" + s4 + "*", as));
                if(s3 != null && params.getSearchForSerialNumberIn() != null)
                {
                    String s5 = s3;
                    s = params.getSearchForSerialNumberIn();
                    hashset.addAll(search(s, "*" + s5 + "*", as));
                }
            } else
            {
                hashset.addAll(search(s, "*", as));
            }
        }
        catch(IOException ioexception)
        {
            throw new CertStoreException("exception processing selector: " + ioexception);
        }
        return hashset;
    }

    private Set getEndCertificates(X509CertSelector x509certselector)
        throws CertStoreException
    {
        String as[] = {
            params.getUserCertificateAttribute()
        };
        String s = params.getLdapUserCertificateAttributeName();
        String s1 = params.getUserCertificateSubjectAttributeName();
        Set set = certSubjectSerialSearch(x509certselector, as, s, s1);
        return set;
    }

    private Set getCACertificates(X509CertSelector x509certselector)
        throws CertStoreException
    {
        String as[] = {
            params.getCACertificateAttribute()
        };
        String s = params.getLdapCACertificateAttributeName();
        String s1 = params.getCACertificateSubjectAttributeName();
        Set set = certSubjectSerialSearch(x509certselector, as, s, s1);
        if(set.isEmpty())
            set.addAll(search(null, "*", as));
        return set;
    }

    private Set getCrossCertificates(X509CertSelector x509certselector)
        throws CertStoreException
    {
        String as[] = {
            params.getCrossCertificateAttribute()
        };
        String s = params.getLdapCrossCertificateAttributeName();
        String s1 = params.getCrossCertificateSubjectAttributeName();
        Set set = certSubjectSerialSearch(x509certselector, as, s, s1);
        if(set.isEmpty())
            set.addAll(search(null, "*", as));
        return set;
    }

    public Collection engineGetCRLs(CRLSelector crlselector)
        throws CertStoreException
    {
        String as[] = {
            params.getCertificateRevocationListAttribute()
        };
        if(!(crlselector instanceof X509CRLSelector))
            throw new CertStoreException("selector is not a X509CRLSelector");
        X509CRLSelector x509crlselector = (X509CRLSelector)crlselector;
        HashSet hashset = new HashSet();
        String s = params.getLdapCertificateRevocationListAttributeName();
        HashSet hashset1 = new HashSet();
        if(x509crlselector.getIssuerNames() != null)
        {
            String s1;
            for(Iterator iterator = x509crlselector.getIssuerNames().iterator(); iterator.hasNext(); hashset1.addAll(search(s, "*" + s1 + "*", as)))
            {
                Object obj = iterator.next();
                s1 = null;
                if(obj instanceof String)
                {
                    String s2 = params.getCertificateRevocationListIssuerAttributeName();
                    s1 = parseDN((String)obj, s2);
                } else
                {
                    String s3 = params.getCertificateRevocationListIssuerAttributeName();
                    s1 = parseDN((new X500Principal((byte[])obj)).getName("RFC1779"), s3);
                }
            }

        } else
        {
            hashset1.addAll(search(s, "*", as));
        }
        hashset1.addAll(search(null, "*", as));
        Iterator iterator1 = hashset1.iterator();
        try
        {
            CertificateFactory certificatefactory = CertificateFactory.getInstance("X.509", "BC");
            do
            {
                if(!iterator1.hasNext())
                    break;
                java.security.cert.CRL crl = certificatefactory.generateCRL(new ByteArrayInputStream((byte[])iterator1.next()));
                if(x509crlselector.match(crl))
                    hashset.add(crl);
            } while(true);
        }
        catch(Exception exception)
        {
            throw new CertStoreException("CRL cannot be constructed from LDAP result " + exception);
        }
        return hashset;
    }

    private Set search(String s, String s1, String as[])
        throws CertStoreException
    {
        String s2 = s + "=" + s1;
        if(s == null)
            s2 = null;
        DirContext dircontext = null;
        HashSet hashset = new HashSet();
        try
        {
            dircontext = connectLDAP();
            SearchControls searchcontrols = new SearchControls();
            searchcontrols.setSearchScope(2);
            searchcontrols.setCountLimit(0L);
            for(int i = 0; i < as.length; i++)
            {
                String as1[] = new String[1];
                as1[0] = as[i];
                searchcontrols.setReturningAttributes(as1);
                String s3 = "(&(" + s2 + ")(" + as1[0] + "=*))";
                if(s2 == null)
                    s3 = "(" + as1[0] + "=*)";
                for(NamingEnumeration namingenumeration = dircontext.search(params.getBaseDN(), s3, searchcontrols); namingenumeration.hasMoreElements();)
                {
                    SearchResult searchresult = (SearchResult)namingenumeration.next();
                    NamingEnumeration namingenumeration1 = ((Attribute)searchresult.getAttributes().getAll().next()).getAll();
                    while(namingenumeration1.hasMore()) 
                    {
                        Object obj = namingenumeration1.next();
                        hashset.add(obj);
                    }
                }

            }

        }
        catch(Exception exception)
        {
            throw new CertStoreException("Error getting results from LDAP directory " + exception);
        }
        finally
        {
            try
            {
                if(null != dircontext)
                    dircontext.close();
            }
            catch(Exception exception2) { }
        }
        return hashset;
    }

    private X509LDAPCertStoreParameters params;
    private static String LDAP_PROVIDER = "com.sun.jndi.ldap.LdapCtxFactory";
    private static String REFERRALS_IGNORE = "ignore";
    private static final String SEARCH_SECURITY_LEVEL = "none";
    private static final String URL_CONTEXT_PREFIX = "com.sun.jndi.url";

}
