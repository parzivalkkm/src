// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderCallSitePool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.iface.reference.CallSiteReference;
import org.jf.dexlib2.writer.CallSiteSection;
import org.jf.dexlib2.writer.util.CallSiteUtil;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderCallSiteReference, BuilderEncodedArrayPool, DexBuilder, 
//            BuilderEncodedValues, BuilderMapEntryCollection

public class BuilderCallSitePool extends BaseBuilderPool
    implements CallSiteSection
{

    public BuilderCallSitePool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
    }

    public BuilderCallSiteReference internCallSite(CallSiteReference callSiteReference)
    {
        BuilderCallSiteReference internedCallSite = (BuilderCallSiteReference)internedItems.get(callSiteReference);
        if(internedCallSite != null)
        {
            return internedCallSite;
        } else
        {
            BuilderEncodedValues.BuilderArrayEncodedValue encodedCallSite = ((BuilderEncodedArrayPool)dexBuilder.encodedArraySection).internArrayEncodedValue(CallSiteUtil.getEncodedCallSite(callSiteReference));
            internedCallSite = new BuilderCallSiteReference(callSiteReference.getName(), encodedCallSite);
            BuilderCallSiteReference existing = (BuilderCallSiteReference)internedItems.putIfAbsent(internedCallSite, internedCallSite);
            return existing != null ? existing : internedCallSite;
        }
    }

    public BuilderEncodedValues.BuilderArrayEncodedValue getEncodedCallSite(BuilderCallSiteReference callSiteReference)
    {
        return callSiteReference.encodedCallSite;
    }

    public int getItemIndex(BuilderCallSiteReference builderCallSite)
    {
        return builderCallSite.index;
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderCallSiteReference builderCallSiteReference)
            {
                return builderCallSiteReference.index;
            }

            protected int setValue(BuilderCallSiteReference builderCallSiteReference, int value)
            {
                int prev = builderCallSiteReference.index;
                builderCallSiteReference.index = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderCallSiteReference)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderCallSiteReference)obj);
            }

            final BuilderCallSitePool this$0;

            
            {
                this.this$0 = BuilderCallSitePool.this;
                super(keys);
            }
        }
;
    }

    public int getItemCount()
    {
        return internedItems.size();
    }

    public volatile Object getEncodedCallSite(CallSiteReference callsitereference)
    {
        return getEncodedCallSite((BuilderCallSiteReference)callsitereference);
    }

    public volatile int getItemIndex(Object obj)
    {
        return getItemIndex((BuilderCallSiteReference)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
