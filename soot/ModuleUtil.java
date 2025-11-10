// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleUtil.java

package soot;

import com.google.common.base.Optional;
import com.google.common.cache.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.options.Options;

// Referenced classes of package soot:
//            SootModuleInfo, SootClass, Modifier, ModuleScene, 
//            G, SootModuleResolver, Singletons

public class ModuleUtil
{
    public static final class ModuleClassNameWrapper
    {

        public String getClassName()
        {
            return className;
        }

        public String getModuleName()
        {
            return moduleName;
        }

        public Optional getModuleNameOptional()
        {
            return Optional.fromNullable(moduleName);
        }

        private static final String fullQualifiedName = "([a-zA-Z_$][a-zA-Z\\d_$]*\\.)+[a-zA-Z_$][a-zA-Z\\d_$]*";
        private static final Pattern fqnClassNamePattern = Pattern.compile("([a-zA-Z_$][a-zA-Z\\d_$]*\\.)+[a-zA-Z_$][a-zA-Z\\d_$]*");
        private static final String qualifiedModuleName = "([a-zA-Z_$])([a-zA-Z\\d_$\\.]*)+";
        private static final Pattern qualifiedModuleNamePattern = Pattern.compile("([a-zA-Z_$])([a-zA-Z\\d_$\\.]*)+");
        private final String className;
        private final String moduleName;


        private ModuleClassNameWrapper(String className)
        {
            if("soot.dummy.InvokeDynamic".equals(className))
            {
                this.className = className;
                moduleName = null;
                return;
            }
            String refinedClassName = className;
            String refinedModuleName = null;
            if(className.contains(":"))
            {
                String split[] = className.split(":");
                if(split.length == 2 && qualifiedModuleNamePattern.matcher(split[0]).matches() && fqnClassNamePattern.matcher(split[1]).matches())
                {
                    refinedModuleName = split[0];
                    refinedClassName = split[1];
                }
            } else
            if(fqnClassNamePattern.matcher(className).matches() && ModuleUtil.packagesJavaBaseModule.contains(ModuleUtil.getPackageName(className)))
                refinedModuleName = "java.base";
            this.className = refinedClassName;
            moduleName = refinedModuleName;
            ModuleUtil.v().wrapperCache.put(className, this);
        }

    }


    public ModuleUtil(Singletons.Global g)
    {
    }

    public static ModuleUtil v()
    {
        return G.v().soot_ModuleUtil();
    }

    public final ModuleClassNameWrapper makeWrapper(String className)
    {
        try
        {
            return (ModuleClassNameWrapper)wrapperCache.get(className);
        }
        catch(ExecutionException e)
        {
            throw new RuntimeException(e);
        }
    }

    public static boolean module_mode()
    {
        return !Options.v().soot_modulepath().isEmpty();
    }

    public final String declaringModule(String className, String toModuleName)
    {
        if("module-info".equalsIgnoreCase(className))
            return toModuleName;
        ModuleScene modSc = ModuleScene.v();
        SootModuleInfo modInfo;
        if(modSc.containsClass("module-info", Optional.fromNullable(toModuleName)))
        {
            SootClass temp = modSc.getSootClass("module-info", Optional.fromNullable(toModuleName));
            if(temp.resolvingLevel() < 3)
                modInfo = (SootModuleInfo)SootModuleResolver.v().resolveClass("module-info", 3, Optional.fromNullable(toModuleName));
            else
                modInfo = (SootModuleInfo)temp;
        } else
        {
            modInfo = (SootModuleInfo)SootModuleResolver.v().resolveClass("module-info", 3, Optional.fromNullable(toModuleName));
        }
        if(modInfo == null)
            return null;
        String packageName = getPackageName(className);
        String chacheKey = (new StringBuilder()).append(modInfo.getModuleName()).append('/').append(packageName).toString();
        String moduleName = (String)modulePackageCache.getIfPresent(chacheKey);
        if(moduleName != null)
            return moduleName;
        if(modInfo.exportsPackage(packageName, toModuleName))
            return modInfo.getModuleName();
        if(modInfo.isAutomaticModule() && modSc.containsClass(className))
        {
            String foundModuleName = modSc.getSootClass(className).getModuleInformation().getModuleName();
            modulePackageCache.put(chacheKey, foundModuleName);
            return foundModuleName;
        }
        for(Iterator iterator = modInfo.retrieveRequiredModules().keySet().iterator(); iterator.hasNext();)
        {
            SootModuleInfo modInf = (SootModuleInfo)iterator.next();
            if(modInf.exportsPackage(packageName, toModuleName))
            {
                modulePackageCache.put(chacheKey, modInf.getModuleName());
                return modInf.getModuleName();
            }
            String tModuleName = checkTransitiveChain(modInf, packageName, toModuleName, new HashSet());
            if(tModuleName != null)
            {
                modulePackageCache.put(chacheKey, tModuleName);
                return tModuleName;
            }
        }

        return toModuleName;
    }

    private String checkTransitiveChain(SootModuleInfo modInfo, String packageName, String toModuleName, Set hasCheckedModule)
    {
        for(Iterator iterator = modInfo.retrieveRequiredModules().entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            if((((Integer)entry.getValue()).intValue() & 0x20) != 0)
            {
                SootModuleInfo key = (SootModuleInfo)entry.getKey();
                String moduleName = key.getModuleName();
                if(!hasCheckedModule.contains(moduleName))
                {
                    hasCheckedModule.add(moduleName);
                    if(key.exportsPackage(packageName, toModuleName))
                        return moduleName;
                    else
                        return checkTransitiveChain(key, packageName, toModuleName, hasCheckedModule);
                }
            }
        }

        return null;
    }

    private static String getPackageName(String className)
    {
        int index = className.lastIndexOf('.');
        return index <= 0 ? "" : className.substring(0, index);
    }

    private static List parseJavaBasePackage()
    {
        List packages;
        Path excludeFile;
        packages = new ArrayList();
        excludeFile = Paths.get("javabase.txt", new String[0]);
        BufferedReader reader;
        Throwable throwable;
        reader = new BufferedReader(new InputStreamReader(Files.exists(excludeFile, new LinkOption[0]) ? Files.newInputStream(excludeFile, new OpenOption[0]) : soot/ModuleUtil.getResourceAsStream("/javabase.txt")));
        throwable = null;
        String line;
        try
        {
            while((line = reader.readLine()) != null) 
                packages.add(line);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(reader != null)
            if(throwable != null)
                try
                {
                    reader.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                reader.close();
        break MISSING_BLOCK_LABEL_177;
        Exception exception;
        exception;
        if(reader != null)
            if(throwable != null)
                try
                {
                    reader.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                reader.close();
        throw exception;
        IOException x;
        x;
        logger.warn("Cannot open file specifying the packages of module 'java.base'", x);
        return packages;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/ModuleUtil);
    private static final List packagesJavaBaseModule = parseJavaBasePackage();
    private static final String JAVABASEFILE = "javabase.txt";
    private final Cache modulePackageCache = CacheBuilder.newBuilder().initialCapacity(60).maximumSize(800L).concurrencyLevel(Runtime.getRuntime().availableProcessors()).build();
    private final LoadingCache wrapperCache = CacheBuilder.newBuilder().initialCapacity(100).maximumSize(1000L).concurrencyLevel(Runtime.getRuntime().availableProcessors()).build(new CacheLoader() {

        public ModuleClassNameWrapper load(String key)
            throws Exception
        {
            return new ModuleClassNameWrapper(key);
        }

        public volatile Object load(Object obj)
            throws Exception
        {
            return load((String)obj);
        }

        final ModuleUtil this$0;

            
            {
                this.this$0 = ModuleUtil.this;
                super();
            }
    }
);




}
