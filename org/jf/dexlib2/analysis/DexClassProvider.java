// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexClassProvider.java

package org.jf.dexlib2.analysis;

import com.google.common.collect.Maps;
import java.util.*;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.iface.DexFile;

// Referenced classes of package org.jf.dexlib2.analysis:
//            ClassProvider

public class DexClassProvider
    implements ClassProvider
{

    public DexClassProvider(DexFile dexFile)
    {
        classMap = Maps.newHashMap();
        this.dexFile = dexFile;
        ClassDef classDef;
        for(Iterator iterator = dexFile.getClasses().iterator(); iterator.hasNext(); classMap.put(classDef.getType(), classDef))
            classDef = (ClassDef)iterator.next();

    }

    public ClassDef getClassDef(String type)
    {
        return (ClassDef)classMap.get(type);
    }

    private final DexFile dexFile;
    private Map classMap;
}
