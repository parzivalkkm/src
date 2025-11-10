// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.cert.*;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.text.ParseException;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.isismtt.ISISMTTObjectIdentifiers;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.X509LDAPCertStoreParameters;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.x509.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            AnnotatedException, PKIXPolicyNode, CertStatus

public class CertPathValidatorUtilities
{

    public CertPathValidatorUtilities()
    {
    }

    protected static final TrustAnchor findTrustAnchor(X509Certificate x509certificate, CertPath certpath, int i, Set set)
        throws CertPathValidatorException
    {
        Iterator iterator = set.iterator();
        TrustAnchor trustanchor = null;
        PublicKey publickey = null;
        Object obj = null;
        X509CertSelector x509certselector = new X509CertSelector();
        try
        {
            x509certselector.setSubject(getEncodedIssuerPrincipal(x509certificate).getEncoded());
        }
        catch(IOException ioexception)
        {
            throw new CertPathValidatorException(ioexception);
        }
        do
        {
            if(!iterator.hasNext() || trustanchor != null)
                break;
            trustanchor = (TrustAnchor)iterator.next();
            if(trustanchor.getTrustedCert() != null)
            {
                if(x509certselector.match(trustanchor.getTrustedCert()))
                    publickey = trustanchor.getTrustedCert().getPublicKey();
                else
                    trustanchor = null;
            } else
            if(trustanchor.getCAName() != null && trustanchor.getCAPublicKey() != null)
                try
                {
                    X500Principal x500principal = getEncodedIssuerPrincipal(x509certificate);
                    X500Principal x500principal1 = new X500Principal(trustanchor.getCAName());
                    if(x500principal.equals(x500principal1))
                        publickey = trustanchor.getCAPublicKey();
                    else
                        trustanchor = null;
                }
                catch(IllegalArgumentException illegalargumentexception)
                {
                    trustanchor = null;
                }
            else
                trustanchor = null;
            if(publickey != null)
                try
                {
                    x509certificate.verify(publickey);
                }
                catch(Exception exception)
                {
                    obj = exception;
                    trustanchor = null;
                }
        } while(true);
        if(trustanchor == null && obj != null)
            throw new CertPathValidatorException("TrustAnchor found but certificate validation failed.", ((Throwable) (obj)), certpath, i);
        else
            return trustanchor;
    }

    protected static X500Principal getEncodedIssuerPrincipal(Object obj)
    {
        if(obj instanceof X509Certificate)
            return ((X509Certificate)obj).getIssuerX500Principal();
        else
            return (X500Principal)((X509AttributeCertificate)obj).getIssuer().getPrincipals()[0];
    }

    protected static Date getValidDate(PKIXParameters pkixparameters)
    {
        Date date = pkixparameters.getDate();
        if(date == null)
            date = new Date();
        return date;
    }

    protected static X500Principal getSubjectPrincipal(X509Certificate x509certificate)
    {
        return x509certificate.getSubjectX500Principal();
    }

    protected static boolean isSelfIssued(X509Certificate x509certificate)
    {
        return x509certificate.getSubjectDN().equals(x509certificate.getIssuerDN());
    }

    protected static DERObject getExtensionValue(X509Extension x509extension, String s)
        throws AnnotatedException
    {
        byte abyte0[] = x509extension.getExtensionValue(s);
        if(abyte0 == null)
            return null;
        else
            return getObject(s, abyte0);
    }

    private static DERObject getObject(String s, byte abyte0[])
        throws AnnotatedException
    {
        ASN1InputStream asn1inputstream;
        asn1inputstream = new ASN1InputStream(abyte0);
        ASN1OctetString asn1octetstring = (ASN1OctetString)asn1inputstream.readObject();
        asn1inputstream = new ASN1InputStream(asn1octetstring.getOctets());
        return asn1inputstream.readObject();
        IOException ioexception;
        ioexception;
        throw new AnnotatedException("exception processing extension " + s, ioexception);
    }

    protected static X500Principal getIssuerPrincipal(X509CRL x509crl)
    {
        return x509crl.getIssuerX500Principal();
    }

    protected static AlgorithmIdentifier getAlgorithmIdentifier(PublicKey publickey)
        throws CertPathValidatorException
    {
        SubjectPublicKeyInfo subjectpublickeyinfo;
        ASN1InputStream asn1inputstream = new ASN1InputStream(publickey.getEncoded());
        subjectpublickeyinfo = SubjectPublicKeyInfo.getInstance(asn1inputstream.readObject());
        return subjectpublickeyinfo.getAlgorithmId();
        IOException ioexception;
        ioexception;
        throw new CertPathValidatorException("exception processing public key");
    }

    protected static final Collection findCRLs(X509CRLSelector x509crlselector, List list)
        throws AnnotatedException
    {
        HashSet hashset = new HashSet();
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            CertStore certstore = (CertStore)iterator.next();
            try
            {
                hashset.addAll(certstore.getCRLs(x509crlselector));
            }
            catch(CertStoreException certstoreexception)
            {
                throw new AnnotatedException("cannot extract crl: " + certstoreexception, certstoreexception);
            }
        }

        return hashset;
    }

    protected static final Collection findCRLs(X509CRLStoreSelector x509crlstoreselector, List list)
        throws AnnotatedException
    {
        HashSet hashset = new HashSet();
        Iterator iterator = list.iterator();
        AnnotatedException annotatedexception = null;
        boolean flag = false;
        while(iterator.hasNext()) 
        {
            X509Store x509store = (X509Store)iterator.next();
            try
            {
                hashset.addAll(x509store.getMatches(x509crlstoreselector));
                flag = true;
            }
            catch(StoreException storeexception)
            {
                annotatedexception = new AnnotatedException("Exception searching in X.509 CRL store.", storeexception);
            }
        }
        if(!flag && annotatedexception != null)
            throw annotatedexception;
        else
            return hashset;
    }

    protected static final Set getQualifierSet(ASN1Sequence asn1sequence)
        throws CertPathValidatorException
    {
        HashSet hashset = new HashSet();
        if(asn1sequence == null)
            return hashset;
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements(); bytearrayoutputstream.reset())
            try
            {
                asn1outputstream.writeObject(enumeration.nextElement());
                hashset.add(new PolicyQualifierInfo(bytearrayoutputstream.toByteArray()));
            }
            catch(IOException ioexception)
            {
                throw new CertPathValidatorException("exception building qualifier set: " + ioexception);
            }

        return hashset;
    }

    protected static PKIXPolicyNode removePolicyNode(PKIXPolicyNode pkixpolicynode, List alist[], PKIXPolicyNode pkixpolicynode1)
    {
        PKIXPolicyNode pkixpolicynode2 = (PKIXPolicyNode)pkixpolicynode1.getParent();
        if(pkixpolicynode == null)
            return null;
        if(pkixpolicynode2 == null)
        {
            for(int i = 0; i < alist.length; i++)
                alist[i] = new ArrayList();

            return null;
        } else
        {
            pkixpolicynode2.removeChild(pkixpolicynode1);
            removePolicyNodeRecurse(alist, pkixpolicynode1);
            return pkixpolicynode;
        }
    }

    private static void removePolicyNodeRecurse(List alist[], PKIXPolicyNode pkixpolicynode)
    {
        alist[pkixpolicynode.getDepth()].remove(pkixpolicynode);
        if(pkixpolicynode.hasChildren())
        {
            PKIXPolicyNode pkixpolicynode1;
            for(Iterator iterator = pkixpolicynode.getChildren(); iterator.hasNext(); removePolicyNodeRecurse(alist, pkixpolicynode1))
                pkixpolicynode1 = (PKIXPolicyNode)iterator.next();

        }
    }

    protected static boolean processCertD1i(int i, List alist[], DERObjectIdentifier derobjectidentifier, Set set)
    {
        List list = alist[i - 1];
        for(int j = 0; j < list.size(); j++)
        {
            PKIXPolicyNode pkixpolicynode = (PKIXPolicyNode)list.get(j);
            Set set1 = pkixpolicynode.getExpectedPolicies();
            if(set1.contains(derobjectidentifier.getId()))
            {
                HashSet hashset = new HashSet();
                hashset.add(derobjectidentifier.getId());
                PKIXPolicyNode pkixpolicynode1 = new PKIXPolicyNode(new ArrayList(), i, hashset, pkixpolicynode, set, derobjectidentifier.getId(), false);
                pkixpolicynode.addChild(pkixpolicynode1);
                alist[i].add(pkixpolicynode1);
                return true;
            }
        }

        return false;
    }

    protected static void processCertD1ii(int i, List alist[], DERObjectIdentifier derobjectidentifier, Set set)
    {
        List list = alist[i - 1];
        for(int j = 0; j < list.size(); j++)
        {
            PKIXPolicyNode pkixpolicynode = (PKIXPolicyNode)list.get(j);
            Set set1 = pkixpolicynode.getExpectedPolicies();
            if("2.5.29.32.0".equals(pkixpolicynode.getValidPolicy()))
            {
                HashSet hashset = new HashSet();
                hashset.add(derobjectidentifier.getId());
                PKIXPolicyNode pkixpolicynode1 = new PKIXPolicyNode(new ArrayList(), i, hashset, pkixpolicynode, set, derobjectidentifier.getId(), false);
                pkixpolicynode.addChild(pkixpolicynode1);
                alist[i].add(pkixpolicynode1);
                return;
            }
        }

    }

    protected static void prepareNextCertB1(int i, List alist[], String s, Map map, X509Certificate x509certificate)
        throws AnnotatedException, CertPathValidatorException
    {
label0:
        {
            boolean flag = false;
            Iterator iterator = alist[i].iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                PKIXPolicyNode pkixpolicynode = (PKIXPolicyNode)iterator.next();
                if(!pkixpolicynode.getValidPolicy().equals(s))
                    continue;
                flag = true;
                pkixpolicynode.expectedPolicies = (Set)map.get(s);
                break;
            } while(true);
            if(flag)
                break label0;
            iterator = alist[i].iterator();
            PKIXPolicyNode pkixpolicynode1;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                pkixpolicynode1 = (PKIXPolicyNode)iterator.next();
            } while(!"2.5.29.32.0".equals(pkixpolicynode1.getValidPolicy()));
            Set set = null;
            ASN1Sequence asn1sequence = (ASN1Sequence)getExtensionValue(x509certificate, CERTIFICATE_POLICIES);
            Enumeration enumeration = asn1sequence.getObjects();
            do
            {
                if(!enumeration.hasMoreElements())
                    break;
                PolicyInformation policyinformation = PolicyInformation.getInstance(enumeration.nextElement());
                if(!"2.5.29.32.0".equals(policyinformation.getPolicyIdentifier().getId()))
                    continue;
                set = getQualifierSet(policyinformation.getPolicyQualifiers());
                break;
            } while(true);
            boolean flag1 = false;
            if(x509certificate.getCriticalExtensionOIDs() != null)
                flag1 = x509certificate.getCriticalExtensionOIDs().contains(CERTIFICATE_POLICIES);
            PKIXPolicyNode pkixpolicynode2 = (PKIXPolicyNode)pkixpolicynode1.getParent();
            if("2.5.29.32.0".equals(pkixpolicynode2.getValidPolicy()))
            {
                PKIXPolicyNode pkixpolicynode3 = new PKIXPolicyNode(new ArrayList(), i, (Set)map.get(s), pkixpolicynode2, set, s, flag1);
                pkixpolicynode2.addChild(pkixpolicynode3);
                alist[i].add(pkixpolicynode3);
            }
        }
    }

    protected static PKIXPolicyNode prepareNextCertB2(int i, List alist[], String s, PKIXPolicyNode pkixpolicynode)
    {
        Iterator iterator = alist[i].iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PKIXPolicyNode pkixpolicynode1 = (PKIXPolicyNode)iterator.next();
            if(pkixpolicynode1.getValidPolicy().equals(s))
            {
                PKIXPolicyNode pkixpolicynode2 = (PKIXPolicyNode)pkixpolicynode1.getParent();
                pkixpolicynode2.removeChild(pkixpolicynode1);
                iterator.remove();
                int j = i - 1;
                while(j >= 0) 
                {
                    List list = alist[j];
                    for(int k = 0; k < list.size(); k++)
                    {
                        PKIXPolicyNode pkixpolicynode3 = (PKIXPolicyNode)list.get(k);
                        if(pkixpolicynode3.hasChildren())
                            continue;
                        pkixpolicynode = removePolicyNode(pkixpolicynode, alist, pkixpolicynode3);
                        if(pkixpolicynode == null)
                            break;
                    }

                    j--;
                }
            }
        } while(true);
        return pkixpolicynode;
    }

    protected static boolean isAnyPolicy(Set set)
    {
        return set == null || set.contains("2.5.29.32.0") || set.isEmpty();
    }

    protected static void addAdditionalStoreFromLocation(String s, ExtendedPKIXParameters extendedpkixparameters)
    {
        if(extendedpkixparameters.isAdditionalLocationsEnabled())
            try
            {
                if(s.startsWith("ldap://"))
                {
                    s = s.substring(7);
                    String s1 = null;
                    String s2 = null;
                    if(s.indexOf("/") != -1)
                    {
                        s1 = s.substring(s.indexOf("/"));
                        s2 = "ldap://" + s.substring(0, s.indexOf("/"));
                    } else
                    {
                        s2 = "ldap://" + s;
                    }
                    X509LDAPCertStoreParameters x509ldapcertstoreparameters = (new org.bouncycastle.jce.X509LDAPCertStoreParameters.Builder(s2, s1)).build();
                    extendedpkixparameters.addAddionalStore(X509Store.getInstance("CERTIFICATE/LDAP", x509ldapcertstoreparameters, "BC"));
                    extendedpkixparameters.addAddionalStore(X509Store.getInstance("CRL/LDAP", x509ldapcertstoreparameters, "BC"));
                    extendedpkixparameters.addAddionalStore(X509Store.getInstance("ATTRIBUTECERTIFICATE/LDAP", x509ldapcertstoreparameters, "BC"));
                    extendedpkixparameters.addAddionalStore(X509Store.getInstance("CERTIFICATEPAIR/LDAP", x509ldapcertstoreparameters, "BC"));
                }
            }
            catch(Exception exception)
            {
                throw new RuntimeException("Exception adding X.509 stores.");
            }
    }

    protected static Collection findCertificates(CertSelector certselector, List list)
        throws AnnotatedException
    {
        HashSet hashset = new HashSet();
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            CertStore certstore = (CertStore)iterator.next();
            try
            {
                hashset.addAll(certstore.getCertificates(certselector));
            }
            catch(CertStoreException certstoreexception)
            {
                throw new AnnotatedException("Problem while picking certificates from certificate store.", certstoreexception);
            }
        }

        return hashset;
    }

    protected static Collection findCertificates(Selector selector, List list)
        throws AnnotatedException
    {
        HashSet hashset = new HashSet();
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            X509Store x509store = (X509Store)iterator.next();
            try
            {
                hashset.addAll(x509store.getMatches(selector));
            }
            catch(StoreException storeexception)
            {
                throw new AnnotatedException("Problem while picking certificates from X.509 store.", storeexception);
            }
        }

        return hashset;
    }

    protected static void addAdditionalStoresFromCRLDistributionPoint(CRLDistPoint crldistpoint, ExtendedPKIXParameters extendedpkixparameters)
        throws AnnotatedException
    {
        if(crldistpoint != null)
        {
            DistributionPoint adistributionpoint[] = null;
            try
            {
                adistributionpoint = crldistpoint.getDistributionPoints();
            }
            catch(Exception exception)
            {
                throw new AnnotatedException("Distribution points could not be read.", exception);
            }
            for(int i = 0; i < adistributionpoint.length; i++)
            {
                DistributionPointName distributionpointname = adistributionpoint[i].getDistributionPoint();
                if(distributionpointname.getType() != 0)
                    continue;
                GeneralName ageneralname[] = GeneralNames.getInstance(distributionpointname.getName()).getNames();
                for(int j = 0; j < ageneralname.length; j++)
                    if(ageneralname[j].getTagNo() == 6)
                    {
                        String s = DERIA5String.getInstance(ageneralname[j].getName()).getString();
                        addAdditionalStoreFromLocation(s, extendedpkixparameters);
                    }

            }

        }
    }

    protected static void getCRLIssuersFromDistributionPoint(DistributionPoint distributionpoint, Collection collection, X509CRLStoreSelector x509crlstoreselector, ExtendedPKIXParameters extendedpkixparameters)
        throws AnnotatedException
    {
        ArrayList arraylist = new ArrayList();
        if(distributionpoint.getCRLIssuer() != null)
        {
            GeneralName ageneralname[] = distributionpoint.getCRLIssuer().getNames();
            for(int i = 0; i < ageneralname.length; i++)
                if(ageneralname[i].getTagNo() == 4)
                    try
                    {
                        arraylist.add(new X500Principal(ageneralname[i].getName().getDERObject().getEncoded()));
                    }
                    catch(IOException ioexception1)
                    {
                        throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", ioexception1);
                    }

        } else
        {
            if(distributionpoint.getDistributionPoint() == null)
                throw new AnnotatedException("CRL issuer is omitted from distribution point but no distributionPoint field present.");
            for(Iterator iterator = collection.iterator(); iterator.hasNext(); arraylist.add((X500Principal)iterator.next()));
        }
        if(distributionpoint.getDistributionPoint() != null && distributionpoint.getDistributionPoint().getType() == 1)
        {
            if(arraylist.size() != 1)
                throw new AnnotatedException("nameRelativeToCRLIssuer field is given but more than one CRL issuer is given.");
            org.bouncycastle.asn1.ASN1Encodable asn1encodable = distributionpoint.getDistributionPoint().getName();
            Iterator iterator2 = arraylist.iterator();
            ArrayList arraylist1 = new ArrayList(arraylist.size());
            ASN1EncodableVector asn1encodablevector;
            for(; iterator2.hasNext(); arraylist1.add(new X500Principal((new DERSequence(asn1encodablevector)).getDEREncoded())))
            {
                Enumeration enumeration = null;
                try
                {
                    enumeration = ASN1Sequence.getInstance((new ASN1InputStream(((X500Principal)iterator2.next()).getEncoded())).readObject()).getObjects();
                }
                catch(IOException ioexception2)
                {
                    throw new AnnotatedException("Cannot decode CRL issuer information.", ioexception2);
                }
                asn1encodablevector = new ASN1EncodableVector();
                for(; enumeration.hasMoreElements(); asn1encodablevector.add((DEREncodable)enumeration.nextElement()));
                asn1encodablevector.add(asn1encodable);
            }

            arraylist.clear();
            arraylist.addAll(arraylist1);
        }
        for(Iterator iterator1 = arraylist.iterator(); iterator1.hasNext();)
            try
            {
                x509crlstoreselector.addIssuerName(((X500Principal)iterator1.next()).getEncoded());
            }
            catch(IOException ioexception)
            {
                throw new AnnotatedException("Cannot decode CRL issuer information.", ioexception);
            }

    }

    protected static void getCertStatus(Date date, X509CRL x509crl, BigInteger biginteger, CertStatus certstatus)
        throws AnnotatedException
    {
        X509CRLEntry x509crlentry = x509crl.getRevokedCertificate(biginteger);
        if(x509crlentry != null)
        {
            DEREnumerated derenumerated = null;
            if(x509crlentry.hasExtensions())
                try
                {
                    derenumerated = DEREnumerated.getInstance(getExtensionValue(x509crlentry, X509Extensions.ReasonCode.getId()));
                }
                catch(Exception exception)
                {
                    new AnnotatedException("Reason code CRL entry extension could not be decoded.", exception);
                }
            if(date.getTime() >= x509crlentry.getRevocationDate().getTime() || derenumerated == null || derenumerated.getValue().intValue() == 0 || derenumerated.getValue().intValue() == 1 || derenumerated.getValue().intValue() == 2 || derenumerated.getValue().intValue() == 8)
            {
                if(derenumerated != null)
                    certstatus.setCertStatus(derenumerated.getValue().intValue());
                else
                    certstatus.setCertStatus(0);
                certstatus.setRevocationDate(x509crlentry.getRevocationDate());
            }
        }
    }

    protected static Set getDeltaCRLs(Date date, ExtendedPKIXParameters extendedpkixparameters, X509CRL x509crl)
        throws AnnotatedException
    {
        HashSet hashset = new HashSet();
        X509CRLStoreSelector x509crlstoreselector = new X509CRLStoreSelector();
        x509crlstoreselector.setDateAndTime(date);
        try
        {
            x509crlstoreselector.addIssuerName(getIssuerPrincipal(x509crl).getEncoded());
        }
        catch(IOException ioexception)
        {
            new AnnotatedException("Cannot extract issuer from CRL.", ioexception);
        }
        BigInteger biginteger;
        try
        {
            biginteger = CRLNumber.getInstance(getExtensionValue(x509crl, CRL_NUMBER)).getPositiveValue();
        }
        catch(Exception exception)
        {
            throw new AnnotatedException("CRL number extension could not be extracted from CRL.", exception);
        }
        byte abyte0[] = null;
        try
        {
            abyte0 = x509crl.getExtensionValue(ISSUING_DISTRIBUTION_POINT);
        }
        catch(Exception exception1)
        {
            throw new AnnotatedException("Issuing distribution point extension value could not be read.", exception1);
        }
        x509crlstoreselector.setIssuingDistributionPoint(abyte0);
        x509crlstoreselector.setIssuingDistributionPointEnabled(true);
        x509crlstoreselector.setMaxBaseCRLNumber(biginteger);
        x509crlstoreselector.setMinCRLNumber(biginteger.add(BigInteger.valueOf(1L)));
        HashSet hashset1 = new HashSet();
        try
        {
            hashset1.addAll(findCRLs(x509crlstoreselector, extendedpkixparameters.getAddionalStores()));
            hashset1.addAll(findCRLs(x509crlstoreselector, extendedpkixparameters.getStores()));
        }
        catch(AnnotatedException annotatedexception)
        {
            throw new AnnotatedException("Could not search for delta CRLs.", annotatedexception);
        }
        if(hashset.isEmpty())
            throw new AnnotatedException("No delta CRLs found.");
        else
            return hashset;
    }

    protected static Set getCompleteCRLs(DistributionPoint distributionpoint, Object obj, Date date, ExtendedPKIXParameters extendedpkixparameters)
        throws AnnotatedException
    {
        X509CRLStoreSelector x509crlstoreselector = new X509CRLStoreSelector();
        try
        {
            HashSet hashset = new HashSet();
            if(obj instanceof X509AttributeCertificate)
                hashset.add(((X509AttributeCertificate)obj).getIssuer().getPrincipals()[0]);
            else
                hashset.add(((X509Certificate)obj).getSubjectX500Principal());
            getCRLIssuersFromDistributionPoint(distributionpoint, hashset, x509crlstoreselector, extendedpkixparameters);
        }
        catch(AnnotatedException annotatedexception)
        {
            new AnnotatedException("Could not get issuer information from distribution point.", annotatedexception);
        }
        if(obj instanceof X509Certificate)
            x509crlstoreselector.setCertificateChecking((X509Certificate)obj);
        else
            x509crlstoreselector.setAttrCertificateChecking((X509AttributeCertificate)obj);
        x509crlstoreselector.setDateAndTime(date);
        x509crlstoreselector.setCompleteCRLEnabled(true);
        HashSet hashset1 = new HashSet();
        try
        {
            hashset1.addAll(findCRLs(x509crlstoreselector, extendedpkixparameters.getStores()));
            hashset1.addAll(findCRLs(x509crlstoreselector, extendedpkixparameters.getAddionalStores()));
        }
        catch(AnnotatedException annotatedexception1)
        {
            throw new AnnotatedException("Could not search for CRLs.", annotatedexception1);
        }
        if(hashset1.isEmpty())
            throw new AnnotatedException("No CRLs found.");
        else
            return hashset1;
    }

    protected static Date getValidCertDateFromValidityModel(ExtendedPKIXParameters extendedpkixparameters, CertPath certpath, int i)
        throws AnnotatedException
    {
        DERGeneralizedTime dergeneralizedtime;
        if(extendedpkixparameters.getValidityModel() != 1)
            break MISSING_BLOCK_LABEL_129;
        if(i <= 0)
            return getValidDate(extendedpkixparameters);
        if(i - 1 != 0)
            break MISSING_BLOCK_LABEL_110;
        dergeneralizedtime = null;
        try
        {
            dergeneralizedtime = DERGeneralizedTime.getInstance(((X509Certificate)certpath.getCertificates().get(i - 1)).getExtensionValue(ISISMTTObjectIdentifiers.id_isismtt_at_dateOfCertGen.getId()));
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            throw new AnnotatedException("Date of cert gen extension could not be read.");
        }
        if(dergeneralizedtime == null)
            break MISSING_BLOCK_LABEL_91;
        return dergeneralizedtime.getDate();
        ParseException parseexception;
        parseexception;
        throw new AnnotatedException("Date from dat of cert gen extension could not be parsed.", parseexception);
        return ((X509Certificate)certpath.getCertificates().get(i - 1)).getNotBefore();
        return ((X509Certificate)certpath.getCertificates().get(i - 1)).getNotBefore();
        return getValidDate(extendedpkixparameters);
    }

    protected static PublicKey getNextWorkingKey(X509Certificate x509certificate, List list, int i)
        throws CertPathValidatorException
    {
        DSAPublicKey dsapublickey;
        int j;
        PublicKey publickey = x509certificate.getPublicKey();
        if(!(publickey instanceof DSAPublicKey))
            return publickey;
        dsapublickey = (DSAPublicKey)publickey;
        if(dsapublickey.getParams() != null)
            return dsapublickey;
        j = i + 1;
_L2:
        DSAPublicKeySpec dsapublickeyspec;
        if(j >= list.size())
            break; /* Loop/switch isn't completed */
        X509Certificate x509certificate1 = (X509Certificate)list.get(j);
        PublicKey publickey1 = x509certificate1.getPublicKey();
        if(!(publickey1 instanceof DSAPublicKey))
            throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
        DSAPublicKey dsapublickey1 = (DSAPublicKey)publickey1;
        if(dsapublickey1.getParams() == null)
            break MISSING_BLOCK_LABEL_179;
        DSAParams dsaparams = dsapublickey1.getParams();
        dsapublickeyspec = new DSAPublicKeySpec(dsapublickey.getY(), dsaparams.getP(), dsaparams.getQ(), dsaparams.getG());
        KeyFactory keyfactory = KeyFactory.getInstance("DSA", "BC");
        return keyfactory.generatePublic(dsapublickeyspec);
        Exception exception;
        exception;
        throw new CertPathValidatorException(exception);
        j++;
        if(true) goto _L2; else goto _L1
_L1:
        throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
    }

    protected static final String CERTIFICATE_POLICIES;
    protected static final String BASIC_CONSTRAINTS;
    protected static final String POLICY_MAPPINGS;
    protected static final String SUBJECT_ALTERNATIVE_NAME;
    protected static final String NAME_CONSTRAINTS;
    protected static final String KEY_USAGE;
    protected static final String INHIBIT_ANY_POLICY;
    protected static final String ISSUING_DISTRIBUTION_POINT;
    protected static final String DELTA_CRL_INDICATOR;
    protected static final String POLICY_CONSTRAINTS;
    protected static final String FRESHEST_CRL;
    protected static final String CRL_DISTRIBUTION_POINTS;
    protected static final String AUTHORITY_KEY_IDENTIFIER;
    protected static final String ANY_POLICY = "2.5.29.32.0";
    protected static final String CRL_NUMBER;
    protected static final int KEY_CERT_SIGN = 5;
    protected static final int CRL_SIGN = 6;
    protected static final String crlReasons[] = {
        "unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", 
        "aACompromise"
    };

    static 
    {
        CERTIFICATE_POLICIES = X509Extensions.CertificatePolicies.getId();
        BASIC_CONSTRAINTS = X509Extensions.BasicConstraints.getId();
        POLICY_MAPPINGS = X509Extensions.PolicyMappings.getId();
        SUBJECT_ALTERNATIVE_NAME = X509Extensions.SubjectAlternativeName.getId();
        NAME_CONSTRAINTS = X509Extensions.NameConstraints.getId();
        KEY_USAGE = X509Extensions.KeyUsage.getId();
        INHIBIT_ANY_POLICY = X509Extensions.InhibitAnyPolicy.getId();
        ISSUING_DISTRIBUTION_POINT = X509Extensions.IssuingDistributionPoint.getId();
        DELTA_CRL_INDICATOR = X509Extensions.DeltaCRLIndicator.getId();
        POLICY_CONSTRAINTS = X509Extensions.PolicyConstraints.getId();
        FRESHEST_CRL = X509Extensions.FreshestCRL.getId();
        CRL_DISTRIBUTION_POINTS = X509Extensions.CRLDistributionPoints.getId();
        AUTHORITY_KEY_IDENTIFIER = X509Extensions.AuthorityKeyIdentifier.getId();
        CRL_NUMBER = X509Extensions.CRLNumber.getId();
    }
}
