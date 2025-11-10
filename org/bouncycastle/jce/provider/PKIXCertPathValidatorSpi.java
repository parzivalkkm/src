// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            PKIXPolicyNode, PKIXNameConstraints, AnnotatedException, CertPathValidatorUtilities

public class PKIXCertPathValidatorSpi extends CertPathValidatorSpi
{

    public PKIXCertPathValidatorSpi()
    {
    }

    public CertPathValidatorResult engineValidate(CertPath certpath, CertPathParameters certpathparameters)
        throws CertPathValidatorException, InvalidAlgorithmParameterException
    {
        if(!(certpathparameters instanceof PKIXParameters))
            throw new InvalidAlgorithmParameterException("params must be a PKIXParameters instance");
        PKIXParameters pkixparameters = (PKIXParameters)certpathparameters;
        if(pkixparameters.getTrustAnchors() == null)
            throw new InvalidAlgorithmParameterException("trustAnchors is null, this is not allowed for path validation");
        List list = certpath.getCertificates();
        int i = list.size();
        if(list.isEmpty())
            throw new CertPathValidatorException("CertPath is empty", null, certpath, 0);
        Date date = CertPathValidatorUtilities.getValidDate(pkixparameters);
        Set set = pkixparameters.getInitialPolicies();
        TrustAnchor trustanchor = CertPathValidatorUtilities.findTrustAnchor((X509Certificate)list.get(list.size() - 1), certpath, list.size() - 1, pkixparameters.getTrustAnchors());
        if(trustanchor == null)
            throw new CertPathValidatorException("TrustAnchor for CertPath not found.", null, certpath, -1);
        int j = 0;
        ArrayList aarraylist[] = new ArrayList[i + 1];
        for(int l = 0; l < aarraylist.length; l++)
            aarraylist[l] = new ArrayList();

        HashSet hashset = new HashSet();
        hashset.add("2.5.29.32.0");
        PKIXPolicyNode pkixpolicynode = new PKIXPolicyNode(new ArrayList(), 0, hashset, null, new HashSet(), "2.5.29.32.0", false);
        aarraylist[0].add(pkixpolicynode);
        PKIXNameConstraints pkixnameconstraints = new PKIXNameConstraints();
        HashSet hashset1 = null;
        int i1;
        if(pkixparameters.isExplicitPolicyRequired())
            i1 = 0;
        else
            i1 = i + 1;
        int j1;
        if(pkixparameters.isAnyPolicyInhibited())
            j1 = 0;
        else
            j1 = i + 1;
        int k1;
        if(pkixparameters.isPolicyMappingInhibited())
            k1 = 0;
        else
            k1 = i + 1;
        X509Certificate x509certificate = trustanchor.getTrustedCert();
        PublicKey publickey;
        X500Principal x500principal;
        try
        {
            if(x509certificate != null)
            {
                x500principal = CertPathValidatorUtilities.getSubjectPrincipal(x509certificate);
                publickey = x509certificate.getPublicKey();
            } else
            {
                x500principal = new X500Principal(trustanchor.getCAName());
                publickey = trustanchor.getCAPublicKey();
            }
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            throw new CertPathValidatorException("TrustAnchor subjectDN: " + illegalargumentexception.toString());
        }
        AlgorithmIdentifier algorithmidentifier = CertPathValidatorUtilities.getAlgorithmIdentifier(publickey);
        DERObjectIdentifier derobjectidentifier = algorithmidentifier.getObjectId();
        org.bouncycastle.asn1.DEREncodable derencodable = algorithmidentifier.getParameters();
        int l1 = i;
        if(pkixparameters.getTargetCertConstraints() != null && !pkixparameters.getTargetCertConstraints().match((X509Certificate)list.get(0)))
            throw new CertPathValidatorException("target certificate in certpath does not match targetcertconstraints", null, certpath, 0);
        List list1 = pkixparameters.getCertPathCheckers();
        for(Iterator iterator = list1.iterator(); iterator.hasNext(); ((PKIXCertPathChecker)iterator.next()).init(false));
        X509Certificate x509certificate1 = null;
        j = list.size() - 1;
label0:
        do
        {
label1:
            {
                if(j < 0)
                    break label0;
                try
                {
                    int k;
                    ASN1Sequence asn1sequence;
label2:
                    {
label3:
                        {
                            k = i - j;
                            x509certificate1 = (X509Certificate)list.get(j);
                            try
                            {
                                x509certificate1.verify(publickey, "BC");
                            }
                            catch(GeneralSecurityException generalsecurityexception)
                            {
                                throw new CertPathValidatorException("Could not validate certificate signature.", generalsecurityexception, certpath, j);
                            }
                            try
                            {
                                x509certificate1.checkValidity(date);
                            }
                            catch(CertificateExpiredException certificateexpiredexception)
                            {
                                throw new CertPathValidatorException("Could not validate certificate: " + certificateexpiredexception.getMessage(), certificateexpiredexception, certpath, j);
                            }
                            catch(CertificateNotYetValidException certificatenotyetvalidexception)
                            {
                                throw new CertPathValidatorException("Could not validate certificate: " + certificatenotyetvalidexception.getMessage(), certificatenotyetvalidexception, certpath, j);
                            }
                            if(pkixparameters.isRevocationEnabled())
                                checkCRLs(pkixparameters, x509certificate1, date, x509certificate, publickey);
                            if(!CertPathValidatorUtilities.getEncodedIssuerPrincipal(x509certificate1).equals(x500principal))
                                throw new CertPathValidatorException("IssuerName(" + CertPathValidatorUtilities.getEncodedIssuerPrincipal(x509certificate1) + ") does not match SubjectName(" + x500principal + ") of signing certificate", null, certpath, j);
                            if(!CertPathValidatorUtilities.isSelfIssued(x509certificate1) || k >= i)
                            {
                                X500Principal x500principal1 = CertPathValidatorUtilities.getSubjectPrincipal(x509certificate1);
                                ASN1InputStream asn1inputstream = new ASN1InputStream(x500principal1.getEncoded());
                                ASN1Sequence asn1sequence2;
                                try
                                {
                                    asn1sequence2 = (ASN1Sequence)asn1inputstream.readObject();
                                }
                                catch(IOException ioexception)
                                {
                                    throw new CertPathValidatorException("exception extracting subject name when checking subtrees");
                                }
                                pkixnameconstraints.checkPermittedDN(asn1sequence2);
                                pkixnameconstraints.checkExcludedDN(asn1sequence2);
                                ASN1Sequence asn1sequence6 = (ASN1Sequence)CertPathValidatorUtilities.getExtensionValue(x509certificate1, SUBJECT_ALTERNATIVE_NAME);
                                if(asn1sequence6 != null)
                                {
                                    for(int l3 = 0; l3 < asn1sequence6.size(); l3++)
                                    {
                                        GeneralName generalname = GeneralName.getInstance(asn1sequence6.getObjectAt(l3));
                                        pkixnameconstraints.checkPermitted(generalname);
                                        pkixnameconstraints.checkExcluded(generalname);
                                    }

                                }
                            }
                            asn1sequence = (ASN1Sequence)CertPathValidatorUtilities.getExtensionValue(x509certificate1, CERTIFICATE_POLICIES);
                            if(asn1sequence == null || pkixpolicynode == null)
                                break label2;
                            Enumeration enumeration = asn1sequence.getObjects();
                            HashSet hashset2 = new HashSet();
                            do
                            {
                                if(!enumeration.hasMoreElements())
                                    break;
                                PolicyInformation policyinformation = PolicyInformation.getInstance(enumeration.nextElement());
                                DERObjectIdentifier derobjectidentifier2 = policyinformation.getPolicyIdentifier();
                                hashset2.add(derobjectidentifier2.getId());
                                if(!"2.5.29.32.0".equals(derobjectidentifier2.getId()))
                                {
                                    Set set3 = CertPathValidatorUtilities.getQualifierSet(policyinformation.getPolicyQualifiers());
                                    boolean flag1 = CertPathValidatorUtilities.processCertD1i(k, aarraylist, derobjectidentifier2, set3);
                                    if(!flag1)
                                        CertPathValidatorUtilities.processCertD1ii(k, aarraylist, derobjectidentifier2, set3);
                                }
                            } while(true);
                            if(hashset1 == null || hashset1.contains("2.5.29.32.0"))
                            {
                                hashset1 = hashset2;
                            } else
                            {
                                Iterator iterator3 = hashset1.iterator();
                                HashSet hashset5 = new HashSet();
                                do
                                {
                                    if(!iterator3.hasNext())
                                        break;
                                    Object obj1 = iterator3.next();
                                    if(hashset2.contains(obj1))
                                        hashset5.add(obj1);
                                } while(true);
                                hashset1 = hashset5;
                            }
                            if(j1 <= 0 && (k >= i || !CertPathValidatorUtilities.isSelfIssued(x509certificate1)))
                                break label3;
                            enumeration = asn1sequence.getObjects();
                            PolicyInformation policyinformation1;
                            do
                            {
                                if(!enumeration.hasMoreElements())
                                    break label3;
                                policyinformation1 = PolicyInformation.getInstance(enumeration.nextElement());
                            } while(!"2.5.29.32.0".equals(policyinformation1.getPolicyIdentifier().getId()));
                            Set set2 = CertPathValidatorUtilities.getQualifierSet(policyinformation1.getPolicyQualifiers());
                            ArrayList arraylist3 = aarraylist[k - 1];
label4:
                            for(int l5 = 0; l5 < arraylist3.size(); l5++)
                            {
                                PKIXPolicyNode pkixpolicynode7 = (PKIXPolicyNode)arraylist3.get(l5);
                                Iterator iterator10 = pkixpolicynode7.getExpectedPolicies().iterator();
                                do
                                {
                                    if(!iterator10.hasNext())
                                        continue label4;
                                    Object obj2 = iterator10.next();
                                    String s5;
                                    if(obj2 instanceof String)
                                    {
                                        s5 = (String)obj2;
                                    } else
                                    {
                                        if(!(obj2 instanceof DERObjectIdentifier))
                                            continue;
                                        s5 = ((DERObjectIdentifier)obj2).getId();
                                    }
                                    boolean flag3 = false;
                                    Iterator iterator12 = pkixpolicynode7.getChildren();
                                    do
                                    {
                                        if(!iterator12.hasNext())
                                            break;
                                        PKIXPolicyNode pkixpolicynode16 = (PKIXPolicyNode)iterator12.next();
                                        if(s5.equals(pkixpolicynode16.getValidPolicy()))
                                            flag3 = true;
                                    } while(true);
                                    if(!flag3)
                                    {
                                        HashSet hashset9 = new HashSet();
                                        hashset9.add(s5);
                                        PKIXPolicyNode pkixpolicynode18 = new PKIXPolicyNode(new ArrayList(), k, hashset9, pkixpolicynode7, set2, s5, false);
                                        pkixpolicynode7.addChild(pkixpolicynode18);
                                        aarraylist[k].add(pkixpolicynode18);
                                    }
                                } while(true);
                            }

                        }
                        for(int l2 = k - 1; l2 >= 0; l2--)
                        {
                            ArrayList arraylist = aarraylist[l2];
                            for(int k4 = 0; k4 < arraylist.size(); k4++)
                            {
                                PKIXPolicyNode pkixpolicynode4 = (PKIXPolicyNode)arraylist.get(k4);
                                if(pkixpolicynode4.hasChildren())
                                    continue;
                                pkixpolicynode = CertPathValidatorUtilities.removePolicyNode(pkixpolicynode, aarraylist, pkixpolicynode4);
                                if(pkixpolicynode == null)
                                    break;
                            }

                        }

                        Set set1 = x509certificate1.getCriticalExtensionOIDs();
                        if(set1 != null)
                        {
                            boolean flag = set1.contains(CERTIFICATE_POLICIES);
                            ArrayList arraylist4 = aarraylist[k];
                            for(int i6 = 0; i6 < arraylist4.size(); i6++)
                            {
                                PKIXPolicyNode pkixpolicynode8 = (PKIXPolicyNode)arraylist4.get(i6);
                                pkixpolicynode8.setCritical(flag);
                            }

                        }
                    }
                    if(asn1sequence == null)
                        pkixpolicynode = null;
                    if(i1 <= 0 && pkixpolicynode == null)
                        throw new CertPathValidatorException("No valid policy tree found when one expected.");
                    if(k != i)
                    {
                        if(x509certificate1 != null && x509certificate1.getVersion() == 1)
                            throw new CertPathValidatorException("Version 1 certs can't be used as CA ones");
                        DERObject derobject = CertPathValidatorUtilities.getExtensionValue(x509certificate1, POLICY_MAPPINGS);
                        if(derobject != null)
                        {
                            ASN1Sequence asn1sequence3 = (ASN1Sequence)derobject;
                            for(int i3 = 0; i3 < asn1sequence3.size(); i3++)
                            {
                                ASN1Sequence asn1sequence8 = (ASN1Sequence)asn1sequence3.getObjectAt(i3);
                                DERObjectIdentifier derobjectidentifier3 = (DERObjectIdentifier)asn1sequence8.getObjectAt(0);
                                DERObjectIdentifier derobjectidentifier4 = (DERObjectIdentifier)asn1sequence8.getObjectAt(1);
                                if("2.5.29.32.0".equals(derobjectidentifier3.getId()))
                                    throw new CertPathValidatorException("IssuerDomainPolicy is anyPolicy");
                                if("2.5.29.32.0".equals(derobjectidentifier4.getId()))
                                    throw new CertPathValidatorException("SubjectDomainPolicy is anyPolicy");
                            }

                        }
                        if(derobject != null)
                        {
                            ASN1Sequence asn1sequence4 = (ASN1Sequence)derobject;
                            HashMap hashmap = new HashMap();
                            HashSet hashset6 = new HashSet();
                            for(int l4 = 0; l4 < asn1sequence4.size(); l4++)
                            {
                                ASN1Sequence asn1sequence11 = (ASN1Sequence)asn1sequence4.getObjectAt(l4);
                                String s3 = ((DERObjectIdentifier)asn1sequence11.getObjectAt(0)).getId();
                                String s4 = ((DERObjectIdentifier)asn1sequence11.getObjectAt(1)).getId();
                                if(!hashmap.containsKey(s3))
                                {
                                    HashSet hashset8 = new HashSet();
                                    hashset8.add(s4);
                                    hashmap.put(s3, hashset8);
                                    hashset6.add(s3);
                                } else
                                {
                                    Set set4 = (Set)hashmap.get(s3);
                                    set4.add(s4);
                                }
                            }

                            Iterator iterator6 = hashset6.iterator();
label5:
                            do
                            {
                                String s2;
                                do
                                {
                                    if(!iterator6.hasNext())
                                        break label5;
                                    s2 = (String)iterator6.next();
                                    if(k1 <= 0)
                                        continue;
                                    boolean flag2 = false;
                                    Iterator iterator11 = aarraylist[k].iterator();
                                    do
                                    {
                                        if(!iterator11.hasNext())
                                            break;
                                        PKIXPolicyNode pkixpolicynode13 = (PKIXPolicyNode)iterator11.next();
                                        if(!pkixpolicynode13.getValidPolicy().equals(s2))
                                            continue;
                                        flag2 = true;
                                        pkixpolicynode13.expectedPolicies = (Set)hashmap.get(s2);
                                        break;
                                    } while(true);
                                    if(flag2)
                                        continue label5;
                                    iterator11 = aarraylist[k].iterator();
                                    PKIXPolicyNode pkixpolicynode14;
                                    do
                                    {
                                        if(!iterator11.hasNext())
                                            continue label5;
                                        pkixpolicynode14 = (PKIXPolicyNode)iterator11.next();
                                    } while(!"2.5.29.32.0".equals(pkixpolicynode14.getValidPolicy()));
                                    Set set5 = null;
                                    ASN1Sequence asn1sequence12 = (ASN1Sequence)CertPathValidatorUtilities.getExtensionValue(x509certificate1, CERTIFICATE_POLICIES);
                                    Enumeration enumeration5 = asn1sequence12.getObjects();
                                    do
                                    {
                                        if(!enumeration5.hasMoreElements())
                                            break;
                                        PolicyInformation policyinformation2 = PolicyInformation.getInstance(enumeration5.nextElement());
                                        if(!"2.5.29.32.0".equals(policyinformation2.getPolicyIdentifier().getId()))
                                            continue;
                                        set5 = CertPathValidatorUtilities.getQualifierSet(policyinformation2.getPolicyQualifiers());
                                        break;
                                    } while(true);
                                    boolean flag4 = false;
                                    if(x509certificate1.getCriticalExtensionOIDs() != null)
                                        flag4 = x509certificate1.getCriticalExtensionOIDs().contains(CERTIFICATE_POLICIES);
                                    PKIXPolicyNode pkixpolicynode19 = (PKIXPolicyNode)pkixpolicynode14.getParent();
                                    if("2.5.29.32.0".equals(pkixpolicynode19.getValidPolicy()))
                                    {
                                        PKIXPolicyNode pkixpolicynode20 = new PKIXPolicyNode(new ArrayList(), k, (Set)hashmap.get(s2), pkixpolicynode19, set5, s2, flag4);
                                        pkixpolicynode19.addChild(pkixpolicynode20);
                                        aarraylist[k].add(pkixpolicynode20);
                                    }
                                    continue label5;
                                } while(k1 > 0);
                                Iterator iterator7 = aarraylist[k].iterator();
                                while(iterator7.hasNext()) 
                                {
                                    PKIXPolicyNode pkixpolicynode11 = (PKIXPolicyNode)iterator7.next();
                                    if(pkixpolicynode11.getValidPolicy().equals(s2))
                                    {
                                        PKIXPolicyNode pkixpolicynode15 = (PKIXPolicyNode)pkixpolicynode11.getParent();
                                        pkixpolicynode15.removeChild(pkixpolicynode11);
                                        iterator7.remove();
                                        int i7 = k - 1;
                                        while(i7 >= 0) 
                                        {
                                            ArrayList arraylist7 = aarraylist[i7];
                                            for(int j7 = 0; j7 < arraylist7.size(); j7++)
                                            {
                                                PKIXPolicyNode pkixpolicynode17 = (PKIXPolicyNode)arraylist7.get(j7);
                                                if(pkixpolicynode17.hasChildren())
                                                    continue;
                                                pkixpolicynode = CertPathValidatorUtilities.removePolicyNode(pkixpolicynode, aarraylist, pkixpolicynode17);
                                                if(pkixpolicynode == null)
                                                    break;
                                            }

                                            i7--;
                                        }
                                    }
                                }
                            } while(true);
                        }
                        ASN1Sequence asn1sequence5 = (ASN1Sequence)CertPathValidatorUtilities.getExtensionValue(x509certificate1, NAME_CONSTRAINTS);
                        if(asn1sequence5 != null)
                        {
                            NameConstraints nameconstraints = new NameConstraints(asn1sequence5);
                            ASN1Sequence asn1sequence9 = nameconstraints.getPermittedSubtrees();
                            if(asn1sequence9 != null)
                            {
                                GeneralSubtree generalsubtree;
                                for(Enumeration enumeration3 = asn1sequence9.getObjects(); enumeration3.hasMoreElements(); pkixnameconstraints.intersectPermittedSubtree(generalsubtree))
                                    generalsubtree = GeneralSubtree.getInstance(enumeration3.nextElement());

                            }
                            ASN1Sequence asn1sequence10 = nameconstraints.getExcludedSubtrees();
                            if(asn1sequence10 != null)
                            {
                                GeneralSubtree generalsubtree1;
                                for(Enumeration enumeration4 = asn1sequence10.getObjects(); enumeration4.hasMoreElements(); pkixnameconstraints.addExcludedSubtree(generalsubtree1))
                                    generalsubtree1 = GeneralSubtree.getInstance(enumeration4.nextElement());

                            }
                        }
                        if(!CertPathValidatorUtilities.isSelfIssued(x509certificate1))
                        {
                            if(i1 != 0)
                                i1--;
                            if(k1 != 0)
                                k1--;
                            if(j1 != 0)
                                j1--;
                        }
                        ASN1Sequence asn1sequence7 = (ASN1Sequence)CertPathValidatorUtilities.getExtensionValue(x509certificate1, POLICY_CONSTRAINTS);
                        if(asn1sequence7 != null)
                        {
                            Enumeration enumeration2 = asn1sequence7.getObjects();
                            do
                            {
                                if(!enumeration2.hasMoreElements())
                                    break;
                                ASN1TaggedObject asn1taggedobject1 = (ASN1TaggedObject)enumeration2.nextElement();
                                switch(asn1taggedobject1.getTagNo())
                                {
                                case 0: // '\0'
                                    int i2 = DERInteger.getInstance(asn1taggedobject1).getValue().intValue();
                                    if(i2 < i1)
                                        i1 = i2;
                                    break;

                                case 1: // '\001'
                                    int j2 = DERInteger.getInstance(asn1taggedobject1).getValue().intValue();
                                    if(j2 < k1)
                                        k1 = j2;
                                    break;
                                }
                            } while(true);
                        }
                        DERInteger derinteger = (DERInteger)CertPathValidatorUtilities.getExtensionValue(x509certificate1, INHIBIT_ANY_POLICY);
                        if(derinteger != null)
                        {
                            int i5 = derinteger.getValue().intValue();
                            if(i5 < j1)
                                j1 = i5;
                        }
                        BasicConstraints basicconstraints = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue(x509certificate1, BASIC_CONSTRAINTS));
                        if(basicconstraints != null)
                        {
                            if(!basicconstraints.isCA())
                                throw new CertPathValidatorException("Not a CA certificate");
                        } else
                        {
                            throw new CertPathValidatorException("Intermediate certificate lacks BasicConstraints");
                        }
                        if(!CertPathValidatorUtilities.isSelfIssued(x509certificate1))
                        {
                            if(l1 <= 0)
                                throw new CertPathValidatorException("Max path length not greater than zero");
                            l1--;
                        }
                        if(basicconstraints != null)
                        {
                            BigInteger biginteger = basicconstraints.getPathLenConstraint();
                            if(biginteger != null)
                            {
                                int l6 = biginteger.intValue();
                                if(l6 < l1)
                                    l1 = l6;
                            }
                        }
                        boolean aflag[] = x509certificate1.getKeyUsage();
                        if(aflag != null && !aflag[5])
                            throw new CertPathValidatorException("Issuer certificate keyusage extension is critical an does not permit key signing.\n", null, certpath, j);
                        HashSet hashset7 = new HashSet(x509certificate1.getCriticalExtensionOIDs());
                        hashset7.remove(KEY_USAGE);
                        hashset7.remove(CERTIFICATE_POLICIES);
                        hashset7.remove(POLICY_MAPPINGS);
                        hashset7.remove(INHIBIT_ANY_POLICY);
                        hashset7.remove(ISSUING_DISTRIBUTION_POINT);
                        hashset7.remove(DELTA_CRL_INDICATOR);
                        hashset7.remove(POLICY_CONSTRAINTS);
                        hashset7.remove(BASIC_CONSTRAINTS);
                        hashset7.remove(SUBJECT_ALTERNATIVE_NAME);
                        hashset7.remove(NAME_CONSTRAINTS);
                        for(Iterator iterator1 = list1.iterator(); iterator1.hasNext();)
                            try
                            {
                                ((PKIXCertPathChecker)iterator1.next()).check(x509certificate1, hashset7);
                            }
                            catch(CertPathValidatorException certpathvalidatorexception1)
                            {
                                throw new CertPathValidatorException(certpathvalidatorexception1.getMessage(), certpathvalidatorexception1.getCause(), certpath, j);
                            }

                        if(!hashset7.isEmpty())
                            throw new CertPathValidatorException("Certificate has unsupported critical extension", null, certpath, j);
                    }
                    x509certificate = x509certificate1;
                    publickey = CertPathValidatorUtilities.getNextWorkingKey(x509certificate, list, j);
                    try
                    {
                        x500principal = CertPathValidatorUtilities.getSubjectPrincipal(x509certificate);
                    }
                    catch(IllegalArgumentException illegalargumentexception1)
                    {
                        throw new CertPathValidatorException(x509certificate.getSubjectDN().getName() + " :" + illegalargumentexception1.toString());
                    }
                    AlgorithmIdentifier algorithmidentifier1 = CertPathValidatorUtilities.getAlgorithmIdentifier(publickey);
                    DERObjectIdentifier derobjectidentifier1 = algorithmidentifier1.getObjectId();
                    org.bouncycastle.asn1.DEREncodable derencodable1 = algorithmidentifier1.getParameters();
                    break label1;
                }
                catch(AnnotatedException annotatedexception)
                {
                    throw new CertPathValidatorException(annotatedexception.getMessage(), annotatedexception.getUnderlyingException(), certpath, j);
                }
            }
            j--;
        } while(true);
        if(!CertPathValidatorUtilities.isSelfIssued(x509certificate1) && i1 != 0)
            i1--;
        try
        {
            ASN1Sequence asn1sequence1 = (ASN1Sequence)CertPathValidatorUtilities.getExtensionValue(x509certificate1, POLICY_CONSTRAINTS);
            if(asn1sequence1 != null)
            {
                Enumeration enumeration1 = asn1sequence1.getObjects();
                do
                {
                    if(!enumeration1.hasMoreElements())
                        break;
                    ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)enumeration1.nextElement();
                    switch(asn1taggedobject.getTagNo())
                    {
                    case 0: // '\0'
                        int k2 = DERInteger.getInstance(asn1taggedobject).getValue().intValue();
                        if(k2 == 0)
                            i1 = 0;
                        break;
                    }
                } while(true);
            }
        }
        catch(AnnotatedException annotatedexception1)
        {
            throw new CertPathValidatorException(annotatedexception1.getMessage(), annotatedexception1.getUnderlyingException(), certpath, j);
        }
        Object obj = x509certificate1.getCriticalExtensionOIDs();
        if(obj != null)
        {
            obj = new HashSet(((Collection) (obj)));
            ((Set) (obj)).remove(KEY_USAGE);
            ((Set) (obj)).remove(CERTIFICATE_POLICIES);
            ((Set) (obj)).remove(POLICY_MAPPINGS);
            ((Set) (obj)).remove(INHIBIT_ANY_POLICY);
            ((Set) (obj)).remove(ISSUING_DISTRIBUTION_POINT);
            ((Set) (obj)).remove(DELTA_CRL_INDICATOR);
            ((Set) (obj)).remove(POLICY_CONSTRAINTS);
            ((Set) (obj)).remove(BASIC_CONSTRAINTS);
            ((Set) (obj)).remove(SUBJECT_ALTERNATIVE_NAME);
            ((Set) (obj)).remove(NAME_CONSTRAINTS);
        } else
        {
            obj = new HashSet();
        }
        for(Iterator iterator2 = list1.iterator(); iterator2.hasNext();)
            try
            {
                ((PKIXCertPathChecker)iterator2.next()).check(x509certificate1, ((Collection) (obj)));
            }
            catch(CertPathValidatorException certpathvalidatorexception)
            {
                throw new CertPathValidatorException(certpathvalidatorexception.getMessage(), certpathvalidatorexception.getCause(), certpath, j);
            }

        if(!((Set) (obj)).isEmpty())
            throw new CertPathValidatorException("Certificate has unsupported critical extension", null, certpath, j);
        PKIXPolicyNode pkixpolicynode1;
        if(pkixpolicynode == null)
        {
            if(pkixparameters.isExplicitPolicyRequired())
                throw new CertPathValidatorException("Explicit policy requested but none available.");
            pkixpolicynode1 = null;
        } else
        if(CertPathValidatorUtilities.isAnyPolicy(set))
        {
            if(pkixparameters.isExplicitPolicyRequired())
            {
                if(hashset1.isEmpty())
                    throw new CertPathValidatorException("Explicit policy requested but none available.");
                HashSet hashset3 = new HashSet();
                for(int j3 = 0; j3 < aarraylist.length; j3++)
                {
                    ArrayList arraylist1 = aarraylist[j3];
                    for(int j5 = 0; j5 < arraylist1.size(); j5++)
                    {
                        PKIXPolicyNode pkixpolicynode5 = (PKIXPolicyNode)arraylist1.get(j5);
                        if(!"2.5.29.32.0".equals(pkixpolicynode5.getValidPolicy()))
                            continue;
                        for(Iterator iterator8 = pkixpolicynode5.getChildren(); iterator8.hasNext(); hashset3.add(iterator8.next()));
                    }

                }

                for(Iterator iterator4 = hashset3.iterator(); iterator4.hasNext();)
                {
                    PKIXPolicyNode pkixpolicynode2 = (PKIXPolicyNode)iterator4.next();
                    String s = pkixpolicynode2.getValidPolicy();
                    if(hashset1.contains(s));
                }

                if(pkixpolicynode != null)
                {
                    for(int i4 = i - 1; i4 >= 0; i4--)
                    {
                        ArrayList arraylist5 = aarraylist[i4];
                        for(int j6 = 0; j6 < arraylist5.size(); j6++)
                        {
                            PKIXPolicyNode pkixpolicynode9 = (PKIXPolicyNode)arraylist5.get(j6);
                            if(!pkixpolicynode9.hasChildren())
                                pkixpolicynode = CertPathValidatorUtilities.removePolicyNode(pkixpolicynode, aarraylist, pkixpolicynode9);
                        }

                    }

                }
            }
            pkixpolicynode1 = pkixpolicynode;
        } else
        {
            HashSet hashset4 = new HashSet();
            for(int k3 = 0; k3 < aarraylist.length; k3++)
            {
                ArrayList arraylist2 = aarraylist[k3];
label6:
                for(int k5 = 0; k5 < arraylist2.size(); k5++)
                {
                    PKIXPolicyNode pkixpolicynode6 = (PKIXPolicyNode)arraylist2.get(k5);
                    if(!"2.5.29.32.0".equals(pkixpolicynode6.getValidPolicy()))
                        continue;
                    Iterator iterator9 = pkixpolicynode6.getChildren();
                    do
                    {
                        PKIXPolicyNode pkixpolicynode12;
                        do
                        {
                            if(!iterator9.hasNext())
                                continue label6;
                            pkixpolicynode12 = (PKIXPolicyNode)iterator9.next();
                        } while("2.5.29.32.0".equals(pkixpolicynode12.getValidPolicy()));
                        hashset4.add(pkixpolicynode12);
                    } while(true);
                }

            }

            Iterator iterator5 = hashset4.iterator();
            do
            {
                if(!iterator5.hasNext())
                    break;
                PKIXPolicyNode pkixpolicynode3 = (PKIXPolicyNode)iterator5.next();
                String s1 = pkixpolicynode3.getValidPolicy();
                if(!set.contains(s1))
                    pkixpolicynode = CertPathValidatorUtilities.removePolicyNode(pkixpolicynode, aarraylist, pkixpolicynode3);
            } while(true);
            if(pkixpolicynode != null)
            {
                for(int j4 = i - 1; j4 >= 0; j4--)
                {
                    ArrayList arraylist6 = aarraylist[j4];
                    for(int k6 = 0; k6 < arraylist6.size(); k6++)
                    {
                        PKIXPolicyNode pkixpolicynode10 = (PKIXPolicyNode)arraylist6.get(k6);
                        if(!pkixpolicynode10.hasChildren())
                            pkixpolicynode = CertPathValidatorUtilities.removePolicyNode(pkixpolicynode, aarraylist, pkixpolicynode10);
                    }

                }

            }
            pkixpolicynode1 = pkixpolicynode;
        }
        if(i1 > 0 || pkixpolicynode1 != null)
            return new PKIXCertPathValidatorResult(trustanchor, pkixpolicynode1, publickey);
        else
            throw new CertPathValidatorException("Path processing failed on policy.", null, certpath, j);
    }

    private void checkCRLs(PKIXParameters pkixparameters, X509Certificate x509certificate, Date date, X509Certificate x509certificate1, PublicKey publickey)
        throws AnnotatedException
    {
        X509CRLSelector x509crlselector = new X509CRLSelector();
        try
        {
            x509crlselector.addIssuerName(CertPathValidatorUtilities.getEncodedIssuerPrincipal(x509certificate).getEncoded());
        }
        catch(IOException ioexception)
        {
            throw new AnnotatedException("Cannot extract issuer from certificate: " + ioexception, ioexception);
        }
        x509crlselector.setCertificateChecking(x509certificate);
        Iterator iterator = CertPathValidatorUtilities.findCRLs(x509crlselector, pkixparameters.getCertStores()).iterator();
        boolean flag = false;
label0:
        do
        {
            DERObject derobject;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                X509CRL x509crl = (X509CRL)iterator.next();
                if(!x509certificate.getNotAfter().after(x509crl.getThisUpdate()))
                    continue label0;
                if(x509crl.getNextUpdate() == null || date.before(x509crl.getNextUpdate()))
                    flag = true;
                if(x509certificate1 != null)
                {
                    boolean aflag[] = x509certificate1.getKeyUsage();
                    if(aflag != null && (aflag.length < 7 || !aflag[6]))
                        throw new AnnotatedException("Issuer certificate keyusage extension does not permit crl signing.\n" + x509certificate1);
                }
                try
                {
                    x509crl.verify(publickey, "BC");
                }
                catch(Exception exception)
                {
                    throw new AnnotatedException("can't verify CRL: " + exception, exception);
                }
                X509CRLEntry x509crlentry = x509crl.getRevokedCertificate(x509certificate.getSerialNumber());
                if(x509crlentry != null && !date.before(x509crlentry.getRevocationDate()))
                {
                    String s = null;
                    if(x509crlentry.hasExtensions())
                    {
                        DEREnumerated derenumerated = DEREnumerated.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crlentry, X509Extensions.ReasonCode.getId()));
                        if(derenumerated != null)
                            s = crlReasons[derenumerated.getValue().intValue()];
                    }
                    String s1 = "Certificate revocation after " + x509crlentry.getRevocationDate();
                    if(s != null)
                        s1 = s1 + ", reason: " + s;
                    throw new AnnotatedException(s1);
                }
                derobject = CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT);
                DERObject derobject1 = CertPathValidatorUtilities.getExtensionValue(x509crl, DELTA_CRL_INDICATOR);
                if(derobject1 == null)
                    continue;
                X509CRLSelector x509crlselector1 = new X509CRLSelector();
                try
                {
                    x509crlselector1.addIssuerName(CertPathValidatorUtilities.getIssuerPrincipal(x509crl).getEncoded());
                }
                catch(IOException ioexception1)
                {
                    throw new AnnotatedException("can't extract issuer from certificate: " + ioexception1, ioexception1);
                }
                x509crlselector1.setMinCRLNumber(((DERInteger)derobject1).getPositiveValue());
                x509crlselector1.setMaxCRLNumber(((DERInteger)CertPathValidatorUtilities.getExtensionValue(x509crl, CRL_NUMBER)).getPositiveValue().subtract(BigInteger.valueOf(1L)));
                boolean flag1 = false;
                Iterator iterator1 = CertPathValidatorUtilities.findCRLs(x509crlselector1, pkixparameters.getCertStores()).iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    X509CRL x509crl1 = (X509CRL)iterator1.next();
                    DERObject derobject2 = CertPathValidatorUtilities.getExtensionValue(x509crl1, ISSUING_DISTRIBUTION_POINT);
                    if(derobject == null)
                    {
                        if(derobject2 != null)
                            continue;
                        flag1 = true;
                        break;
                    }
                    if(!derobject.equals(derobject2))
                        continue;
                    flag1 = true;
                    break;
                } while(true);
                if(!flag1)
                    throw new AnnotatedException("No base CRL for delta CRL");
            } while(derobject == null);
            IssuingDistributionPoint issuingdistributionpoint = IssuingDistributionPoint.getInstance(derobject);
            BasicConstraints basicconstraints = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue(x509certificate, BASIC_CONSTRAINTS));
            if(issuingdistributionpoint.onlyContainsUserCerts() && basicconstraints != null && basicconstraints.isCA())
                throw new AnnotatedException("CA Cert CRL only contains user certificates");
            if(issuingdistributionpoint.onlyContainsCACerts() && (basicconstraints == null || !basicconstraints.isCA()))
                throw new AnnotatedException("End CRL only contains CA certificates");
            if(issuingdistributionpoint.onlyContainsAttributeCerts())
                throw new AnnotatedException("onlyContainsAttributeCerts boolean is asserted");
        } while(true);
        if(!flag)
            throw new AnnotatedException("no valid CRL found");
        else
            return;
    }

    private static final String CERTIFICATE_POLICIES;
    private static final String POLICY_MAPPINGS;
    private static final String INHIBIT_ANY_POLICY;
    private static final String ISSUING_DISTRIBUTION_POINT;
    private static final String DELTA_CRL_INDICATOR;
    private static final String POLICY_CONSTRAINTS;
    private static final String BASIC_CONSTRAINTS;
    private static final String SUBJECT_ALTERNATIVE_NAME;
    private static final String NAME_CONSTRAINTS;
    private static final String KEY_USAGE;
    private static final String CRL_NUMBER;
    private static final String ANY_POLICY = "2.5.29.32.0";
    private static final int KEY_CERT_SIGN = 5;
    private static final int CRL_SIGN = 6;
    private static final String crlReasons[] = {
        "unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", 
        "aACompromise"
    };

    static 
    {
        CERTIFICATE_POLICIES = X509Extensions.CertificatePolicies.getId();
        POLICY_MAPPINGS = X509Extensions.PolicyMappings.getId();
        INHIBIT_ANY_POLICY = X509Extensions.InhibitAnyPolicy.getId();
        ISSUING_DISTRIBUTION_POINT = X509Extensions.IssuingDistributionPoint.getId();
        DELTA_CRL_INDICATOR = X509Extensions.DeltaCRLIndicator.getId();
        POLICY_CONSTRAINTS = X509Extensions.PolicyConstraints.getId();
        BASIC_CONSTRAINTS = X509Extensions.BasicConstraints.getId();
        SUBJECT_ALTERNATIVE_NAME = X509Extensions.SubjectAlternativeName.getId();
        NAME_CONSTRAINTS = X509Extensions.NameConstraints.getId();
        KEY_USAGE = X509Extensions.KeyUsage.getId();
        CRL_NUMBER = X509Extensions.CRLNumber.getId();
    }
}
