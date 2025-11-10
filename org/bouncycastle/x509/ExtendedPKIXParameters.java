// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.*;
import java.util.*;
import org.bouncycastle.jce.X509LDAPCertStoreParameters;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;

// Referenced classes of package org.bouncycastle.x509:
//            X509CollectionStoreParameters, PKIXAttrCertChecker, X509Store, X509CertStoreSelector

public class ExtendedPKIXParameters extends PKIXParameters
{

    public ExtendedPKIXParameters(Set set)
        throws InvalidAlgorithmParameterException
    {
        super(set);
        validityModel = 0;
        stores = new ArrayList();
        additionalStores = new ArrayList();
        trustedACIssuers = new HashSet();
        necessaryACAttributes = new HashSet();
        prohibitedACAttributes = new HashSet();
        attrCertCheckers = new HashSet();
    }

    public static ExtendedPKIXParameters getInstance(PKIXParameters pkixparameters)
    {
        ExtendedPKIXParameters extendedpkixparameters;
        try
        {
            extendedpkixparameters = new ExtendedPKIXParameters(pkixparameters.getTrustAnchors());
        }
        catch(Exception exception)
        {
            throw new RuntimeException(exception.getMessage());
        }
        extendedpkixparameters.setParams(pkixparameters);
        return extendedpkixparameters;
    }

    protected void setParams(PKIXParameters pkixparameters)
    {
        setDate(pkixparameters.getDate());
        setCertPathCheckers(pkixparameters.getCertPathCheckers());
        setCertStores(pkixparameters.getCertStores());
        setAnyPolicyInhibited(pkixparameters.isAnyPolicyInhibited());
        setExplicitPolicyRequired(pkixparameters.isExplicitPolicyRequired());
        setPolicyMappingInhibited(pkixparameters.isPolicyMappingInhibited());
        setRevocationEnabled(pkixparameters.isRevocationEnabled());
        setInitialPolicies(pkixparameters.getInitialPolicies());
        setPolicyQualifiersRejected(pkixparameters.getPolicyQualifiersRejected());
        setSigProvider(pkixparameters.getSigProvider());
        setTargetCertConstraints(pkixparameters.getTargetCertConstraints());
        try
        {
            setTrustAnchors(pkixparameters.getTrustAnchors());
        }
        catch(Exception exception)
        {
            throw new RuntimeException(exception.getMessage());
        }
        if(pkixparameters instanceof ExtendedPKIXParameters)
        {
            ExtendedPKIXParameters extendedpkixparameters = (ExtendedPKIXParameters)pkixparameters;
            validityModel = extendedpkixparameters.validityModel;
            useDeltas = extendedpkixparameters.useDeltas;
            additionalLocationsEnabled = extendedpkixparameters.additionalLocationsEnabled;
            selector = extendedpkixparameters.selector != null ? (Selector)extendedpkixparameters.selector.clone() : null;
            stores = new ArrayList(extendedpkixparameters.stores);
            additionalStores = new ArrayList(extendedpkixparameters.additionalStores);
            trustedACIssuers = new HashSet(extendedpkixparameters.trustedACIssuers);
            prohibitedACAttributes = new HashSet(extendedpkixparameters.prohibitedACAttributes);
            necessaryACAttributes = new HashSet(extendedpkixparameters.necessaryACAttributes);
            attrCertCheckers = new HashSet(extendedpkixparameters.attrCertCheckers);
        }
    }

    public boolean isUseDeltasEnabled()
    {
        return useDeltas;
    }

    public void setUseDeltasEnabled(boolean flag)
    {
        useDeltas = flag;
    }

    public int getValidityModel()
    {
        return validityModel;
    }

    public void addCertStore(CertStore certstore)
    {
        super.addCertStore(certstore);
        if(certstore.getCertStoreParameters() instanceof CollectionCertStoreParameters)
        {
            java.util.Collection collection = ((CollectionCertStoreParameters)certstore.getCertStoreParameters()).getCollection();
            X509CollectionStoreParameters x509collectionstoreparameters = new X509CollectionStoreParameters(collection);
            try
            {
                stores.add(X509Store.getInstance("CERTIFICATE/COLLECTION", x509collectionstoreparameters, "BC"));
                stores.add(X509Store.getInstance("CRL/COLLECTION", x509collectionstoreparameters, "BC"));
            }
            catch(Exception exception1)
            {
                throw new RuntimeException(exception1.getMessage());
            }
        }
        if((certstore.getCertStoreParameters() instanceof LDAPCertStoreParameters) || (certstore.getCertStoreParameters() instanceof X509LDAPCertStoreParameters))
        {
            X509LDAPCertStoreParameters x509ldapcertstoreparameters;
            if(certstore.getCertStoreParameters() instanceof X509LDAPCertStoreParameters)
            {
                x509ldapcertstoreparameters = (X509LDAPCertStoreParameters)certstore.getCertStoreParameters();
            } else
            {
                int i = ((LDAPCertStoreParameters)certstore.getCertStoreParameters()).getPort();
                String s = ((LDAPCertStoreParameters)certstore.getCertStoreParameters()).getServerName();
                x509ldapcertstoreparameters = (new org.bouncycastle.jce.X509LDAPCertStoreParameters.Builder("ldap://" + s + ":" + i, null)).build();
            }
            try
            {
                stores.add(X509Store.getInstance("CERTIFICATE/LDAP", x509ldapcertstoreparameters, "BC"));
                stores.add(X509Store.getInstance("CRL/LDAP", x509ldapcertstoreparameters, "BC"));
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.getMessage());
            }
        }
    }

    public void setCertStores(List list)
    {
        if(list != null)
        {
            for(Iterator iterator = list.iterator(); iterator.hasNext(); addCertStore((CertStore)iterator.next()));
        }
    }

    public void setStores(List list)
    {
        if(list == null)
        {
            stores = new ArrayList();
        } else
        {
            for(Iterator iterator = list.iterator(); iterator.hasNext();)
                if(!(iterator.next() instanceof Store))
                    throw new ClassCastException("All elements of list must be of type org.bouncycastle.util.Store.");

            stores = new ArrayList(list);
        }
    }

    public void addStore(Store store)
    {
        if(stores != null)
            stores.add(store);
    }

    public void addAddionalStore(Store store)
    {
        if(store != null)
            additionalStores.add(store);
    }

    public List getAddionalStores()
    {
        return Collections.unmodifiableList(additionalStores);
    }

    public List getStores()
    {
        return Collections.unmodifiableList(new ArrayList(stores));
    }

    public void setValidityModel(int i)
    {
        validityModel = i;
    }

    public Object clone()
    {
        ExtendedPKIXParameters extendedpkixparameters;
        try
        {
            extendedpkixparameters = new ExtendedPKIXParameters(getTrustAnchors());
        }
        catch(Exception exception)
        {
            throw new RuntimeException(exception.getMessage());
        }
        extendedpkixparameters.setParams(this);
        return extendedpkixparameters;
    }

    public boolean isAdditionalLocationsEnabled()
    {
        return additionalLocationsEnabled;
    }

    public void setAdditionalLocationsEnabled(boolean flag)
    {
        additionalLocationsEnabled = flag;
    }

    public Selector getTargetConstraints()
    {
        if(selector != null)
            return (Selector)selector.clone();
        else
            return null;
    }

    public void setTargetConstraints(Selector selector1)
    {
        if(selector1 != null)
            selector = (Selector)selector1.clone();
        else
            selector = null;
    }

    public void setTargetCertConstraints(CertSelector certselector)
    {
        super.setTargetCertConstraints(certselector);
        if(certselector != null)
            selector = X509CertStoreSelector.getInstance((X509CertSelector)certselector);
        else
            selector = null;
    }

    public Set getTrustedACIssuers()
    {
        return Collections.unmodifiableSet(trustedACIssuers);
    }

    public void setTrustedACIssuers(Set set)
    {
        if(set == null)
        {
            set.clear();
            return;
        }
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
            if(!(iterator.next() instanceof TrustAnchor))
                throw new ClassCastException("All elements of set must be of type " + (java.security.cert.TrustAnchor.class).getName() + ".");

        trustedACIssuers.clear();
        trustedACIssuers.addAll(set);
    }

    public Set getNecessaryACAttributes()
    {
        return Collections.unmodifiableSet(necessaryACAttributes);
    }

    public void setNecessaryACAttributes(Set set)
    {
        if(set == null)
        {
            necessaryACAttributes.clear();
            return;
        }
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
            if(!(iterator.next() instanceof String))
                throw new ClassCastException("All elements of set must be of type String.");

        necessaryACAttributes.clear();
        necessaryACAttributes.addAll(set);
    }

    public Set getProhibitedACAttributes()
    {
        return prohibitedACAttributes;
    }

    public void setProhibitedACAttributes(Set set)
    {
        if(set == null)
        {
            prohibitedACAttributes.clear();
            return;
        }
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
            if(!(iterator.next() instanceof String))
                throw new ClassCastException("All elements of set must be of type String.");

        prohibitedACAttributes.clear();
        prohibitedACAttributes.addAll(set);
    }

    public Set getAttrCertCheckers()
    {
        return Collections.unmodifiableSet(attrCertCheckers);
    }

    public void setAttrCertCheckers(Set set)
    {
        if(set == null)
        {
            attrCertCheckers.clear();
            return;
        }
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
            if(!(iterator.next() instanceof PKIXAttrCertChecker))
                throw new ClassCastException("All elements of set must be of type " + (org.bouncycastle.x509.PKIXAttrCertChecker.class).getName() + ".");

        attrCertCheckers.clear();
        attrCertCheckers.addAll(set);
    }

    private List stores;
    private Selector selector;
    private boolean additionalLocationsEnabled;
    private List additionalStores;
    private Set trustedACIssuers;
    private Set necessaryACAttributes;
    private Set prohibitedACAttributes;
    private Set attrCertCheckers;
    public static final int PKIX_VALIDITY_MODEL = 0;
    public static final int CHAIN_VALIDITY_MODEL = 1;
    private int validityModel;
    private boolean useDeltas;
}
