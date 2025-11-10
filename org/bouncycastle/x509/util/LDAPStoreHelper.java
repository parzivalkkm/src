// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509.util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.Principal;
import java.security.cert.*;
import java.sql.Date;
import java.util.*;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.x509.CertificatePair;
import org.bouncycastle.asn1.x509.X509CertificateStructure;
import org.bouncycastle.jce.X509LDAPCertStoreParameters;
import org.bouncycastle.jce.provider.*;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.StreamParsingException;
import org.bouncycastle.x509.*;

public class LDAPStoreHelper
{

    public LDAPStoreHelper(X509LDAPCertStoreParameters x509ldapcertstoreparameters)
    {
        cacheMap = new HashMap(cacheSize);
        params = x509ldapcertstoreparameters;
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
        int i = s2.toLowerCase().indexOf(s1.toLowerCase() + "=");
        if(i == -1)
            return "";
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

    private Set createCerts(List list, X509CertStoreSelector x509certstoreselector)
        throws StoreException
    {
        HashSet hashset = new HashSet();
        Iterator iterator = list.iterator();
        X509CertParser x509certparser = new X509CertParser();
        do
        {
            if(!iterator.hasNext())
                break;
            try
            {
                x509certparser.engineInit(new ByteArrayInputStream((byte[])iterator.next()));
                X509Certificate x509certificate = (X509Certificate)x509certparser.engineRead();
                if(x509certstoreselector.match(x509certificate))
                    hashset.add(x509certificate);
            }
            catch(Exception exception) { }
        } while(true);
        return hashset;
    }

    private List certSubjectSerialSearch(X509CertStoreSelector x509certstoreselector, String as[], String as1[], String as2[])
        throws StoreException
    {
        ArrayList arraylist = new ArrayList();
        String s = null;
        String s1 = null;
        s = getSubjectAsString(x509certstoreselector);
        if(x509certstoreselector.getSerialNumber() != null)
            s1 = x509certstoreselector.getSerialNumber().toString();
        if(x509certstoreselector.getCertificate() != null)
        {
            s = x509certstoreselector.getCertificate().getSubjectX500Principal().getName("RFC1779");
            s1 = x509certstoreselector.getCertificate().getSerialNumber().toString();
        }
        Object obj = null;
        if(s != null)
        {
            for(int i = 0; i < as2.length; i++)
            {
                String s2 = parseDN(s, as2[i]);
                arraylist.addAll(search(as1, "*" + s2 + "*", as));
            }

        }
        if(s1 != null && params.getSearchForSerialNumberIn() != null)
        {
            String s3 = s1;
            arraylist.addAll(search(splitString(params.getSearchForSerialNumberIn()), s3, as));
        }
        if(s1 == null && s == null)
            arraylist.addAll(search(as1, "*", as));
        return arraylist;
    }

    private List crossCertificatePairSubjectSearch(X509CertPairStoreSelector x509certpairstoreselector, String as[], String as1[], String as2[])
        throws StoreException
    {
        ArrayList arraylist = new ArrayList();
        String s = null;
        if(x509certpairstoreselector.getForwardSelector() != null)
            s = getSubjectAsString(x509certpairstoreselector.getForwardSelector());
        if(x509certpairstoreselector.getCertPair() != null && x509certpairstoreselector.getCertPair().getForward() != null)
            s = x509certpairstoreselector.getCertPair().getForward().getSubjectX500Principal().getName("RFC1779");
        Object obj = null;
        if(s != null)
        {
            for(int i = 0; i < as2.length; i++)
            {
                String s1 = parseDN(s, as2[i]);
                arraylist.addAll(search(as1, "*" + s1 + "*", as));
            }

        }
        if(s == null)
            arraylist.addAll(search(as1, "*", as));
        return arraylist;
    }

    private List attrCertSubjectSerialSearch(X509AttributeCertStoreSelector x509attributecertstoreselector, String as[], String as1[], String as2[])
        throws StoreException
    {
        ArrayList arraylist = new ArrayList();
        String s = null;
        Object obj = null;
        HashSet hashset = new HashSet();
        Principal aprincipal[] = null;
        if(x509attributecertstoreselector.getHolder() != null)
        {
            if(x509attributecertstoreselector.getHolder().getSerialNumber() != null)
                hashset.add(x509attributecertstoreselector.getHolder().getSerialNumber().toString());
            if(x509attributecertstoreselector.getHolder().getEntityNames() != null)
                aprincipal = x509attributecertstoreselector.getHolder().getEntityNames();
        }
        if(x509attributecertstoreselector.getAttributeCert() != null)
        {
            if(x509attributecertstoreselector.getAttributeCert().getHolder().getEntityNames() != null)
                aprincipal = x509attributecertstoreselector.getAttributeCert().getHolder().getEntityNames();
            hashset.add(x509attributecertstoreselector.getAttributeCert().getSerialNumber().toString());
        }
        if(aprincipal != null)
            if(aprincipal[0] instanceof X500Principal)
                s = ((X500Principal)aprincipal[0]).getName("RFC1779");
            else
                s = aprincipal[0].getName();
        if(x509attributecertstoreselector.getSerialNumber() != null)
            hashset.add(x509attributecertstoreselector.getSerialNumber().toString());
        Object obj1 = null;
        if(s != null)
        {
            for(int i = 0; i < as2.length; i++)
            {
                String s2 = parseDN(s, as2[i]);
                arraylist.addAll(search(as1, "*" + s2 + "*", as));
            }

        }
        if(hashset.size() > 0 && params.getSearchForSerialNumberIn() != null)
        {
            String s1;
            for(Iterator iterator = hashset.iterator(); iterator.hasNext(); arraylist.addAll(search(splitString(params.getSearchForSerialNumberIn()), s1, as)))
                s1 = (String)iterator.next();

        }
        if(hashset.size() == 0 && s == null)
            arraylist.addAll(search(as1, "*", as));
        return arraylist;
    }

    private List cRLIssuerSearch(X509CRLStoreSelector x509crlstoreselector, String as[], String as1[], String as2[])
        throws StoreException
    {
        ArrayList arraylist = new ArrayList();
        String s = null;
        HashSet hashset = new HashSet();
        if(x509crlstoreselector.getIssuers() != null)
            hashset.addAll(x509crlstoreselector.getIssuers());
        if(x509crlstoreselector.getCertificateChecking() != null)
            hashset.add(getCertificateIssuer(x509crlstoreselector.getCertificateChecking()));
        if(x509crlstoreselector.getAttrCertificateChecking() != null)
        {
            Principal aprincipal[] = x509crlstoreselector.getAttrCertificateChecking().getIssuer().getPrincipals();
            for(int i = 0; i < aprincipal.length; i++)
                if(aprincipal[i] instanceof X500Principal)
                    hashset.add(aprincipal[i]);

        }
        for(Iterator iterator = hashset.iterator(); iterator.hasNext();)
        {
            s = ((X500Principal)iterator.next()).getName("RFC1779");
            Object obj = null;
            int j = 0;
            while(j < as2.length) 
            {
                String s1 = parseDN(s, as2[j]);
                arraylist.addAll(search(as1, "*" + s1 + "*", as));
                j++;
            }
        }

        if(s == null)
            arraylist.addAll(search(as1, "*", as));
        return arraylist;
    }

    private List search(String as[], String s, String as1[])
        throws StoreException
    {
        String s1 = null;
        if(as == null)
        {
            s1 = null;
        } else
        {
            s1 = "";
            if(s.equals("**"))
                s = "*";
            for(int i = 0; i < as.length; i++)
                s1 = s1 + "(" + as[i] + "=" + s + ")";

            s1 = "(|" + s1 + ")";
        }
        String s2 = "";
        for(int j = 0; j < as1.length; j++)
            s2 = s2 + "(" + as1[j] + "=*)";

        s2 = "(|" + s2 + ")";
        String s3 = "(&" + s1 + "" + s2 + ")";
        if(s1 == null)
            s3 = s2;
        Object obj = getFromCache(s3);
        if(obj != null)
            return ((List) (obj));
        DirContext dircontext = null;
        obj = new ArrayList();
        try
        {
            dircontext = connectLDAP();
            SearchControls searchcontrols = new SearchControls();
            searchcontrols.setSearchScope(2);
            searchcontrols.setCountLimit(0L);
            searchcontrols.setReturningAttributes(as1);
            for(NamingEnumeration namingenumeration = dircontext.search(params.getBaseDN(), s3, searchcontrols); namingenumeration.hasMoreElements();)
            {
                SearchResult searchresult = (SearchResult)namingenumeration.next();
                NamingEnumeration namingenumeration1 = ((Attribute)searchresult.getAttributes().getAll().next()).getAll();
                while(namingenumeration1.hasMore()) 
                    ((List) (obj)).add(namingenumeration1.next());
            }

            addToCache(s3, ((List) (obj)));
        }
        catch(NamingException namingexception) { }
        finally
        {
            try
            {
                if(null != dircontext)
                    dircontext.close();
            }
            catch(Exception exception1) { }
        }
        return ((List) (obj));
    }

    private Set createCRLs(List list, X509CRLStoreSelector x509crlstoreselector)
        throws StoreException
    {
        HashSet hashset = new HashSet();
        X509CRLParser x509crlparser = new X509CRLParser();
        Iterator iterator = list.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            try
            {
                x509crlparser.engineInit(new ByteArrayInputStream((byte[])iterator.next()));
                X509CRL x509crl = (X509CRL)x509crlparser.engineRead();
                if(x509crlstoreselector.match(x509crl))
                    hashset.add(x509crl);
            }
            catch(StreamParsingException streamparsingexception) { }
        } while(true);
        return hashset;
    }

    private Set createCrossCertificatePairs(List list, X509CertPairStoreSelector x509certpairstoreselector)
        throws StoreException
    {
        HashSet hashset = new HashSet();
        for(int i = 0; i < list.size(); i++)
            try
            {
                X509CertificatePair x509certificatepair;
                try
                {
                    X509CertPairParser x509certpairparser = new X509CertPairParser();
                    x509certpairparser.engineInit(new ByteArrayInputStream((byte[])list.get(i)));
                    x509certificatepair = (X509CertificatePair)x509certpairparser.engineRead();
                }
                catch(StreamParsingException streamparsingexception)
                {
                    byte abyte0[] = (byte[])list.get(i);
                    byte abyte1[] = (byte[])list.get(i + 1);
                    x509certificatepair = new X509CertificatePair(new CertificatePair(X509CertificateStructure.getInstance((new ASN1InputStream(abyte0)).readObject()), X509CertificateStructure.getInstance((new ASN1InputStream(abyte1)).readObject())));
                    i++;
                }
                if(x509certpairstoreselector.match(x509certificatepair))
                    hashset.add(x509certificatepair);
            }
            catch(CertificateParsingException certificateparsingexception) { }
            catch(IOException ioexception) { }

        return hashset;
    }

    private Set createAttributeCertificates(List list, X509AttributeCertStoreSelector x509attributecertstoreselector)
        throws StoreException
    {
        HashSet hashset = new HashSet();
        Iterator iterator = list.iterator();
        X509AttrCertParser x509attrcertparser = new X509AttrCertParser();
        do
        {
            if(!iterator.hasNext())
                break;
            try
            {
                x509attrcertparser.engineInit(new ByteArrayInputStream((byte[])iterator.next()));
                X509AttributeCertificate x509attributecertificate = (X509AttributeCertificate)x509attrcertparser.engineRead();
                if(x509attributecertstoreselector.match(x509attributecertificate))
                    hashset.add(x509attributecertificate);
            }
            catch(StreamParsingException streamparsingexception) { }
        } while(true);
        return hashset;
    }

    public Collection getAuthorityRevocationLists(X509CRLStoreSelector x509crlstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getAuthorityRevocationListAttribute());
        String as1[] = splitString(params.getLdapAuthorityRevocationListAttributeName());
        String as2[] = splitString(params.getAuthorityRevocationListIssuerAttributeName());
        List list = cRLIssuerSearch(x509crlstoreselector, as, as1, as2);
        Set set = createCRLs(list, x509crlstoreselector);
        if(set.size() == 0)
        {
            X509CRLStoreSelector x509crlstoreselector1 = new X509CRLStoreSelector();
            List list1 = cRLIssuerSearch(x509crlstoreselector1, as, as1, as2);
            set.addAll(createCRLs(list1, x509crlstoreselector));
        }
        return set;
    }

    public Collection getAttributeCertificateRevocationLists(X509CRLStoreSelector x509crlstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getAttributeCertificateRevocationListAttribute());
        String as1[] = splitString(params.getLdapAttributeCertificateRevocationListAttributeName());
        String as2[] = splitString(params.getAttributeCertificateRevocationListIssuerAttributeName());
        List list = cRLIssuerSearch(x509crlstoreselector, as, as1, as2);
        Set set = createCRLs(list, x509crlstoreselector);
        if(set.size() == 0)
        {
            X509CRLStoreSelector x509crlstoreselector1 = new X509CRLStoreSelector();
            List list1 = cRLIssuerSearch(x509crlstoreselector1, as, as1, as2);
            set.addAll(createCRLs(list1, x509crlstoreselector));
        }
        return set;
    }

    public Collection getAttributeAuthorityRevocationLists(X509CRLStoreSelector x509crlstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getAttributeAuthorityRevocationListAttribute());
        String as1[] = splitString(params.getLdapAttributeAuthorityRevocationListAttributeName());
        String as2[] = splitString(params.getAttributeAuthorityRevocationListIssuerAttributeName());
        List list = cRLIssuerSearch(x509crlstoreselector, as, as1, as2);
        Set set = createCRLs(list, x509crlstoreselector);
        if(set.size() == 0)
        {
            X509CRLStoreSelector x509crlstoreselector1 = new X509CRLStoreSelector();
            List list1 = cRLIssuerSearch(x509crlstoreselector1, as, as1, as2);
            set.addAll(createCRLs(list1, x509crlstoreselector));
        }
        return set;
    }

    public Collection getCrossCertificatePairs(X509CertPairStoreSelector x509certpairstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getCrossCertificateAttribute());
        String as1[] = splitString(params.getLdapCrossCertificateAttributeName());
        String as2[] = splitString(params.getCrossCertificateSubjectAttributeName());
        List list = crossCertificatePairSubjectSearch(x509certpairstoreselector, as, as1, as2);
        Set set = createCrossCertificatePairs(list, x509certpairstoreselector);
        if(set.size() == 0)
        {
            X509CertStoreSelector x509certstoreselector = new X509CertStoreSelector();
            X509CertPairStoreSelector x509certpairstoreselector1 = new X509CertPairStoreSelector();
            x509certpairstoreselector1.setForwardSelector(x509certstoreselector);
            x509certpairstoreselector1.setReverseSelector(x509certstoreselector);
            List list1 = crossCertificatePairSubjectSearch(x509certpairstoreselector1, as, as1, as2);
            set.addAll(createCrossCertificatePairs(list1, x509certpairstoreselector));
        }
        return set;
    }

    public Collection getUserCertificates(X509CertStoreSelector x509certstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getUserCertificateAttribute());
        String as1[] = splitString(params.getLdapUserCertificateAttributeName());
        String as2[] = splitString(params.getUserCertificateSubjectAttributeName());
        List list = certSubjectSerialSearch(x509certstoreselector, as, as1, as2);
        Set set = createCerts(list, x509certstoreselector);
        if(set.size() == 0)
        {
            X509CertStoreSelector x509certstoreselector1 = new X509CertStoreSelector();
            List list1 = certSubjectSerialSearch(x509certstoreselector1, as, as1, as2);
            set.addAll(createCerts(list1, x509certstoreselector));
        }
        return set;
    }

    public Collection getAACertificates(X509AttributeCertStoreSelector x509attributecertstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getAACertificateAttribute());
        String as1[] = splitString(params.getLdapAACertificateAttributeName());
        String as2[] = splitString(params.getAACertificateSubjectAttributeName());
        List list = attrCertSubjectSerialSearch(x509attributecertstoreselector, as, as1, as2);
        Set set = createAttributeCertificates(list, x509attributecertstoreselector);
        if(set.size() == 0)
        {
            X509AttributeCertStoreSelector x509attributecertstoreselector1 = new X509AttributeCertStoreSelector();
            List list1 = attrCertSubjectSerialSearch(x509attributecertstoreselector1, as, as1, as2);
            set.addAll(createAttributeCertificates(list1, x509attributecertstoreselector));
        }
        return set;
    }

    public Collection getAttributeDescriptorCertificates(X509AttributeCertStoreSelector x509attributecertstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getAttributeDescriptorCertificateAttribute());
        String as1[] = splitString(params.getLdapAttributeDescriptorCertificateAttributeName());
        String as2[] = splitString(params.getAttributeDescriptorCertificateSubjectAttributeName());
        List list = attrCertSubjectSerialSearch(x509attributecertstoreselector, as, as1, as2);
        Set set = createAttributeCertificates(list, x509attributecertstoreselector);
        if(set.size() == 0)
        {
            X509AttributeCertStoreSelector x509attributecertstoreselector1 = new X509AttributeCertStoreSelector();
            List list1 = attrCertSubjectSerialSearch(x509attributecertstoreselector1, as, as1, as2);
            set.addAll(createAttributeCertificates(list1, x509attributecertstoreselector));
        }
        return set;
    }

    public Collection getCACertificates(X509CertStoreSelector x509certstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getCACertificateAttribute());
        String as1[] = splitString(params.getLdapCACertificateAttributeName());
        String as2[] = splitString(params.getCACertificateSubjectAttributeName());
        List list = certSubjectSerialSearch(x509certstoreselector, as, as1, as2);
        Set set = createCerts(list, x509certstoreselector);
        if(set.size() == 0)
        {
            X509CertStoreSelector x509certstoreselector1 = new X509CertStoreSelector();
            List list1 = certSubjectSerialSearch(x509certstoreselector1, as, as1, as2);
            set.addAll(createCerts(list1, x509certstoreselector));
        }
        return set;
    }

    public Collection getDeltaCertificateRevocationLists(X509CRLStoreSelector x509crlstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getDeltaRevocationListAttribute());
        String as1[] = splitString(params.getLdapDeltaRevocationListAttributeName());
        String as2[] = splitString(params.getDeltaRevocationListIssuerAttributeName());
        List list = cRLIssuerSearch(x509crlstoreselector, as, as1, as2);
        Set set = createCRLs(list, x509crlstoreselector);
        if(set.size() == 0)
        {
            X509CRLStoreSelector x509crlstoreselector1 = new X509CRLStoreSelector();
            List list1 = cRLIssuerSearch(x509crlstoreselector1, as, as1, as2);
            set.addAll(createCRLs(list1, x509crlstoreselector));
        }
        return set;
    }

    public Collection getAttributeCertificateAttributes(X509AttributeCertStoreSelector x509attributecertstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getAttributeCertificateAttributeAttribute());
        String as1[] = splitString(params.getLdapAttributeCertificateAttributeAttributeName());
        String as2[] = splitString(params.getAttributeCertificateAttributeSubjectAttributeName());
        List list = attrCertSubjectSerialSearch(x509attributecertstoreselector, as, as1, as2);
        Set set = createAttributeCertificates(list, x509attributecertstoreselector);
        if(set.size() == 0)
        {
            X509AttributeCertStoreSelector x509attributecertstoreselector1 = new X509AttributeCertStoreSelector();
            List list1 = attrCertSubjectSerialSearch(x509attributecertstoreselector1, as, as1, as2);
            set.addAll(createAttributeCertificates(list1, x509attributecertstoreselector));
        }
        return set;
    }

    public Collection getCertificateRevocationLists(X509CRLStoreSelector x509crlstoreselector)
        throws StoreException
    {
        String as[] = splitString(params.getCertificateRevocationListAttribute());
        String as1[] = splitString(params.getLdapCertificateRevocationListAttributeName());
        String as2[] = splitString(params.getCertificateRevocationListIssuerAttributeName());
        List list = cRLIssuerSearch(x509crlstoreselector, as, as1, as2);
        Set set = createCRLs(list, x509crlstoreselector);
        if(set.size() == 0)
        {
            X509CRLStoreSelector x509crlstoreselector1 = new X509CRLStoreSelector();
            List list1 = cRLIssuerSearch(x509crlstoreselector1, as, as1, as2);
            set.addAll(createCRLs(list1, x509crlstoreselector));
        }
        return set;
    }

    private synchronized void addToCache(String s, List list)
    {
        Date date = new Date(System.currentTimeMillis());
        ArrayList arraylist = new ArrayList();
        arraylist.add(date);
        arraylist.add(list);
        if(cacheMap.containsKey(s))
        {
            cacheMap.put(s, arraylist);
        } else
        {
            if(cacheMap.size() >= cacheSize)
            {
                Iterator iterator = cacheMap.entrySet().iterator();
                long l = date.getTime();
                Object obj = null;
                do
                {
                    if(!iterator.hasNext())
                        break;
                    java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                    long l1 = ((Date)((List)entry.getValue()).get(0)).getTime();
                    if(l1 < l)
                    {
                        l = l1;
                        obj = entry.getKey();
                    }
                } while(true);
                cacheMap.remove(obj);
            }
            cacheMap.put(s, arraylist);
        }
    }

    private List getFromCache(String s)
    {
        List list = (List)cacheMap.get(s);
        long l = System.currentTimeMillis();
        if(list != null)
        {
            if(((Date)list.get(0)).getTime() < l - lifeTime)
                return null;
            else
                return (List)list.get(1);
        } else
        {
            return null;
        }
    }

    private String[] splitString(String s)
    {
        return s.split("\\s+");
    }

    private String getSubjectAsString(X509CertStoreSelector x509certstoreselector)
    {
        byte abyte0[] = x509certstoreselector.getSubjectAsBytes();
        IOException ioexception;
        if(abyte0 != null)
            return (new X500Principal(abyte0)).getName("RFC1779");
        else
            return null;
        ioexception;
        throw new StoreException("exception processing name: " + ioexception.getMessage(), ioexception);
    }

    private X500Principal getCertificateIssuer(X509Certificate x509certificate)
    {
        return x509certificate.getIssuerX500Principal();
    }

    private X509LDAPCertStoreParameters params;
    private static String LDAP_PROVIDER = "com.sun.jndi.ldap.LdapCtxFactory";
    private static String REFERRALS_IGNORE = "ignore";
    private static final String SEARCH_SECURITY_LEVEL = "none";
    private static final String URL_CONTEXT_PREFIX = "com.sun.jndi.url";
    private Map cacheMap;
    private static int cacheSize = 32;
    private static long lifeTime = 60000L;

}
