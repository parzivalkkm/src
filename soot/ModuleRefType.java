// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleRefType.java

package soot;

import com.google.common.base.Optional;
import java.util.LinkedList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;

// Referenced classes of package soot:
//            RefType, ModuleScene, SootClass, Type, 
//            Scene, ModuleUtil, SootModuleResolver, UnknownType, 
//            Singletons

public class ModuleRefType extends RefType
{

    public ModuleRefType(Singletons.Global g)
    {
        super(g);
    }

    protected ModuleRefType(String className, String moduleName)
    {
        super(className);
        this.moduleName = moduleName;
    }

    public static RefType v(String className)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return v(wrapper.getClassName(), wrapper.getModuleNameOptional());
    }

    public static RefType v(String className, Optional moduleName)
    {
        boolean isPresent = moduleName.isPresent();
        String module = isPresent ? ModuleUtil.v().declaringModule(className, (String)moduleName.get()) : null;
        if(!isPresent && Options.v().verbose())
            logger.warn((new StringBuilder()).append("ModuleRefType called with empty module for: ").append(className).toString());
        RefType rt = ModuleScene.v().getRefTypeUnsafe(className, Optional.fromNullable(module));
        if(rt == null)
        {
            rt = new ModuleRefType(className, isPresent ? module : null);
            ModuleScene.v().addRefType(rt);
        }
        return rt;
    }

    public String getModuleName()
    {
        return moduleName;
    }

    public SootClass getSootClass()
    {
        if(super.sootClass == null)
            super.setSootClass(SootModuleResolver.v().makeClassRef(getClassName(), Optional.fromNullable(moduleName)));
        return super.getSootClass();
    }

    public Type merge(Type other, Scene cm)
    {
        if(UnknownType.v().equals(other) || equals(other))
            return this;
        if(!(other instanceof RefType))
            throw new RuntimeException((new StringBuilder()).append("illegal type merge: ").append(this).append(" and ").append(other).toString());
        ModuleScene cmMod = (ModuleScene)cm;
        SootClass javalangObject = cm.getObjectType().getSootClass();
        LinkedList thisHierarchy = new LinkedList();
        LinkedList otherHierarchy = new LinkedList();
        SootClass sc = cmMod.getSootClass(getClassName(), Optional.fromNullable(moduleName));
        do
        {
            thisHierarchy.addFirst(sc);
            if(sc == javalangObject)
                break;
            sc = sc.hasSuperclass() ? sc.getSuperclass() : javalangObject;
        } while(true);
        sc = cmMod.getSootClass(((RefType)other).getClassName(), Optional.fromNullable(moduleName));
        do
        {
            otherHierarchy.addFirst(sc);
            if(sc == javalangObject)
                break;
            sc = sc.hasSuperclass() ? sc.getSuperclass() : javalangObject;
        } while(true);
        SootClass commonClass = null;
        for(; !otherHierarchy.isEmpty() && !thisHierarchy.isEmpty() && otherHierarchy.getFirst() == thisHierarchy.getFirst(); thisHierarchy.removeFirst())
            commonClass = (SootClass)otherHierarchy.removeFirst();

        if(commonClass == null)
            throw new RuntimeException((new StringBuilder()).append("Could not find a common superclass for ").append(this).append(" and ").append(other).toString());
        else
            return commonClass.getType();
    }

    public Type getArrayElementType()
    {
        if(getClassName().equals(Scene.v().getObjectType().toString()))
            return v(Scene.v().getObjectType().toString());
        String s = getClassName();
        byte byte0 = -1;
        switch(s.hashCode())
        {
        case 1063877011: 
            if(s.equals("java.lang.Object"))
                byte0 = 0;
            break;

        case 1832181019: 
            if(s.equals("java.io.Serializable"))
                byte0 = 1;
            break;

        case -2034166429: 
            if(s.equals("java.lang.Cloneable"))
                byte0 = 2;
            break;

        case -1630038566: 
            if(s.equals("System.Array"))
                byte0 = 3;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
        case 1: // '\001'
        case 2: // '\002'
            return v("java.lang.Object", Optional.of("java.base"));

        case 3: // '\003'
            return v("System.Object");
        }
        throw new RuntimeException("Attempt to get array base type of a non-array");
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/ModuleRefType);
    private String moduleName;

}
