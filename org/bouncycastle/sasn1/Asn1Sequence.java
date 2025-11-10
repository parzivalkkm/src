// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.sasn1:
//            Asn1Object

/**
 * @deprecated Interface Asn1Sequence is deprecated
 */

public interface Asn1Sequence
{

    public abstract Asn1Object readObject()
        throws IOException;
}
