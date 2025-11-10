// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            Target

public class Targets extends ASN1Encodable
{

    public static Targets getInstance(Object obj)
    {
        if(obj instanceof Targets)
            return (Targets)obj;
        if(obj instanceof ASN1Sequence)
            return new Targets((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass());
    }

    private Targets(ASN1Sequence asn1sequence)
    {
        targets = asn1sequence;
    }

    public Targets(Target atarget[])
    {
        targets = new DERSequence(atarget);
    }

    public Target[] getTargets()
    {
        Target atarget[] = new Target[targets.size()];
        int i = 0;
        for(Enumeration enumeration = targets.getObjects(); enumeration.hasMoreElements();)
            atarget[i++] = Target.getInstance(enumeration.nextElement());

        return atarget;
    }

    public DERObject toASN1Object()
    {
        return targets;
    }

    private ASN1Sequence targets;
}
