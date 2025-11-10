// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.util.Vector;

// Referenced classes of package org.bouncycastle.asn1:
//            DEREncodable

public class DEREncodableVector
{

    /**
     * @deprecated Method DEREncodableVector is deprecated
     */

    public DEREncodableVector()
    {
        v = new Vector();
    }

    public void add(DEREncodable derencodable)
    {
        v.addElement(derencodable);
    }

    public DEREncodable get(int i)
    {
        return (DEREncodable)v.elementAt(i);
    }

    public int size()
    {
        return v.size();
    }

    private Vector v;
}
