// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMultiDexContainer.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.iface.DexFile;
import org.jf.dexlib2.iface.MultiDexContainer;

// Referenced classes of package org.jf.dexlib2.immutable:
//            ImmutableDexFile

public class ImmutableMultiDexContainer
    implements MultiDexContainer
{
    public class ImmutableDexEntry
        implements org.jf.dexlib2.iface.MultiDexContainer.DexEntry
    {

        public String getEntryName()
        {
            return entryName;
        }

        public ImmutableDexFile getDexFile()
        {
            return dexFile;
        }

        public MultiDexContainer getContainer()
        {
            return ImmutableMultiDexContainer.this;
        }

        public volatile DexFile getDexFile()
        {
            return getDexFile();
        }

        private final String entryName;
        private final ImmutableDexFile dexFile;
        final ImmutableMultiDexContainer this$0;

        protected ImmutableDexEntry(String entryName, ImmutableDexFile dexFile)
        {
            this.this$0 = ImmutableMultiDexContainer.this;
            super();
            this.entryName = entryName;
            this.dexFile = dexFile;
        }
    }


    public ImmutableMultiDexContainer(Map entries)
    {
        com.google.common.collect.ImmutableMap.Builder builder = ImmutableMap.builder();
        ImmutableDexEntry dexEntry;
        for(Iterator iterator = entries.entrySet().iterator(); iterator.hasNext(); builder.put(dexEntry.getEntryName(), dexEntry))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            dexEntry = new ImmutableDexEntry((String)entry.getKey(), (ImmutableDexFile)entry.getValue());
        }

        this.entries = builder.build();
    }

    public List getDexEntryNames()
    {
        return ImmutableList.copyOf(entries.keySet());
    }

    public ImmutableDexEntry getEntry(String entryName)
    {
        return (ImmutableDexEntry)entries.get(entryName);
    }

    public volatile org.jf.dexlib2.iface.MultiDexContainer.DexEntry getEntry(String s)
        throws IOException
    {
        return getEntry(s);
    }

    private final ImmutableMap entries;
}
