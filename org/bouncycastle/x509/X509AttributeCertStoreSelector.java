// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.util.Selector;

// Referenced classes of package org.bouncycastle.x509:
//            X509AttributeCertificate, AttributeCertificateHolder, AttributeCertificateIssuer

public class X509AttributeCertStoreSelector
    implements Selector
{

    public X509AttributeCertStoreSelector()
    {
        targetNames = new HashSet();
        targetGroups = new HashSet();
    }

    public boolean match(Object obj)
    {
        if(!(obj instanceof X509AttributeCertificate))
            return false;
        X509AttributeCertificate x509attributecertificate = (X509AttributeCertificate)obj;
        if(attributeCert != null && !attributeCert.equals(x509attributecertificate))
            return false;
        if(serialNumber != null && !x509attributecertificate.getSerialNumber().equals(serialNumber))
            return false;
        if(holder != null && !x509attributecertificate.getHolder().equals(holder))
            return false;
        if(issuer != null && !x509attributecertificate.getIssuer().equals(issuer))
            return false;
        if(attributeCertificateValid != null)
            try
            {
                x509attributecertificate.checkValidity(attributeCertificateValid);
            }
            catch(CertificateExpiredException certificateexpiredexception)
            {
                return false;
            }
            catch(CertificateNotYetValidException certificatenotyetvalidexception)
            {
                return false;
            }
        if(!targetNames.isEmpty() || !targetGroups.isEmpty())
        {
            byte abyte0[] = x509attributecertificate.getExtensionValue(X509Extensions.TargetInformation.getId());
            if(abyte0 != null)
            {
                TargetInformation targetinformation;
                try
                {
                    targetinformation = TargetInformation.getInstance((new ASN1InputStream(((DEROctetString)DEROctetString.fromByteArray(abyte0)).getOctets())).readObject());
                }
                catch(IOException ioexception)
                {
                    return false;
                }
                catch(IllegalArgumentException illegalargumentexception)
                {
                    return false;
                }
                Targets atargets[] = targetinformation.getTargetsObjects();
                if(!targetNames.isEmpty())
                {
                    boolean flag = false;
label0:
                    for(int i = 0; i < atargets.length; i++)
                    {
                        Targets targets = atargets[i];
                        Target atarget[] = targets.getTargets();
                        int k = 0;
                        do
                        {
                            if(k >= atarget.length)
                                continue label0;
                            if(targetNames.contains(atarget[k].getTargetName()))
                            {
                                flag = true;
                                continue label0;
                            }
                            k++;
                        } while(true);
                    }

                    if(!flag)
                        return false;
                }
                if(!targetGroups.isEmpty())
                {
                    boolean flag1 = false;
label1:
                    for(int j = 0; j < atargets.length; j++)
                    {
                        Targets targets1 = atargets[j];
                        Target atarget1[] = targets1.getTargets();
                        int l = 0;
                        do
                        {
                            if(l >= atarget1.length)
                                continue label1;
                            if(targetGroups.contains(atarget1[l].getTargetGroup()))
                            {
                                flag1 = true;
                                continue label1;
                            }
                            l++;
                        } while(true);
                    }

                    if(!flag1)
                        return false;
                }
            }
        }
        return true;
    }

    public Object clone()
    {
        X509AttributeCertStoreSelector x509attributecertstoreselector = new X509AttributeCertStoreSelector();
        x509attributecertstoreselector.attributeCert = attributeCert;
        x509attributecertstoreselector.attributeCertificateValid = getAttributeCertificateValid();
        x509attributecertstoreselector.holder = holder;
        x509attributecertstoreselector.issuer = issuer;
        x509attributecertstoreselector.serialNumber = serialNumber;
        x509attributecertstoreselector.targetGroups = getTargetGroups();
        x509attributecertstoreselector.targetNames = getTargetNames();
        return x509attributecertstoreselector;
    }

    public X509AttributeCertificate getAttributeCert()
    {
        return attributeCert;
    }

    public void setAttributeCert(X509AttributeCertificate x509attributecertificate)
    {
        attributeCert = x509attributecertificate;
    }

    public Date getAttributeCertificateValid()
    {
        if(attributeCertificateValid != null)
            return new Date(attributeCertificateValid.getTime());
        else
            return null;
    }

    public void setAttributeCertificateValid(Date date)
    {
        if(date != null)
            attributeCertificateValid = new Date(date.getTime());
        else
            attributeCertificateValid = null;
    }

    public AttributeCertificateHolder getHolder()
    {
        return holder;
    }

    public void setHolder(AttributeCertificateHolder attributecertificateholder)
    {
        holder = attributecertificateholder;
    }

    public AttributeCertificateIssuer getIssuer()
    {
        return issuer;
    }

    public void setIssuer(AttributeCertificateIssuer attributecertificateissuer)
    {
        issuer = attributecertificateissuer;
    }

    public BigInteger getSerialNumber()
    {
        return serialNumber;
    }

    public void setSerialNumber(BigInteger biginteger)
    {
        serialNumber = biginteger;
    }

    public void addTargetName(GeneralName generalname)
    {
        targetNames.add(generalname);
    }

    public void addTargetName(byte abyte0[])
        throws IOException
    {
        addTargetName(GeneralName.getInstance(ASN1Object.fromByteArray(abyte0)));
    }

    public void setTargetNames(Collection collection)
        throws IOException
    {
        targetNames = extractGeneralNames(collection);
    }

    public Collection getTargetNames()
    {
        return Collections.unmodifiableCollection(targetNames);
    }

    public void addTargetGroup(GeneralName generalname)
    {
        targetGroups.add(generalname);
    }

    public void addTargetGroup(byte abyte0[])
        throws IOException
    {
        addTargetGroup(GeneralName.getInstance(ASN1Object.fromByteArray(abyte0)));
    }

    public void setTargetGroups(Collection collection)
        throws IOException
    {
        targetGroups = extractGeneralNames(collection);
    }

    public Collection getTargetGroups()
    {
        return Collections.unmodifiableCollection(targetGroups);
    }

    private Set extractGeneralNames(Collection collection)
        throws IOException
    {
        if(collection == null || collection.isEmpty())
            return new HashSet();
        HashSet hashset = new HashSet();
        for(Iterator iterator = collection.iterator(); iterator.hasNext();)
        {
            Object obj = iterator.next();
            if(obj instanceof GeneralName)
                hashset.add(obj);
            else
                hashset.add(GeneralName.getInstance(ASN1Object.fromByteArray((byte[])obj)));
        }

        return hashset;
    }

    private AttributeCertificateHolder holder;
    private AttributeCertificateIssuer issuer;
    private BigInteger serialNumber;
    private Date attributeCertificateValid;
    private X509AttributeCertificate attributeCert;
    private Collection targetNames;
    private Collection targetGroups;
}
