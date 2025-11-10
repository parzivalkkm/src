// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableDexFile.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Set;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.DexFile;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable:
//            ImmutableClassDef

public class ImmutableDexFile
    implements DexFile
{

    public ImmutableDexFile(Opcodes opcodes, Collection classes)
    {
        this.classes = ImmutableClassDef.immutableSetOf(classes);
        this.opcodes = opcodes;
    }

    public ImmutableDexFile(Opcodes opcodes, ImmutableSet classes)
    {
        this.classes = ImmutableUtils.nullToEmptySet(classes);
        this.opcodes = opcodes;
    }

    public static ImmutableDexFile of(DexFile dexFile)
    {
        if(dexFile instanceof ImmutableDexFile)
            return (ImmutableDexFile)dexFile;
        else
            return new ImmutableDexFile(dexFile.getOpcodes(), dexFile.getClasses());
    }

    public ImmutableSet getClasses()
    {
        return classes;
    }

    public Opcodes getOpcodes()
    {
        return opcodes;
    }

    public volatile Set getClasses()
    {
        return getClasses();
    }

    protected final ImmutableSet classes;
    private final Opcodes opcodes;
}
