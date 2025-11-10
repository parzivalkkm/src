// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexClassLoader.java

package soot.dexpler;

import java.util.*;
import org.jf.dexlib2.iface.*;
import soot.*;
import soot.javaToJimple.IInitialResolver;
import soot.options.Options;
import soot.tagkit.*;

// Referenced classes of package soot.dexpler:
//            DexAnnotation, DexMethod, Util, DexInnerClassParser, 
//            DexType, DexField

public class DexClassLoader
{

    public DexClassLoader()
    {
    }

    protected void loadMethod(Method method, SootClass declaringClass, DexAnnotation annotations, DexMethod dexMethodFactory)
    {
        SootMethod sm = dexMethodFactory.makeSootMethod(method);
        if(declaringClass.declaresMethod(sm.getName(), sm.getParameterTypes(), sm.getReturnType()))
        {
            return;
        } else
        {
            declaringClass.addMethod(sm);
            annotations.handleMethodAnnotation(sm, method);
            return;
        }
    }

    public soot.javaToJimple.IInitialResolver.Dependencies makeSootClass(SootClass sc, ClassDef defItem, org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry)
    {
        String superClass = defItem.getSuperclass();
        soot.javaToJimple.IInitialResolver.Dependencies deps = new soot.javaToJimple.IInitialResolver.Dependencies();
        String sourceFile = defItem.getSourceFile();
        if(sourceFile != null)
            sc.addTag(new SourceFileTag(sourceFile));
        if(superClass != null)
        {
            String superClassName = Util.dottedClassName(superClass);
            SootClass sootSuperClass = SootResolver.v().makeClassRef(superClassName);
            sc.setSuperclass(sootSuperClass);
            deps.typesToHierarchy.add(sootSuperClass.getType());
        }
        int accessFlags = defItem.getAccessFlags();
        sc.setModifiers(accessFlags);
        if(defItem.getInterfaces() != null)
        {
            Iterator iterator = defItem.getInterfaces().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                String interfaceName = (String)iterator.next();
                String interfaceClassName = Util.dottedClassName(interfaceName);
                if(!sc.implementsInterface(interfaceClassName))
                {
                    SootClass interfaceClass = SootResolver.v().makeClassRef(interfaceClassName);
                    interfaceClass.setModifiers(interfaceClass.getModifiers() | 0x200);
                    sc.addInterface(interfaceClass);
                    deps.typesToHierarchy.add(interfaceClass.getType());
                }
            } while(true);
        }
        if(Options.v().oaat() && sc.resolvingLevel() <= 1)
            return deps;
        DexAnnotation da = createDexAnnotation(sc, deps);
        Field sf;
        for(Iterator iterator1 = defItem.getStaticFields().iterator(); iterator1.hasNext(); loadField(sc, da, sf))
            sf = (Field)iterator1.next();

        Field f;
        for(Iterator iterator2 = defItem.getInstanceFields().iterator(); iterator2.hasNext(); loadField(sc, da, f))
            f = (Field)iterator2.next();

        DexMethod dexMethod = createDexMethodFactory(dexEntry, sc);
        Method method;
        for(Iterator iterator3 = defItem.getDirectMethods().iterator(); iterator3.hasNext(); loadMethod(method, sc, da, dexMethod))
            method = (Method)iterator3.next();

        Method method;
        for(Iterator iterator4 = defItem.getVirtualMethods().iterator(); iterator4.hasNext(); loadMethod(method, sc, da, dexMethod))
            method = (Method)iterator4.next();

        da.handleClassAnnotation(defItem);
        InnerClassAttribute ica = (InnerClassAttribute)sc.getTag("InnerClassAttribute");
        if(ica != null)
        {
            Iterator innerTagIt = ica.getSpecs().iterator();
            do
            {
                if(!innerTagIt.hasNext())
                    break;
                Tag t = (Tag)innerTagIt.next();
                if(!(t instanceof InnerClassTag))
                    continue;
                InnerClassTag ict = (InnerClassTag)t;
                String outer = DexInnerClassParser.getOuterClassNameFromTag(ict);
                if(outer == null || outer.length() == 0)
                {
                    innerTagIt.remove();
                    continue;
                }
                if(outer.equals(sc.getName()))
                    continue;
                String inner = ict.getInnerClass().replaceAll("/", ".");
                if(!inner.equals(sc.getName()))
                {
                    innerTagIt.remove();
                    continue;
                }
                SootClass osc = SootResolver.v().makeClassRef(outer);
                if(osc == sc)
                {
                    if(!sc.hasOuterClass())
                        continue;
                    osc = sc.getOuterClass();
                } else
                {
                    deps.typesToHierarchy.add(osc.getType());
                }
                InnerClassAttribute icat = (InnerClassAttribute)osc.getTag("InnerClassAttribute");
                if(icat == null)
                {
                    icat = new InnerClassAttribute();
                    osc.addTag(icat);
                }
                icat.add(new InnerClassTag(ict.getInnerClass(), ict.getOuterClass(), ict.getShortName(), ict.getAccessFlags()));
                innerTagIt.remove();
                if(!sc.hasTag("InnerClassTag") && ((InnerClassTag)t).getInnerClass().replaceAll("/", ".").equals(sc.toString()))
                    sc.addTag(t);
            } while(true);
            if(ica.getSpecs().isEmpty())
                sc.getTags().remove(ica);
        }
        return deps;
    }

    protected DexAnnotation createDexAnnotation(SootClass clazz, soot.javaToJimple.IInitialResolver.Dependencies deps)
    {
        return new DexAnnotation(clazz, deps);
    }

    protected DexMethod createDexMethodFactory(org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry, SootClass sc)
    {
        return new DexMethod(dexEntry, sc);
    }

    protected void loadField(SootClass declaringClass, DexAnnotation annotations, Field sf)
    {
        if(declaringClass.declaresField(sf.getName(), DexType.toSoot(sf.getType())))
        {
            return;
        } else
        {
            soot.SootField sootField = DexField.makeSootField(sf);
            sootField = declaringClass.getOrAddField(sootField);
            annotations.handleFieldAnnotation(sootField, sf);
            return;
        }
    }
}
