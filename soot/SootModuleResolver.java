// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootModuleResolver.java

package soot;

import com.google.common.base.Optional;

// Referenced classes of package soot:
//            SootResolver, SootModuleInfo, SootClass, ModuleScene, 
//            G, Scene, ModuleUtil, Singletons

public class SootModuleResolver extends SootResolver
{

    public SootModuleResolver(Singletons.Global g)
    {
        super(g);
    }

    public static SootModuleResolver v()
    {
        return G.v().soot_SootModuleResolver();
    }

    public SootClass makeClassRef(String className, Optional moduleName)
    {
        className = Scene.unescapeName(className);
        String module = null;
        if(moduleName.isPresent())
            module = ModuleUtil.v().declaringModule(className, (String)moduleName.get());
        ModuleScene modScene = ModuleScene.v();
        if(modScene.containsClass(className, Optional.fromNullable(module)))
            return modScene.getSootClass(className, Optional.fromNullable(module));
        SootClass newClass;
        if(className.endsWith("module-info"))
            newClass = new SootModuleInfo(className, module);
        else
            newClass = modScene.makeSootClass(className, module);
        newClass.setResolvingLevel(0);
        modScene.addClass(newClass);
        return newClass;
    }

    public SootClass makeClassRef(String className)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return makeClassRef(wrapper.getClassName(), wrapper.getModuleNameOptional());
    }

    public SootClass resolveClass(String className, int desiredLevel, Optional moduleName)
    {
        SootClass resolvedClass = null;
        try
        {
            resolvedClass = makeClassRef(className, moduleName);
            addToResolveWorklist(resolvedClass, desiredLevel);
            processResolveWorklist();
            return resolvedClass;
        }
        catch(SootResolver.SootClassNotFoundException e)
        {
            if(resolvedClass != null)
            {
                if(!$assertionsDisabled && resolvedClass.resolvingLevel() != 0)
                    throw new AssertionError();
                ModuleScene.v().removeClass(resolvedClass);
            }
            throw e;
        }
    }

    public SootClass resolveClass(String className, int desiredLevel)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return resolveClass(wrapper.getClassName(), desiredLevel, wrapper.getModuleNameOptional());
    }

    static final boolean $assertionsDisabled = !soot/SootModuleResolver.desiredAssertionStatus();

}
