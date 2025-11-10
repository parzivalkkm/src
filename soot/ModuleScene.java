// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleScene.java

package soot;

import com.google.common.base.Optional;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Chain;
import soot.util.HashChain;

// Referenced classes of package soot:
//            Scene, ModulePathSourceLocator, RefType, SootClass, 
//            ModuleRefType, SootMethod, ClassSource, Type, 
//            ModuleUtil, SourceLocator, G, ArrayType, 
//            VoidType, SootModuleResolver, LongType, ShortType, 
//            DoubleType, IntType, FloatType, ByteType, 
//            CharType, BooleanType, Singletons

public class ModuleScene extends Scene
{

    public ModuleScene(Singletons.Global g)
    {
        super(g);
        modulePath = null;
        String smp = System.getProperty("soot.module.path");
        if(smp != null)
            setSootModulePath(smp);
        addBasicClass("java.lang.invoke.StringConcatFactory");
    }

    public static ModuleScene v()
    {
        return G.v().soot_ModuleScene();
    }

    public SootMethod getMainMethod()
    {
        if(!hasMainClass())
            throw new RuntimeException("There is no main class set!");
        SootMethod mainMethod = mainClass.getMethodUnsafe("main", Collections.singletonList(ArrayType.v(ModuleRefType.v("java.lang.String", Optional.of("java.base")), 1)), VoidType.v());
        if(mainMethod == null)
            throw new RuntimeException("Main class declares no main method!");
        else
            return mainMethod;
    }

    public void extendSootClassPath(String newPathElement)
    {
        extendSootModulePath(newPathElement);
    }

    public void extendSootModulePath(String newPathElement)
    {
        new StringBuilder();
        this;
        JVM INSTR dup_x1 ;
        modulePath;
        append();
        File.pathSeparatorChar;
        append();
        newPathElement;
        append();
        toString();
        modulePath;
        ModulePathSourceLocator.v().extendClassPath(newPathElement);
        return;
    }

    public String getSootClassPath()
    {
        return getSootModulePath();
    }

    public void setSootClassPath(String p)
    {
        setSootModulePath(p);
    }

    public String getSootModulePath()
    {
        if(modulePath == null)
        {
            String cp = Options.v().soot_modulepath();
            if(cp == null || cp.isEmpty())
                cp = defaultJavaModulePath();
            else
            if(Options.v().prepend_classpath())
                cp = (new StringBuilder()).append(cp).append(File.pathSeparatorChar).append(defaultJavaModulePath()).toString();
            List dirs = Options.v().process_dir();
            if(!dirs.isEmpty())
            {
                StringBuilder pds = new StringBuilder();
                Iterator iterator = dirs.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    String path = (String)iterator.next();
                    if(!cp.contains(path))
                        pds.append(path).append(File.pathSeparatorChar);
                } while(true);
                cp = pds.append(cp).toString();
            }
            modulePath = cp;
        }
        return modulePath;
    }

    public void setSootModulePath(String p)
    {
        ModulePathSourceLocator.v().invalidateClassPath();
        modulePath = p;
    }

    private String defaultJavaModulePath()
    {
        StringBuilder sb = new StringBuilder();
        File rtJar = Paths.get(System.getProperty("java.home"), new String[] {
            "lib", "jrt-fs.jar"
        }).toFile();
        if(rtJar.exists() && rtJar.isFile() || !Options.v().soot_modulepath().isEmpty())
            sb.append("VIRTUAL_FS_FOR_JDK");
        else
            throw new RuntimeException("Error: cannot find jrt-fs.jar.");
        return sb.toString();
    }

    protected void addClassSilent(SootClass c)
    {
        if(c.isInScene())
            throw new RuntimeException((new StringBuilder()).append("already managed: ").append(c.getName()).toString());
        String className = c.getName();
        if(containsClass(className, Optional.fromNullable(c.moduleName)))
            throw new RuntimeException((new StringBuilder()).append("duplicate class: ").append(className).toString());
        classes.add(c);
        Map map = (Map)nameToClass.get(className);
        if(map == null)
            nameToClass.put(className, map = new HashMap());
        map.put(c.moduleName, c.getType());
        c.getType().setSootClass(c);
        c.setInScene(true);
        if(!c.isPhantom)
            modifyHierarchy();
    }

    public boolean containsClass(String className)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return containsClass(wrapper.getClassName(), wrapper.getModuleNameOptional());
    }

    public boolean containsClass(String className, Optional moduleName)
    {
        RefType type = null;
        Map map = (Map)nameToClass.get(className);
        if(map != null && !map.isEmpty())
            if(moduleName.isPresent())
            {
                type = (RefType)map.get(ModuleUtil.v().declaringModule(className, (String)moduleName.get()));
            } else
            {
                type = (RefType)map.values().iterator().next();
                if(Options.v().verbose() && ModuleUtil.module_mode())
                    logger.warn((new StringBuilder()).append("containsClass called with empty module for: ").append(className).toString());
            }
        return type != null && type.hasSootClass() && type.getSootClass().isInScene();
    }

    public boolean containsType(String className)
    {
        return nameToClass.containsKey(className);
    }

    public SootClass tryLoadClass(String className, int desiredLevel, Optional moduleName)
    {
        ClassSource source;
        setPhantomRefs(true);
        source = ModulePathSourceLocator.v().getClassSource(className, moduleName);
        SootClass sootclass;
        if(getPhantomRefs() || source != null)
            break MISSING_BLOCK_LABEL_48;
        setPhantomRefs(false);
        sootclass = null;
        if(source != null)
            source.close();
        return sootclass;
        if(source != null)
            source.close();
        break MISSING_BLOCK_LABEL_76;
        Exception exception;
        exception;
        if(source != null)
            source.close();
        throw exception;
        SootClass toReturn = SootModuleResolver.v().resolveClass(className, desiredLevel, moduleName);
        setPhantomRefs(false);
        return toReturn;
    }

    public SootClass loadClassAndSupport(String className)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return loadClassAndSupport(wrapper.getClassName(), wrapper.getModuleNameOptional());
    }

    public SootClass loadClassAndSupport(String className, Optional moduleName)
    {
        SootClass ret = loadClass(className, 2, moduleName);
        if(!ret.isPhantom())
            ret = loadClass(className, 3, moduleName);
        return ret;
    }

    public SootClass loadClass(String className, int desiredLevel)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return loadClass(wrapper.getClassName(), desiredLevel, wrapper.getModuleNameOptional());
    }

    public SootClass loadClass(String className, int desiredLevel, Optional moduleName)
    {
        setPhantomRefs(true);
        SootClass toReturn = SootModuleResolver.v().resolveClass(className, desiredLevel, moduleName);
        setPhantomRefs(false);
        return toReturn;
    }

    public Type getType(String arg, Optional moduleName)
    {
        String type = arg.replaceAll("([^\\[\\]]*)(.*)", "$1");
        Type result = getRefTypeUnsafe(type, moduleName);
        if(result == null)
        {
            String s = type;
            byte byte0 = -1;
            switch(s.hashCode())
            {
            case 3327612: 
                if(s.equals("long"))
                    byte0 = 0;
                break;

            case 109413500: 
                if(s.equals("short"))
                    byte0 = 1;
                break;

            case -1325958191: 
                if(s.equals("double"))
                    byte0 = 2;
                break;

            case 104431: 
                if(s.equals("int"))
                    byte0 = 3;
                break;

            case 97526364: 
                if(s.equals("float"))
                    byte0 = 4;
                break;

            case 3039496: 
                if(s.equals("byte"))
                    byte0 = 5;
                break;

            case 3052374: 
                if(s.equals("char"))
                    byte0 = 6;
                break;

            case 3625364: 
                if(s.equals("void"))
                    byte0 = 7;
                break;

            case 64711720: 
                if(s.equals("boolean"))
                    byte0 = 8;
                break;
            }
            switch(byte0)
            {
            case 0: // '\0'
                result = LongType.v();
                break;

            case 1: // '\001'
                result = ShortType.v();
                break;

            case 2: // '\002'
                result = DoubleType.v();
                break;

            case 3: // '\003'
                result = IntType.v();
                break;

            case 4: // '\004'
                result = FloatType.v();
                break;

            case 5: // '\005'
                result = ByteType.v();
                break;

            case 6: // '\006'
                result = CharType.v();
                break;

            case 7: // '\007'
                result = VoidType.v();
                break;

            case 8: // '\b'
                result = BooleanType.v();
                break;

            default:
                throw new RuntimeException((new StringBuilder()).append("unknown type: '").append(type).append("'").toString());
            }
        }
        int arrayCount = arg.contains("[") ? arg.replaceAll("([^\\[\\]]*)(.*)", "$2").length() / 2 : 0;
        return ((Type) (arrayCount != 0 ? ArrayType.v(result, arrayCount) : result));
    }

    public RefType getRefType(String className, Optional moduleName)
    {
        RefType refType = getRefTypeUnsafe(className, moduleName);
        if(refType == null)
            throw new IllegalStateException((new StringBuilder()).append("RefType ").append(className).append(" not loaded. If you tried to get the RefType of a library class, did you call loadNecessaryClasses()? Otherwise please check Soot's classpath.").toString());
        else
            return refType;
    }

    public RefType getRefType(String className)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return getRefType(wrapper.getClassName(), wrapper.getModuleNameOptional());
    }

    public RefType getObjectType()
    {
        if(Options.v().src_prec() == 7)
            return getRefType("System.Object");
        else
            return getRefType("java.lang.Object", Optional.of("java.base"));
    }

    public RefType getRefTypeUnsafe(String className, Optional moduleName)
    {
        RefType refType = null;
        Map map = (Map)nameToClass.get(className);
        if(map != null && !map.isEmpty())
            if(moduleName.isPresent())
            {
                refType = (RefType)map.get(moduleName.get());
            } else
            {
                refType = (RefType)map.values().iterator().next();
                if(Options.v().verbose() && ModuleUtil.module_mode())
                    logger.warn((new StringBuilder()).append("getRefTypeUnsafe called with empty module for: ").append(className).toString());
            }
        return refType;
    }

    public RefType getRefTypeUnsafe(String className)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return getRefTypeUnsafe(wrapper.getClassName(), wrapper.getModuleNameOptional());
    }

    public void addRefType(RefType type)
    {
        String className = type.getClassName();
        Map map = (Map)nameToClass.get(className);
        if(map == null)
            nameToClass.put(className, map = new HashMap());
        map.put(((ModuleRefType)type).getModuleName(), type);
    }

    public SootClass getSootClassUnsafe(String className)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return getSootClassUnsafe(wrapper.getClassName(), wrapper.getModuleNameOptional());
    }

    public SootClass getSootClassUnsafe(String className, Optional moduleName)
    {
        RefType type = null;
        Map map = (Map)nameToClass.get(className);
        if(map != null && !map.isEmpty())
            if(moduleName.isPresent())
            {
                type = (RefType)map.get(ModuleUtil.v().declaringModule(className, (String)moduleName.get()));
            } else
            {
                type = (RefType)map.values().iterator().next();
                if(Options.v().verbose() && ModuleUtil.module_mode())
                    logger.warn((new StringBuilder()).append("getSootClassUnsafe called with empty for: ").append(className).toString());
            }
        if(type != null)
        {
            SootClass tsc = type.getSootClass();
            if(tsc != null)
                return tsc;
        }
        if(allowsPhantomRefs() || "soot.dummy.InvokeDynamic".equals(className))
        {
            SootClass c = new SootClass(className);
            addClassSilent(c);
            c.setPhantomClass();
            return c;
        } else
        {
            return null;
        }
    }

    public SootClass getSootClass(String className)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return getSootClass(wrapper.getClassName(), wrapper.getModuleNameOptional());
    }

    public SootClass getSootClass(String className, Optional moduleName)
    {
        SootClass sc = getSootClassUnsafe(className, moduleName);
        if(sc != null)
            return sc;
        else
            throw new RuntimeException((new StringBuilder()).append(System.lineSeparator()).append("Aborting: can't find classfile ").append(className).toString());
    }

    public void loadBasicClasses()
    {
        addReflectionTraceClasses();
        ModuleUtil modU = ModuleUtil.v();
        int loadedClasses = 0;
label0:
        for(int i = 3; i >= 1; i--)
        {
            Iterator iterator = basicclasses[i].iterator();
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                String name = (String)iterator.next();
                ModuleUtil.ModuleClassNameWrapper wrapper = modU.makeWrapper(name);
                SootClass sootClass = tryLoadClass(wrapper.getClassName(), i, wrapper.getModuleNameOptional());
                if(sootClass != null && !sootClass.isPhantom())
                    loadedClasses++;
            } while(true);
        }

        if(loadedClasses == 0)
            throw new RuntimeException("None of the basic classes could be loaded! Check your Soot class path!");
        else
            return;
    }

    public void loadNecessaryClasses()
    {
        loadBasicClasses();
        Options opts = Options.v();
        String name;
        for(Iterator iterator = opts.classes().iterator(); iterator.hasNext(); loadNecessaryClass(name))
            name = (String)iterator.next();

        loadDynamicClasses();
        if(opts.oaat())
        {
            if(opts.process_dir().isEmpty())
                throw new IllegalArgumentException("If switch -oaat is used, then also -process-dir must be given.");
        } else
        {
            for(Iterator iterator1 = opts.process_dir().iterator(); iterator1.hasNext();)
            {
                String path = (String)iterator1.next();
                Iterator iterator2 = ModulePathSourceLocator.v().getClassUnderModulePath(path).entrySet().iterator();
                while(iterator2.hasNext()) 
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)iterator2.next();
                    Iterator iterator3 = ((List)entry.getValue()).iterator();
                    while(iterator3.hasNext()) 
                    {
                        String cl = (String)iterator3.next();
                        SootClass theClass = loadClassAndSupport(cl, Optional.fromNullable(entry.getKey()));
                        theClass.setApplicationClass();
                    }
                }
            }

        }
        prepareClasses();
        setDoneResolving();
    }

    public void loadDynamicClasses()
    {
        ArrayList dynamicClasses = new ArrayList();
        Options opts = Options.v();
        Map temp = new HashMap();
        temp.put(null, opts.dynamic_class());
        ModulePathSourceLocator msloc = ModulePathSourceLocator.v();
        String path;
        for(Iterator iterator1 = opts.dynamic_dir().iterator(); iterator1.hasNext(); temp.putAll(msloc.getClassUnderModulePath(path)))
            path = (String)iterator1.next();

        SourceLocator sloc = SourceLocator.v();
        String pkg;
        for(Iterator iterator2 = opts.dynamic_package().iterator(); iterator2.hasNext(); ((List)temp.get(null)).addAll(sloc.classesInDynamicPackage(pkg)))
            pkg = (String)iterator2.next();

        for(Iterator iterator3 = temp.entrySet().iterator(); iterator3.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator3.next();
            Iterator iterator4 = ((List)entry.getValue()).iterator();
            while(iterator4.hasNext()) 
            {
                String className = (String)iterator4.next();
                dynamicClasses.add(loadClassAndSupport(className, Optional.fromNullable(entry.getKey())));
            }
        }

        Iterator iterator = dynamicClasses.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass c = (SootClass)iterator.next();
            if(!c.isConcrete())
            {
                if(opts.verbose())
                    logger.warn((new StringBuilder()).append("dynamic class ").append(c.getName()).append(" is abstract or an interface, and it will not be considered.").toString());
                iterator.remove();
            }
        } while(true);
        this.dynamicClasses = dynamicClasses;
    }

    protected void prepareClasses()
    {
        List optionsClasses = Options.v().classes();
        Chain processedClasses = new HashChain();
        do
        {
            Chain unprocessedClasses = new HashChain(getClasses());
            unprocessedClasses.removeAll(processedClasses);
            if(!unprocessedClasses.isEmpty())
            {
                processedClasses.addAll(unprocessedClasses);
                Iterator iterator = unprocessedClasses.iterator();
                while(iterator.hasNext()) 
                {
                    SootClass s = (SootClass)iterator.next();
                    if(!s.isPhantom())
                    {
                        if(Options.v().app())
                            s.setApplicationClass();
                        if(optionsClasses.contains(s.getName()))
                        {
                            s.setApplicationClass();
                        } else
                        {
                            if(s.isApplicationClass() && isExcluded(s))
                                s.setLibraryClass();
                            if(isIncluded(s))
                                s.setApplicationClass();
                            if(s.isApplicationClass())
                                loadClassAndSupport(s.getName(), Optional.fromNullable(s.moduleName));
                        }
                    }
                }
            } else
            {
                return;
            }
        } while(true);
    }

    public void setMainClassFromOptions()
    {
label0:
        {
            if(mainClass != null)
                break label0;
            String optsMain = Options.v().main_class();
            if(optsMain != null && !optsMain.isEmpty())
            {
                setMainClass(getSootClass(optsMain, null));
                break label0;
            }
            List mainArgs = Collections.singletonList(ArrayType.v(ModuleRefType.v("java.lang.String", Optional.of("java.base")), 1));
            for(Iterator iterator = Options.v().classes().iterator(); iterator.hasNext();)
            {
                String s = (String)iterator.next();
                SootClass c = getSootClass(s, null);
                if(c.declaresMethod("main", mainArgs, VoidType.v()))
                {
                    logger.debug((new StringBuilder()).append("No main class given. Inferred '").append(c.getName()).append("' as main class.").toString());
                    setMainClass(c);
                    return;
                }
            }

            Iterator iterator1 = getApplicationClasses().iterator();
            SootClass c;
            do
            {
                if(!iterator1.hasNext())
                    break label0;
                c = (SootClass)iterator1.next();
            } while(!c.declaresMethod("main", mainArgs, VoidType.v()));
            logger.debug((new StringBuilder()).append("No main class given. Inferred '").append(c.getName()).append("' as main class.").toString());
            setMainClass(c);
            return;
        }
    }

    public SootClass forceResolve(String className, int level)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return forceResolve(wrapper.getClassName(), level, wrapper.getModuleNameOptional());
    }

    public SootClass forceResolve(String className, int level, Optional moduleName)
    {
        boolean tmp;
        tmp = doneResolving;
        doneResolving = false;
        SootClass c = SootModuleResolver.v().resolveClass(className, level, moduleName);
        doneResolving = tmp;
        break MISSING_BLOCK_LABEL_42;
        Exception exception;
        exception;
        doneResolving = tmp;
        throw exception;
        return c;
    }

    public SootClass makeSootClass(String className)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return makeSootClass(wrapper.getClassName(), wrapper.getModuleName());
    }

    public SootClass makeSootClass(String name, String moduleName)
    {
        return new SootClass(name, moduleName);
    }

    public RefType getOrAddRefType(RefType tp)
    {
        RefType existing = getRefType(tp.getClassName(), Optional.fromNullable(((ModuleRefType)tp).getModuleName()));
        if(existing != null)
        {
            return existing;
        } else
        {
            addRefType(tp);
            return tp;
        }
    }

    public RefType getOrAddRefType(String className, Optional moduleName)
    {
        RefType existing = getRefType(className, moduleName);
        if(existing != null)
        {
            return existing;
        } else
        {
            RefType tp = ModuleRefType.v(className, moduleName);
            addRefType(tp);
            return tp;
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/Scene);
    private final Map nameToClass = new HashMap();
    private String modulePath;

}
