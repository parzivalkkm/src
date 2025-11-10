// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiDexContainer.java

package org.jf.dexlib2.iface;

import java.io.IOException;
import java.util.List;

// Referenced classes of package org.jf.dexlib2.iface:
//            DexFile

public interface MultiDexContainer
{
    public static interface DexEntry
    {

        public abstract String getEntryName();

        public abstract DexFile getDexFile();

        public abstract MultiDexContainer getContainer();
    }


    public abstract List getDexEntryNames()
        throws IOException;

    public abstract DexEntry getEntry(String s)
        throws IOException;
}
