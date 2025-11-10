// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallSitePool.java

package org.jf.dexlib2.writer.pool;

import java.util.Map;
import org.jf.dexlib2.iface.reference.CallSiteReference;
import org.jf.dexlib2.iface.value.ArrayEncodedValue;
import org.jf.dexlib2.writer.CallSiteSection;
import org.jf.dexlib2.writer.util.CallSiteUtil;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BaseIndexPool, EncodedArrayPool, DexPool

public class CallSitePool extends BaseIndexPool
    implements CallSiteSection
{

    public CallSitePool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(CallSiteReference callSiteReference)
    {
        Integer prev = (Integer)internedItems.put(callSiteReference, Integer.valueOf(0));
        if(prev == null)
            ((EncodedArrayPool)dexPool.encodedArraySection).intern(getEncodedCallSite(callSiteReference));
    }

    public ArrayEncodedValue getEncodedCallSite(CallSiteReference callSiteReference)
    {
        return CallSiteUtil.getEncodedCallSite(callSiteReference);
    }

    public volatile Object getEncodedCallSite(CallSiteReference callsitereference)
    {
        return getEncodedCallSite(callsitereference);
    }
}
