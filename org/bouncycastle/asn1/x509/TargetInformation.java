// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            Targets, Target

public class TargetInformation extends ASN1Encodable
{

    public static TargetInformation getInstance(Object obj)
    {
        if(obj instanceof TargetInformation)
            return (TargetInformation)obj;
        if(obj instanceof ASN1Sequence)
            return new TargetInformation((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass());
    }

    private TargetInformation(ASN1Sequence asn1sequence)
    {
        targets = asn1sequence;
    }

    public Targets[] getTargetsObjects()
    {
        Targets atargets[] = new Targets[targets.size()];
        int i = 0;
        for(Enumeration enumeration = targets.getObjects(); enumeration.hasMoreElements();)
            atargets[i++] = Targets.getInstance(enumeration.nextElement());

        return atargets;
    }

    public TargetInformation(Targets targets1)
    {
        targets = new DERSequence(targets1);
    }

    public TargetInformation(Target atarget[])
    {
        this(new Targets(atarget));
    }

    public DERObject toASN1Object()
    {
        return targets;
    }

    private ASN1Sequence targets;
}
