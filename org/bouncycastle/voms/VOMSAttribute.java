// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.voms;

import java.util.List;
import java.util.Vector;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.x509.X509Attribute;
import org.bouncycastle.x509.X509AttributeCertificate;

public class VOMSAttribute
{
    public class FQAN
    {

        public String getFQAN()
        {
            if(fqan != null)
            {
                return fqan;
            } else
            {
                fqan = group + "/Role=" + (role == null ? "" : role) + (capability == null ? "" : "/Capability=" + capability);
                return fqan;
            }
        }

        protected void split()
        {
            int i = fqan.length();
            int j = fqan.indexOf("/Role=");
            if(j < 0)
            {
                return;
            } else
            {
                group = fqan.substring(0, j);
                int k = fqan.indexOf("/Capability=", j + 6);
                String s = k >= 0 ? fqan.substring(j + 6, k) : fqan.substring(j + 6);
                role = s.length() != 0 ? s : null;
                s = k >= 0 ? fqan.substring(k + 12) : null;
                capability = s != null && s.length() != 0 ? s : null;
                return;
            }
        }

        public String getGroup()
        {
            if(group == null && fqan != null)
                split();
            return group;
        }

        public String getRole()
        {
            if(group == null && fqan != null)
                split();
            return role;
        }

        public String getCapability()
        {
            if(group == null && fqan != null)
                split();
            return capability;
        }

        public String toString()
        {
            return getFQAN();
        }

        String fqan;
        String group;
        String role;
        String capability;

        public FQAN(String s)
        {
            fqan = s;
        }

        public FQAN(String s, String s1, String s2)
        {
            group = s;
            role = s1;
            capability = s2;
        }
    }


    public VOMSAttribute(X509AttributeCertificate x509attributecertificate)
    {
        myStringList = new Vector();
        myFQANs = new Vector();
        if(x509attributecertificate == null)
            throw new IllegalArgumentException("VOMSAttribute: AttributeCertificate is NULL");
        myAC = x509attributecertificate;
        X509Attribute ax509attribute[] = x509attributecertificate.getAttributes("1.3.6.1.4.1.8005.100.100.4");
        if(ax509attribute == null)
            return;
        try
        {
            for(int i = 0; i != ax509attribute.length; i++)
            {
                IetfAttrSyntax ietfattrsyntax = new IetfAttrSyntax((ASN1Sequence)ax509attribute[i].getValues()[0]);
                String s = ((DERIA5String)GeneralName.getInstance(((ASN1Sequence)ietfattrsyntax.getPolicyAuthority().getDERObject()).getObjectAt(0)).getName()).getString();
                int j = s.indexOf("://");
                if(j < 0 || j == s.length() - 1)
                    throw new IllegalArgumentException("Bad encoding of VOMS policyAuthority : [" + s + "]");
                myVo = s.substring(0, j);
                myHostPort = s.substring(j + 3);
                if(ietfattrsyntax.getValueType() != 1)
                    throw new IllegalArgumentException("VOMS attribute values are not encoded as octet strings, policyAuthority = " + s);
                ASN1OctetString aasn1octetstring[] = (ASN1OctetString[])ietfattrsyntax.getValues();
                for(int k = 0; k != aasn1octetstring.length; k++)
                {
                    String s1 = new String(aasn1octetstring[k].getOctets());
                    FQAN fqan = new FQAN(s1);
                    if(!myStringList.contains(s1) && s1.startsWith("/" + myVo + "/"))
                    {
                        myStringList.add(s1);
                        myFQANs.add(fqan);
                    }
                }

            }

        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            throw illegalargumentexception;
        }
        catch(Exception exception)
        {
            throw new IllegalArgumentException("Badly encoded VOMS extension in AC issued by " + x509attributecertificate.getIssuer());
        }
    }

    public X509AttributeCertificate getAC()
    {
        return myAC;
    }

    public List getFullyQualifiedAttributes()
    {
        return myStringList;
    }

    public List getListOfFQAN()
    {
        return myFQANs;
    }

    public String getHostPort()
    {
        return myHostPort;
    }

    public String getVO()
    {
        return myVo;
    }

    public String toString()
    {
        return "VO      :" + myVo + "\n" + "HostPort:" + myHostPort + "\n" + "FQANs   :" + myFQANs;
    }

    public static final String VOMS_ATTR_OID = "1.3.6.1.4.1.8005.100.100.4";
    private X509AttributeCertificate myAC;
    private String myHostPort;
    private String myVo;
    private Vector myStringList;
    private Vector myFQANs;
}
