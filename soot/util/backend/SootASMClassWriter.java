// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootASMClassWriter.java

package soot.util.backend;

import org.objectweb.asm.ClassWriter;
import soot.*;

// Referenced classes of package soot.util.backend:
//            ASMBackendUtils

public class SootASMClassWriter extends ClassWriter
{

    public SootASMClassWriter(int flags)
    {
        super(flags);
    }

    protected String getCommonSuperClass(String type1, String type2)
    {
        String typeName1 = type1.replace('/', '.');
        String typeName2 = type2.replace('/', '.');
        SootClass s1 = Scene.v().getSootClass(typeName1);
        SootClass s2 = Scene.v().getSootClass(typeName2);
        Type mergedType;
        if(s1.isPhantom() || s2.isPhantom() || s1.resolvingLevel() == 0 || s2.resolvingLevel() == 0)
        {
            mergedType = Scene.v().getObjectType();
        } else
        {
            Type t1 = s1.getType();
            Type t2 = s2.getType();
            mergedType = t1.merge(t2, Scene.v());
        }
        if(mergedType instanceof RefType)
            return ASMBackendUtils.slashify(((RefType)mergedType).getClassName());
        else
            throw new RuntimeException("Could not find common super class");
    }
}
