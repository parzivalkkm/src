// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexlibWrapper.java

package soot.dexpler;

import java.io.File;
import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.reference.DexBackedTypeReference;
import org.jf.dexlib2.iface.*;
import soot.*;
import soot.javaToJimple.IInitialResolver;

// Referenced classes of package soot.dexpler:
//            DexClassLoader, DexFileProvider, Util, DexType

public class DexlibWrapper
{
    private static class ClassInformation
    {

        public org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry;
        public ClassDef classDefinition;

        public ClassInformation(org.jf.dexlib2.iface.MultiDexContainer.DexEntry entry, ClassDef classDef)
        {
            dexEntry = entry;
            classDefinition = classDef;
        }
    }


    public DexlibWrapper(File dexSource)
    {
        try
        {
            List containers = DexFileProvider.v().getDexFromSource(dexSource);
            dexFiles = new ArrayList(containers.size());
            DexFileProvider.DexContainer container;
            for(Iterator iterator = containers.iterator(); iterator.hasNext(); dexFiles.add(container.getBase()))
                container = (DexFileProvider.DexContainer)iterator.next();

        }
        catch(IOException e)
        {
            throw new CompilationDeathException("IOException during dex parsing", e);
        }
    }

    protected DexClassLoader createDexClassLoader()
    {
        return new DexClassLoader();
    }

    public void initialize()
    {
label0:
        {
            for(Iterator iterator = dexFiles.iterator(); iterator.hasNext();)
            {
                org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry = (org.jf.dexlib2.iface.MultiDexContainer.DexEntry)iterator.next();
                DexFile dexFile = dexEntry.getDexFile();
                Iterator iterator2 = dexFile.getClasses().iterator();
                while(iterator2.hasNext()) 
                {
                    ClassDef defItem = (ClassDef)iterator2.next();
                    String forClassName = Util.dottedClassName(defItem.getType());
                    classesToDefItems.put(forClassName, new ClassInformation(dexEntry, defItem));
                }
            }

            Iterator iterator1 = dexFiles.iterator();
            do
            {
                DexFile dexFile;
                do
                {
                    if(!iterator1.hasNext())
                        break label0;
                    org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry = (org.jf.dexlib2.iface.MultiDexContainer.DexEntry)iterator1.next();
                    dexFile = dexEntry.getDexFile();
                } while(!(dexFile instanceof DexBackedDexFile));
                Iterator iterator3 = ((DexBackedDexFile)dexFile).getTypeReferences().iterator();
                do
                {
                    if(!iterator3.hasNext())
                        break;
                    DexBackedTypeReference typeRef = (DexBackedTypeReference)iterator3.next();
                    String t = typeRef.getType();
                    Type st = DexType.toSoot(t);
                    if(st instanceof ArrayType)
                        st = ((ArrayType)st).baseType;
                    String sootTypeName = st.toString();
                    if(!Scene.v().containsClass(sootTypeName))
                    {
                        if((st instanceof PrimType) || (st instanceof VoidType) || systemAnnotationNames.contains(sootTypeName))
                            continue;
                        SootResolver.v().makeClassRef(sootTypeName);
                    }
                    SootResolver.v().resolveClass(sootTypeName, 2);
                } while(true);
            } while(true);
        }
    }

    public soot.javaToJimple.IInitialResolver.Dependencies makeSootClass(SootClass sc, String className)
    {
        if(Util.isByteCodeClassName(className))
            className = Util.dottedClassName(className);
        ClassInformation defItem = (ClassInformation)classesToDefItems.get(className);
        if(defItem != null)
            return dexLoader.makeSootClass(sc, defItem.classDefinition, defItem.dexEntry);
        else
            throw new RuntimeException((new StringBuilder()).append("Error: class not found in DEX files: ").append(className).toString());
    }

    private static final Set systemAnnotationNames;
    private final DexClassLoader dexLoader = createDexClassLoader();
    private final Map classesToDefItems = new HashMap();
    private final Collection dexFiles;

    static 
    {
        Set systemAnnotationNamesModifiable = new HashSet();
        systemAnnotationNamesModifiable.add("dalvik.annotation.AnnotationDefault");
        systemAnnotationNamesModifiable.add("dalvik.annotation.EnclosingClass");
        systemAnnotationNamesModifiable.add("dalvik.annotation.EnclosingMethod");
        systemAnnotationNamesModifiable.add("dalvik.annotation.InnerClass");
        systemAnnotationNamesModifiable.add("dalvik.annotation.MemberClasses");
        systemAnnotationNamesModifiable.add("dalvik.annotation.Signature");
        systemAnnotationNamesModifiable.add("dalvik.annotation.Throws");
        systemAnnotationNames = Collections.unmodifiableSet(systemAnnotationNamesModifiable);
    }
}
