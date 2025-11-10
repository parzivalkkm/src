// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            GeneralName

public class Target extends ASN1Encodable
    implements ASN1Choice
{

    public static Target getInstance(Object obj)
    {
        if(obj instanceof Target)
            return (Target)obj;
        if(obj instanceof ASN1TaggedObject)
            return new Target((ASN1TaggedObject)obj);
        else
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass());
    }

    private Target(ASN1TaggedObject asn1taggedobject)
    {
        switch(asn1taggedobject.getTagNo())
        {
        case 0: // '\0'
            targName = GeneralName.getInstance(asn1taggedobject, true);
            break;

        case 1: // '\001'
            targGroup = GeneralName.getInstance(asn1taggedobject, true);
            break;

        default:
            throw new IllegalArgumentException("unknown tag: " + asn1taggedobject.getTagNo());
        }
    }

    public Target(int i, GeneralName generalname)
    {
        this(((ASN1TaggedObject) (new DERTaggedObject(i, generalname))));
    }

    public GeneralName getTargetGroup()
    {
        return targGroup;
    }

    public GeneralName getTargetName()
    {
        return targName;
    }

    public DERObject toASN1Object()
    {
        if(targName != null)
            return new DERTaggedObject(true, 0, targName);
        else
            return new DERTaggedObject(true, 1, targGroup);
    }

    public static final int targetName = 0;
    public static final int targetGroup = 1;
    private GeneralName targName;
    private GeneralName targGroup;
}
