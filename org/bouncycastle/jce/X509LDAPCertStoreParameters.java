// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.security.cert.CertStoreParameters;
import java.security.cert.LDAPCertStoreParameters;
import org.bouncycastle.x509.X509StoreParameters;

public class X509LDAPCertStoreParameters
    implements X509StoreParameters, CertStoreParameters
{
    public static class Builder
    {

        public Builder setUserCertificateAttribute(String s)
        {
            userCertificateAttribute = s;
            return this;
        }

        public Builder setCACertificateAttribute(String s)
        {
            cACertificateAttribute = s;
            return this;
        }

        public Builder setCrossCertificateAttribute(String s)
        {
            crossCertificateAttribute = s;
            return this;
        }

        public Builder setCertificateRevocationListAttribute(String s)
        {
            certificateRevocationListAttribute = s;
            return this;
        }

        public Builder setDeltaRevocationListAttribute(String s)
        {
            deltaRevocationListAttribute = s;
            return this;
        }

        public Builder setAuthorityRevocationListAttribute(String s)
        {
            authorityRevocationListAttribute = s;
            return this;
        }

        public Builder setAttributeCertificateAttributeAttribute(String s)
        {
            attributeCertificateAttributeAttribute = s;
            return this;
        }

        public Builder setAACertificateAttribute(String s)
        {
            aACertificateAttribute = s;
            return this;
        }

        public Builder setAttributeDescriptorCertificateAttribute(String s)
        {
            attributeDescriptorCertificateAttribute = s;
            return this;
        }

        public Builder setAttributeCertificateRevocationListAttribute(String s)
        {
            attributeCertificateRevocationListAttribute = s;
            return this;
        }

        public Builder setAttributeAuthorityRevocationListAttribute(String s)
        {
            attributeAuthorityRevocationListAttribute = s;
            return this;
        }

        public Builder setLdapUserCertificateAttributeName(String s)
        {
            ldapUserCertificateAttributeName = s;
            return this;
        }

        public Builder setLdapCACertificateAttributeName(String s)
        {
            ldapCACertificateAttributeName = s;
            return this;
        }

        public Builder setLdapCrossCertificateAttributeName(String s)
        {
            ldapCrossCertificateAttributeName = s;
            return this;
        }

        public Builder setLdapCertificateRevocationListAttributeName(String s)
        {
            ldapCertificateRevocationListAttributeName = s;
            return this;
        }

        public Builder setLdapDeltaRevocationListAttributeName(String s)
        {
            ldapDeltaRevocationListAttributeName = s;
            return this;
        }

        public Builder setLdapAuthorityRevocationListAttributeName(String s)
        {
            ldapAuthorityRevocationListAttributeName = s;
            return this;
        }

        public Builder setLdapAttributeCertificateAttributeAttributeName(String s)
        {
            ldapAttributeCertificateAttributeAttributeName = s;
            return this;
        }

        public Builder setLdapAACertificateAttributeName(String s)
        {
            ldapAACertificateAttributeName = s;
            return this;
        }

        public Builder setLdapAttributeDescriptorCertificateAttributeName(String s)
        {
            ldapAttributeDescriptorCertificateAttributeName = s;
            return this;
        }

        public Builder setLdapAttributeCertificateRevocationListAttributeName(String s)
        {
            ldapAttributeCertificateRevocationListAttributeName = s;
            return this;
        }

        public Builder setLdapAttributeAuthorityRevocationListAttributeName(String s)
        {
            ldapAttributeAuthorityRevocationListAttributeName = s;
            return this;
        }

        public Builder setUserCertificateSubjectAttributeName(String s)
        {
            userCertificateSubjectAttributeName = s;
            return this;
        }

        public Builder setCACertificateSubjectAttributeName(String s)
        {
            cACertificateSubjectAttributeName = s;
            return this;
        }

        public Builder setCrossCertificateSubjectAttributeName(String s)
        {
            crossCertificateSubjectAttributeName = s;
            return this;
        }

        public Builder setCertificateRevocationListIssuerAttributeName(String s)
        {
            certificateRevocationListIssuerAttributeName = s;
            return this;
        }

        public Builder setDeltaRevocationListIssuerAttributeName(String s)
        {
            deltaRevocationListIssuerAttributeName = s;
            return this;
        }

        public Builder setAuthorityRevocationListIssuerAttributeName(String s)
        {
            authorityRevocationListIssuerAttributeName = s;
            return this;
        }

        public Builder setAttributeCertificateAttributeSubjectAttributeName(String s)
        {
            attributeCertificateAttributeSubjectAttributeName = s;
            return this;
        }

        public Builder setAACertificateSubjectAttributeName(String s)
        {
            aACertificateSubjectAttributeName = s;
            return this;
        }

        public Builder setAttributeDescriptorCertificateSubjectAttributeName(String s)
        {
            attributeDescriptorCertificateSubjectAttributeName = s;
            return this;
        }

        public Builder setAttributeCertificateRevocationListIssuerAttributeName(String s)
        {
            attributeCertificateRevocationListIssuerAttributeName = s;
            return this;
        }

        public Builder setAttributeAuthorityRevocationListIssuerAttributeName(String s)
        {
            attributeAuthorityRevocationListIssuerAttributeName = s;
            return this;
        }

        public Builder setSearchForSerialNumberIn(String s)
        {
            searchForSerialNumberIn = s;
            return this;
        }

        public X509LDAPCertStoreParameters build()
        {
            if(ldapUserCertificateAttributeName == null || ldapCACertificateAttributeName == null || ldapCrossCertificateAttributeName == null || ldapCertificateRevocationListAttributeName == null || ldapDeltaRevocationListAttributeName == null || ldapAuthorityRevocationListAttributeName == null || ldapAttributeCertificateAttributeAttributeName == null || ldapAACertificateAttributeName == null || ldapAttributeDescriptorCertificateAttributeName == null || ldapAttributeCertificateRevocationListAttributeName == null || ldapAttributeAuthorityRevocationListAttributeName == null || userCertificateSubjectAttributeName == null || cACertificateSubjectAttributeName == null || crossCertificateSubjectAttributeName == null || certificateRevocationListIssuerAttributeName == null || deltaRevocationListIssuerAttributeName == null || authorityRevocationListIssuerAttributeName == null || attributeCertificateAttributeSubjectAttributeName == null || aACertificateSubjectAttributeName == null || attributeDescriptorCertificateSubjectAttributeName == null || attributeCertificateRevocationListIssuerAttributeName == null || attributeAuthorityRevocationListIssuerAttributeName == null)
                throw new IllegalArgumentException("Necessary parameters not specified.");
            else
                return new X509LDAPCertStoreParameters(this);
        }

        private String ldapURL;
        private String baseDN;
        private String userCertificateAttribute;
        private String cACertificateAttribute;
        private String crossCertificateAttribute;
        private String certificateRevocationListAttribute;
        private String deltaRevocationListAttribute;
        private String authorityRevocationListAttribute;
        private String attributeCertificateAttributeAttribute;
        private String aACertificateAttribute;
        private String attributeDescriptorCertificateAttribute;
        private String attributeCertificateRevocationListAttribute;
        private String attributeAuthorityRevocationListAttribute;
        private String ldapUserCertificateAttributeName;
        private String ldapCACertificateAttributeName;
        private String ldapCrossCertificateAttributeName;
        private String ldapCertificateRevocationListAttributeName;
        private String ldapDeltaRevocationListAttributeName;
        private String ldapAuthorityRevocationListAttributeName;
        private String ldapAttributeCertificateAttributeAttributeName;
        private String ldapAACertificateAttributeName;
        private String ldapAttributeDescriptorCertificateAttributeName;
        private String ldapAttributeCertificateRevocationListAttributeName;
        private String ldapAttributeAuthorityRevocationListAttributeName;
        private String userCertificateSubjectAttributeName;
        private String cACertificateSubjectAttributeName;
        private String crossCertificateSubjectAttributeName;
        private String certificateRevocationListIssuerAttributeName;
        private String deltaRevocationListIssuerAttributeName;
        private String authorityRevocationListIssuerAttributeName;
        private String attributeCertificateAttributeSubjectAttributeName;
        private String aACertificateSubjectAttributeName;
        private String attributeDescriptorCertificateSubjectAttributeName;
        private String attributeCertificateRevocationListIssuerAttributeName;
        private String attributeAuthorityRevocationListIssuerAttributeName;
        private String searchForSerialNumberIn;





































        public Builder()
        {
            this("ldap://localhost:389", "");
        }

        public Builder(String s, String s1)
        {
            ldapURL = s;
            if(s1 == null)
                baseDN = "";
            else
                baseDN = s1;
            userCertificateAttribute = "userCertificate";
            cACertificateAttribute = "cACertificate";
            crossCertificateAttribute = "crossCertificatePair";
            certificateRevocationListAttribute = "certificateRevocationList";
            deltaRevocationListAttribute = "deltaRevocationList";
            authorityRevocationListAttribute = "authorityRevocationList";
            attributeCertificateAttributeAttribute = "attributeCertificateAttribute";
            aACertificateAttribute = "aACertificate";
            attributeDescriptorCertificateAttribute = "attributeDescriptorCertificate";
            attributeCertificateRevocationListAttribute = "attributeCertificateRevocationList";
            attributeAuthorityRevocationListAttribute = "attributeAuthorityRevocationList";
            ldapUserCertificateAttributeName = "cn";
            ldapCACertificateAttributeName = "cn ou o";
            ldapCrossCertificateAttributeName = "cn ou o";
            ldapCertificateRevocationListAttributeName = "cn ou o";
            ldapDeltaRevocationListAttributeName = "cn ou o";
            ldapAuthorityRevocationListAttributeName = "cn ou o";
            ldapAttributeCertificateAttributeAttributeName = "cn";
            ldapAACertificateAttributeName = "cn o ou";
            ldapAttributeDescriptorCertificateAttributeName = "cn o ou";
            ldapAttributeCertificateRevocationListAttributeName = "cn o ou";
            ldapAttributeAuthorityRevocationListAttributeName = "cn o ou";
            userCertificateSubjectAttributeName = "cn";
            cACertificateSubjectAttributeName = "o ou";
            crossCertificateSubjectAttributeName = "o ou";
            certificateRevocationListIssuerAttributeName = "o ou";
            deltaRevocationListIssuerAttributeName = "o ou";
            authorityRevocationListIssuerAttributeName = "o ou";
            attributeCertificateAttributeSubjectAttributeName = "cn";
            aACertificateSubjectAttributeName = "o ou";
            attributeDescriptorCertificateSubjectAttributeName = "o ou";
            attributeCertificateRevocationListIssuerAttributeName = "o ou";
            attributeAuthorityRevocationListIssuerAttributeName = "o ou";
            searchForSerialNumberIn = "uid serialNumber cn";
        }
    }


    private X509LDAPCertStoreParameters(Builder builder)
    {
        ldapURL = builder.ldapURL;
        baseDN = builder.baseDN;
        userCertificateAttribute = builder.userCertificateAttribute;
        cACertificateAttribute = builder.cACertificateAttribute;
        crossCertificateAttribute = builder.crossCertificateAttribute;
        certificateRevocationListAttribute = builder.certificateRevocationListAttribute;
        deltaRevocationListAttribute = builder.deltaRevocationListAttribute;
        authorityRevocationListAttribute = builder.authorityRevocationListAttribute;
        attributeCertificateAttributeAttribute = builder.attributeCertificateAttributeAttribute;
        aACertificateAttribute = builder.aACertificateAttribute;
        attributeDescriptorCertificateAttribute = builder.attributeDescriptorCertificateAttribute;
        attributeCertificateRevocationListAttribute = builder.attributeCertificateRevocationListAttribute;
        attributeAuthorityRevocationListAttribute = builder.attributeAuthorityRevocationListAttribute;
        ldapUserCertificateAttributeName = builder.ldapUserCertificateAttributeName;
        ldapCACertificateAttributeName = builder.ldapCACertificateAttributeName;
        ldapCrossCertificateAttributeName = builder.ldapCrossCertificateAttributeName;
        ldapCertificateRevocationListAttributeName = builder.ldapCertificateRevocationListAttributeName;
        ldapDeltaRevocationListAttributeName = builder.ldapDeltaRevocationListAttributeName;
        ldapAuthorityRevocationListAttributeName = builder.ldapAuthorityRevocationListAttributeName;
        ldapAttributeCertificateAttributeAttributeName = builder.ldapAttributeCertificateAttributeAttributeName;
        ldapAACertificateAttributeName = builder.ldapAACertificateAttributeName;
        ldapAttributeDescriptorCertificateAttributeName = builder.ldapAttributeDescriptorCertificateAttributeName;
        ldapAttributeCertificateRevocationListAttributeName = builder.ldapAttributeCertificateRevocationListAttributeName;
        ldapAttributeAuthorityRevocationListAttributeName = builder.ldapAttributeAuthorityRevocationListAttributeName;
        userCertificateSubjectAttributeName = builder.userCertificateSubjectAttributeName;
        cACertificateSubjectAttributeName = builder.cACertificateSubjectAttributeName;
        crossCertificateSubjectAttributeName = builder.crossCertificateSubjectAttributeName;
        certificateRevocationListIssuerAttributeName = builder.certificateRevocationListIssuerAttributeName;
        deltaRevocationListIssuerAttributeName = builder.deltaRevocationListIssuerAttributeName;
        authorityRevocationListIssuerAttributeName = builder.authorityRevocationListIssuerAttributeName;
        attributeCertificateAttributeSubjectAttributeName = builder.attributeCertificateAttributeSubjectAttributeName;
        aACertificateSubjectAttributeName = builder.aACertificateSubjectAttributeName;
        attributeDescriptorCertificateSubjectAttributeName = builder.attributeDescriptorCertificateSubjectAttributeName;
        attributeCertificateRevocationListIssuerAttributeName = builder.attributeCertificateRevocationListIssuerAttributeName;
        attributeAuthorityRevocationListIssuerAttributeName = builder.attributeAuthorityRevocationListIssuerAttributeName;
        searchForSerialNumberIn = builder.searchForSerialNumberIn;
    }

    public Object clone()
    {
        return this;
    }

    public boolean equal(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof X509LDAPCertStoreParameters))
        {
            return false;
        } else
        {
            X509LDAPCertStoreParameters x509ldapcertstoreparameters = (X509LDAPCertStoreParameters)obj;
            return checkField(ldapURL, x509ldapcertstoreparameters.ldapURL) && checkField(baseDN, x509ldapcertstoreparameters.baseDN) && checkField(userCertificateAttribute, x509ldapcertstoreparameters.userCertificateAttribute) && checkField(cACertificateAttribute, x509ldapcertstoreparameters.cACertificateAttribute) && checkField(crossCertificateAttribute, x509ldapcertstoreparameters.crossCertificateAttribute) && checkField(certificateRevocationListAttribute, x509ldapcertstoreparameters.certificateRevocationListAttribute) && checkField(deltaRevocationListAttribute, x509ldapcertstoreparameters.deltaRevocationListAttribute) && checkField(authorityRevocationListAttribute, x509ldapcertstoreparameters.authorityRevocationListAttribute) && checkField(attributeCertificateAttributeAttribute, x509ldapcertstoreparameters.attributeCertificateAttributeAttribute) && checkField(aACertificateAttribute, x509ldapcertstoreparameters.aACertificateAttribute) && checkField(attributeDescriptorCertificateAttribute, x509ldapcertstoreparameters.attributeDescriptorCertificateAttribute) && checkField(attributeCertificateRevocationListAttribute, x509ldapcertstoreparameters.attributeCertificateRevocationListAttribute) && checkField(attributeAuthorityRevocationListAttribute, x509ldapcertstoreparameters.attributeAuthorityRevocationListAttribute) && checkField(ldapUserCertificateAttributeName, x509ldapcertstoreparameters.ldapUserCertificateAttributeName) && checkField(ldapCACertificateAttributeName, x509ldapcertstoreparameters.ldapCACertificateAttributeName) && checkField(ldapCrossCertificateAttributeName, x509ldapcertstoreparameters.ldapCrossCertificateAttributeName) && checkField(ldapCertificateRevocationListAttributeName, x509ldapcertstoreparameters.ldapCertificateRevocationListAttributeName) && checkField(ldapDeltaRevocationListAttributeName, x509ldapcertstoreparameters.ldapDeltaRevocationListAttributeName) && checkField(ldapAuthorityRevocationListAttributeName, x509ldapcertstoreparameters.ldapAuthorityRevocationListAttributeName) && checkField(ldapAttributeCertificateAttributeAttributeName, x509ldapcertstoreparameters.ldapAttributeCertificateAttributeAttributeName) && checkField(ldapAACertificateAttributeName, x509ldapcertstoreparameters.ldapAACertificateAttributeName) && checkField(ldapAttributeDescriptorCertificateAttributeName, x509ldapcertstoreparameters.ldapAttributeDescriptorCertificateAttributeName) && checkField(ldapAttributeCertificateRevocationListAttributeName, x509ldapcertstoreparameters.ldapAttributeCertificateRevocationListAttributeName) && checkField(ldapAttributeAuthorityRevocationListAttributeName, x509ldapcertstoreparameters.ldapAttributeAuthorityRevocationListAttributeName) && checkField(userCertificateSubjectAttributeName, x509ldapcertstoreparameters.userCertificateSubjectAttributeName) && checkField(cACertificateSubjectAttributeName, x509ldapcertstoreparameters.cACertificateSubjectAttributeName) && checkField(crossCertificateSubjectAttributeName, x509ldapcertstoreparameters.crossCertificateSubjectAttributeName) && checkField(certificateRevocationListIssuerAttributeName, x509ldapcertstoreparameters.certificateRevocationListIssuerAttributeName) && checkField(deltaRevocationListIssuerAttributeName, x509ldapcertstoreparameters.deltaRevocationListIssuerAttributeName) && checkField(authorityRevocationListIssuerAttributeName, x509ldapcertstoreparameters.authorityRevocationListIssuerAttributeName) && checkField(attributeCertificateAttributeSubjectAttributeName, x509ldapcertstoreparameters.attributeCertificateAttributeSubjectAttributeName) && checkField(aACertificateSubjectAttributeName, x509ldapcertstoreparameters.aACertificateSubjectAttributeName) && checkField(attributeDescriptorCertificateSubjectAttributeName, x509ldapcertstoreparameters.attributeDescriptorCertificateSubjectAttributeName) && checkField(attributeCertificateRevocationListIssuerAttributeName, x509ldapcertstoreparameters.attributeCertificateRevocationListIssuerAttributeName) && checkField(attributeAuthorityRevocationListIssuerAttributeName, x509ldapcertstoreparameters.attributeAuthorityRevocationListIssuerAttributeName) && checkField(searchForSerialNumberIn, x509ldapcertstoreparameters.searchForSerialNumberIn);
        }
    }

    private boolean checkField(Object obj, Object obj1)
    {
        if(obj == obj1)
            return true;
        if(obj == null)
            return false;
        else
            return obj.equals(obj1);
    }

    public int hashCode()
    {
        int i = 0;
        i = addHashCode(i, userCertificateAttribute);
        i = addHashCode(i, cACertificateAttribute);
        i = addHashCode(i, crossCertificateAttribute);
        i = addHashCode(i, certificateRevocationListAttribute);
        i = addHashCode(i, deltaRevocationListAttribute);
        i = addHashCode(i, authorityRevocationListAttribute);
        i = addHashCode(i, attributeCertificateAttributeAttribute);
        i = addHashCode(i, aACertificateAttribute);
        i = addHashCode(i, attributeDescriptorCertificateAttribute);
        i = addHashCode(i, attributeCertificateRevocationListAttribute);
        i = addHashCode(i, attributeAuthorityRevocationListAttribute);
        i = addHashCode(i, ldapUserCertificateAttributeName);
        i = addHashCode(i, ldapCACertificateAttributeName);
        i = addHashCode(i, ldapCrossCertificateAttributeName);
        i = addHashCode(i, ldapCertificateRevocationListAttributeName);
        i = addHashCode(i, ldapDeltaRevocationListAttributeName);
        i = addHashCode(i, ldapAuthorityRevocationListAttributeName);
        i = addHashCode(i, ldapAttributeCertificateAttributeAttributeName);
        i = addHashCode(i, ldapAACertificateAttributeName);
        i = addHashCode(i, ldapAttributeDescriptorCertificateAttributeName);
        i = addHashCode(i, ldapAttributeCertificateRevocationListAttributeName);
        i = addHashCode(i, ldapAttributeAuthorityRevocationListAttributeName);
        i = addHashCode(i, userCertificateSubjectAttributeName);
        i = addHashCode(i, cACertificateSubjectAttributeName);
        i = addHashCode(i, crossCertificateSubjectAttributeName);
        i = addHashCode(i, certificateRevocationListIssuerAttributeName);
        i = addHashCode(i, deltaRevocationListIssuerAttributeName);
        i = addHashCode(i, authorityRevocationListIssuerAttributeName);
        i = addHashCode(i, attributeCertificateAttributeSubjectAttributeName);
        i = addHashCode(i, aACertificateSubjectAttributeName);
        i = addHashCode(i, attributeDescriptorCertificateSubjectAttributeName);
        i = addHashCode(i, attributeCertificateRevocationListIssuerAttributeName);
        i = addHashCode(i, attributeAuthorityRevocationListIssuerAttributeName);
        i = addHashCode(i, searchForSerialNumberIn);
        return i;
    }

    private int addHashCode(int i, Object obj)
    {
        return i * 29 + (obj != null ? obj.hashCode() : 0);
    }

    public String getAACertificateAttribute()
    {
        return aACertificateAttribute;
    }

    public String getAACertificateSubjectAttributeName()
    {
        return aACertificateSubjectAttributeName;
    }

    public String getAttributeAuthorityRevocationListAttribute()
    {
        return attributeAuthorityRevocationListAttribute;
    }

    public String getAttributeAuthorityRevocationListIssuerAttributeName()
    {
        return attributeAuthorityRevocationListIssuerAttributeName;
    }

    public String getAttributeCertificateAttributeAttribute()
    {
        return attributeCertificateAttributeAttribute;
    }

    public String getAttributeCertificateAttributeSubjectAttributeName()
    {
        return attributeCertificateAttributeSubjectAttributeName;
    }

    public String getAttributeCertificateRevocationListAttribute()
    {
        return attributeCertificateRevocationListAttribute;
    }

    public String getAttributeCertificateRevocationListIssuerAttributeName()
    {
        return attributeCertificateRevocationListIssuerAttributeName;
    }

    public String getAttributeDescriptorCertificateAttribute()
    {
        return attributeDescriptorCertificateAttribute;
    }

    public String getAttributeDescriptorCertificateSubjectAttributeName()
    {
        return attributeDescriptorCertificateSubjectAttributeName;
    }

    public String getAuthorityRevocationListAttribute()
    {
        return authorityRevocationListAttribute;
    }

    public String getAuthorityRevocationListIssuerAttributeName()
    {
        return authorityRevocationListIssuerAttributeName;
    }

    public String getBaseDN()
    {
        return baseDN;
    }

    public String getCACertificateAttribute()
    {
        return cACertificateAttribute;
    }

    public String getCACertificateSubjectAttributeName()
    {
        return cACertificateSubjectAttributeName;
    }

    public String getCertificateRevocationListAttribute()
    {
        return certificateRevocationListAttribute;
    }

    public String getCertificateRevocationListIssuerAttributeName()
    {
        return certificateRevocationListIssuerAttributeName;
    }

    public String getCrossCertificateAttribute()
    {
        return crossCertificateAttribute;
    }

    public String getCrossCertificateSubjectAttributeName()
    {
        return crossCertificateSubjectAttributeName;
    }

    public String getDeltaRevocationListAttribute()
    {
        return deltaRevocationListAttribute;
    }

    public String getDeltaRevocationListIssuerAttributeName()
    {
        return deltaRevocationListIssuerAttributeName;
    }

    public String getLdapAACertificateAttributeName()
    {
        return ldapAACertificateAttributeName;
    }

    public String getLdapAttributeAuthorityRevocationListAttributeName()
    {
        return ldapAttributeAuthorityRevocationListAttributeName;
    }

    public String getLdapAttributeCertificateAttributeAttributeName()
    {
        return ldapAttributeCertificateAttributeAttributeName;
    }

    public String getLdapAttributeCertificateRevocationListAttributeName()
    {
        return ldapAttributeCertificateRevocationListAttributeName;
    }

    public String getLdapAttributeDescriptorCertificateAttributeName()
    {
        return ldapAttributeDescriptorCertificateAttributeName;
    }

    public String getLdapAuthorityRevocationListAttributeName()
    {
        return ldapAuthorityRevocationListAttributeName;
    }

    public String getLdapCACertificateAttributeName()
    {
        return ldapCACertificateAttributeName;
    }

    public String getLdapCertificateRevocationListAttributeName()
    {
        return ldapCertificateRevocationListAttributeName;
    }

    public String getLdapCrossCertificateAttributeName()
    {
        return ldapCrossCertificateAttributeName;
    }

    public String getLdapDeltaRevocationListAttributeName()
    {
        return ldapDeltaRevocationListAttributeName;
    }

    public String getLdapURL()
    {
        return ldapURL;
    }

    public String getLdapUserCertificateAttributeName()
    {
        return ldapUserCertificateAttributeName;
    }

    public String getSearchForSerialNumberIn()
    {
        return searchForSerialNumberIn;
    }

    public String getUserCertificateAttribute()
    {
        return userCertificateAttribute;
    }

    public String getUserCertificateSubjectAttributeName()
    {
        return userCertificateSubjectAttributeName;
    }

    public static X509LDAPCertStoreParameters getInstance(LDAPCertStoreParameters ldapcertstoreparameters)
    {
        String s = "ldap://" + ldapcertstoreparameters.getServerName() + ":" + ldapcertstoreparameters.getPort();
        X509LDAPCertStoreParameters x509ldapcertstoreparameters = (new Builder(s, "")).build();
        return x509ldapcertstoreparameters;
    }


    private String ldapURL;
    private String baseDN;
    private String userCertificateAttribute;
    private String cACertificateAttribute;
    private String crossCertificateAttribute;
    private String certificateRevocationListAttribute;
    private String deltaRevocationListAttribute;
    private String authorityRevocationListAttribute;
    private String attributeCertificateAttributeAttribute;
    private String aACertificateAttribute;
    private String attributeDescriptorCertificateAttribute;
    private String attributeCertificateRevocationListAttribute;
    private String attributeAuthorityRevocationListAttribute;
    private String ldapUserCertificateAttributeName;
    private String ldapCACertificateAttributeName;
    private String ldapCrossCertificateAttributeName;
    private String ldapCertificateRevocationListAttributeName;
    private String ldapDeltaRevocationListAttributeName;
    private String ldapAuthorityRevocationListAttributeName;
    private String ldapAttributeCertificateAttributeAttributeName;
    private String ldapAACertificateAttributeName;
    private String ldapAttributeDescriptorCertificateAttributeName;
    private String ldapAttributeCertificateRevocationListAttributeName;
    private String ldapAttributeAuthorityRevocationListAttributeName;
    private String userCertificateSubjectAttributeName;
    private String cACertificateSubjectAttributeName;
    private String crossCertificateSubjectAttributeName;
    private String certificateRevocationListIssuerAttributeName;
    private String deltaRevocationListIssuerAttributeName;
    private String authorityRevocationListIssuerAttributeName;
    private String attributeCertificateAttributeSubjectAttributeName;
    private String aACertificateSubjectAttributeName;
    private String attributeDescriptorCertificateSubjectAttributeName;
    private String attributeCertificateRevocationListIssuerAttributeName;
    private String attributeAuthorityRevocationListIssuerAttributeName;
    private String searchForSerialNumberIn;
}
