// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.cert.*;
import java.util.*;
import org.bouncycastle.util.Selector;

// Referenced classes of package org.bouncycastle.x509:
//            ExtendedPKIXParameters, X509CertStoreSelector

public class ExtendedPKIXBuilderParameters extends ExtendedPKIXParameters
{

    public Set getExcludedCerts()
    {
        return Collections.unmodifiableSet(excludedCerts);
    }

    public void setExcludedCerts(Set set)
    {
        if(set == null)
            set = Collections.EMPTY_SET;
        else
            excludedCerts = new HashSet(set);
    }

    public ExtendedPKIXBuilderParameters(Set set, Selector selector)
        throws InvalidAlgorithmParameterException
    {
        super(set);
        maxPathLength = 5;
        excludedCerts = Collections.EMPTY_SET;
        setTargetConstraints(selector);
    }

    public void setMaxPathLength(int i)
    {
        if(i < -1)
        {
            throw new InvalidParameterException("The maximum path length parameter can not be less than -1.");
        } else
        {
            maxPathLength = i;
            return;
        }
    }

    public int getMaxPathLength()
    {
        return maxPathLength;
    }

    protected void setParams(PKIXParameters pkixparameters)
    {
        super.setParams(pkixparameters);
        if(pkixparameters instanceof ExtendedPKIXBuilderParameters)
        {
            ExtendedPKIXBuilderParameters extendedpkixbuilderparameters = (ExtendedPKIXBuilderParameters)pkixparameters;
            maxPathLength = extendedpkixbuilderparameters.maxPathLength;
            excludedCerts = new HashSet(extendedpkixbuilderparameters.excludedCerts);
        }
        if(pkixparameters instanceof PKIXBuilderParameters)
        {
            PKIXBuilderParameters pkixbuilderparameters = (PKIXBuilderParameters)pkixparameters;
            maxPathLength = pkixbuilderparameters.getMaxPathLength();
        }
    }

    public Object clone()
    {
        ExtendedPKIXBuilderParameters extendedpkixbuilderparameters = null;
        try
        {
            extendedpkixbuilderparameters = new ExtendedPKIXBuilderParameters(getTrustAnchors(), getTargetConstraints());
        }
        catch(Exception exception)
        {
            throw new RuntimeException(exception.getMessage());
        }
        extendedpkixbuilderparameters.setParams(this);
        return extendedpkixbuilderparameters;
    }

    public static ExtendedPKIXParameters getInstance(PKIXParameters pkixparameters)
    {
        ExtendedPKIXBuilderParameters extendedpkixbuilderparameters;
        try
        {
            extendedpkixbuilderparameters = new ExtendedPKIXBuilderParameters(pkixparameters.getTrustAnchors(), X509CertStoreSelector.getInstance((X509CertSelector)pkixparameters.getTargetCertConstraints()));
        }
        catch(Exception exception)
        {
            throw new RuntimeException(exception.getMessage());
        }
        extendedpkixbuilderparameters.setParams(pkixparameters);
        return extendedpkixbuilderparameters;
    }

    private int maxPathLength;
    private Set excludedCerts;
}
