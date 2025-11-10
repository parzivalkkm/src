// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceLocator.java

package soot;

import com.google.common.base.Strings;
import com.google.common.cache.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.BiFunction;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.jf.dexlib2.iface.MultiDexContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.asm.AsmClassProvider;
import soot.asm.AsmJava9ClassProvider;
import soot.dexpler.DexFileProvider;
import soot.dotnet.AssemblyFile;
import soot.dotnet.DotnetClassProvider;
import soot.options.Options;
import soot.util.SharedCloseable;

// Referenced classes of package soot:
//            CompilationDeathException, ModulePathSourceLocator, ClassProvider, CoffiClassSource, 
//            CoffiClassProvider, JimpleClassProvider, JavaClassProvider, DexClassProvider, 
//            FoundFile, IFoundFile, ModuleUtil, G, 
//            Scene, SootClass, Singletons, ClassSource

public class SourceLocator
{
    static class SharedZipFileCacheWrapper
    {
        private static class SharedResourceCache extends ForwardingLoadingCache
        {
            private static class DelayedRemovalListener
                implements RemovalListener
            {

                public void onRemoval(RemovalNotification rn)
                {
                    process();
                    removeOrEnqueue(rn, delayQueue);
                }

                public void delay(Object key)
                {
                    Integer val = (Integer)delayed.compute(key, INC);
                    if(!$assertionsDisabled && (val == null || val.intValue() <= 0))
                        throw new AssertionError();
                    else
                        return;
                }

                public void release(Object key)
                {
                    Integer val = (Integer)delayed.compute(key, DEC);
                    if(!$assertionsDisabled && val != null && val.intValue() <= 0)
                    {
                        throw new AssertionError();
                    } else
                    {
                        process();
                        return;
                    }
                }

                private void process()
                {
                    Queue delayFurther = new LinkedList();
                    RemovalNotification rn;
                    while((rn = (RemovalNotification)delayQueue.poll()) != null) 
                        removeOrEnqueue(rn, delayFurther);
                    delayQueue.addAll(delayFurther);
                }

                private void removeOrEnqueue(RemovalNotification rn, Queue q)
                {
                    if(delayed.containsKey(rn.getKey()))
                    {
                        q.offer(rn);
                    } else
                    {
                        SharedCloseable val = (SharedCloseable)rn.getValue();
                        if(!$assertionsDisabled && val == null)
                            throw new AssertionError();
                        val.release();
                    }
                }

                private static final BiFunction INC = new BiFunction() {

                    public Integer apply(Object t, Integer u)
                    {
                        return Integer.valueOf(u != null ? u.intValue() + 1 : 1);
                    }

                    public volatile Object apply(Object obj, Object obj1)
                    {
                        return apply(obj, (Integer)obj1);
                    }

                }
;
                private static final BiFunction DEC = new BiFunction() {

                    public Integer apply(Object t, Integer u)
                    {
                        return u.intValue() != 1 ? Integer.valueOf(u.intValue() - 1) : null;
                    }

                    public volatile Object apply(Object obj, Object obj1)
                    {
                        return apply(obj, (Integer)obj1);
                    }

                }
;
                private final ConcurrentHashMap delayed;
                private final Queue delayQueue;
                static final boolean $assertionsDisabled = !soot/SourceLocator.desiredAssertionStatus();


                private DelayedRemovalListener()
                {
                    delayed = new ConcurrentHashMap();
                    delayQueue = new ConcurrentLinkedQueue();
                }

            }


            protected final LoadingCache _mthdelegate()
            {
                return _flddelegate;
            }

            public final SharedCloseable get(Object key)
                throws ExecutionException
            {
                removalListener.delay(key);
                SharedCloseable sharedcloseable = ((SharedCloseable)super.get(key)).acquire();
                removalListener.release(key);
                return sharedcloseable;
                Exception exception;
                exception;
                removalListener.release(key);
                throw exception;
            }

            public volatile Object get(Object obj)
                throws ExecutionException
            {
                return get(obj);
            }

            protected volatile Cache _mthdelegate()
            {
                return _mthdelegate();
            }

            protected volatile Object _mthdelegate()
            {
                return _mthdelegate();
            }

            private final LoadingCache _flddelegate;
            private final DelayedRemovalListener removalListener = new DelayedRemovalListener();

            public SharedResourceCache(int initSize, int maxSize, final CacheLoader loader)
            {
                _flddelegate = CacheBuilder.newBuilder().initialCapacity(initSize).maximumSize(maxSize).concurrencyLevel(Runtime.getRuntime().availableProcessors()).expireAfterAccess(15L, TimeUnit.SECONDS).removalListener(removalListener).build(new CacheLoader() {

                    public SharedCloseable load(Object key)
                        throws Exception
                    {
                        return new SharedCloseable((Closeable)loader.load(key));
                    }

                    public volatile Object load(Object obj)
                        throws Exception
                    {
                        return load(obj);
                    }

                    final CacheLoader val$loader;
                    final SharedResourceCache this$0;

                    
                    {
                        this.this$0 = SharedResourceCache.this;
                        loader = cacheloader;
                        super();
                    }
                }
);
            }
        }


        public SharedCloseable getRef(String archivePath)
            throws ExecutionException
        {
            return cache.get(archivePath);
        }

        private final SharedResourceCache cache;

        public SharedZipFileCacheWrapper(int initSize, int maxSize)
        {
            cache = new SharedResourceCache(initSize, maxSize, new CacheLoader() {

                public ZipFile load(String archivePath)
                    throws Exception
                {
                    return new ZipFile(archivePath);
                }

                public volatile Object load(Object obj)
                    throws Exception
                {
                    return load((String)obj);
                }

                final SharedZipFileCacheWrapper this$0;

                
                {
                    this.this$0 = SharedZipFileCacheWrapper.this;
                    super();
                }
            }
);
        }
    }

    protected static final class ClassSourceType extends Enum
    {

        public static ClassSourceType[] values()
        {
            return (ClassSourceType[])$VALUES.clone();
        }

        public static ClassSourceType valueOf(String name)
        {
            return (ClassSourceType)Enum.valueOf(soot/SourceLocator$ClassSourceType, name);
        }

        public static final ClassSourceType jar;
        public static final ClassSourceType zip;
        public static final ClassSourceType apk;
        public static final ClassSourceType dex;
        public static final ClassSourceType directory;
        public static final ClassSourceType jrt;
        public static final ClassSourceType unknown;
        public static final ClassSourceType exe;
        public static final ClassSourceType dll;
        private static final ClassSourceType $VALUES[];

        static 
        {
            jar = new ClassSourceType("jar", 0);
            zip = new ClassSourceType("zip", 1);
            apk = new ClassSourceType("apk", 2);
            dex = new ClassSourceType("dex", 3);
            directory = new ClassSourceType("directory", 4);
            jrt = new ClassSourceType("jrt", 5);
            unknown = new ClassSourceType("unknown", 6);
            exe = new ClassSourceType("exe", 7);
            dll = new ClassSourceType("dll", 8);
            $VALUES = (new ClassSourceType[] {
                jar, zip, apk, dex, directory, jrt, unknown, exe, dll
            });
        }

        private ClassSourceType(String s, int i)
        {
            super(s, i);
        }
    }


    public SourceLocator(Singletons.Global g)
    {
        java9Mode = false;
    }

    public static SourceLocator v()
    {
        return ((SourceLocator) (ModuleUtil.module_mode() ? G.v().soot_ModulePathSourceLocator() : G.v().soot_SourceLocator()));
    }

    public static void ensureDirectoryExists(File dir)
    {
        if(dir != null && !dir.exists())
            try
            {
                dir.mkdirs();
            }
            catch(SecurityException se)
            {
                logger.debug((new StringBuilder()).append("Unable to create ").append(dir).toString());
                throw new CompilationDeathException(0);
            }
    }

    public static List explodeClassPath(String classPath)
    {
        List ret;
        String as[];
        int i;
        int j;
        ret = new ArrayList();
        String regex = (new StringBuilder()).append("(?<!\\\\)").append(Pattern.quote(File.pathSeparator)).toString();
        as = classPath.split(regex);
        i = as.length;
        j = 0;
_L3:
        if(j >= i) goto _L2; else goto _L1
_L1:
        String originalDir = as[j];
        if(originalDir.isEmpty())
            continue; /* Loop/switch isn't completed */
        String canonicalDir;
        try
        {
            originalDir = originalDir.replaceAll((new StringBuilder()).append("\\\\").append(Pattern.quote(File.pathSeparator)).toString(), File.pathSeparator);
            canonicalDir = (new File(originalDir)).getCanonicalPath();
            if("VIRTUAL_FS_FOR_JDK".equals(originalDir))
            {
                v().java9Mode = true;
                continue; /* Loop/switch isn't completed */
            }
        }
        catch(IOException e)
        {
            throw new CompilationDeathException((new StringBuilder()).append("Couldn't resolve classpath entry ").append(originalDir).append(": ").append(e).toString());
        }
        ret.add(canonicalDir);
        j++;
          goto _L3
_L2:
        return Collections.unmodifiableList(ret);
    }

    public ClassSource getClassSource(String className)
    {
        if(classPath == null)
            classPath = explodeClassPath(Scene.v().getSootClassPath());
        if(classProviders == null)
            setupClassProviders();
        JavaClassProvider.JarException ex = null;
        Iterator iterator = classProviders.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ClassProvider cp = (ClassProvider)iterator.next();
            try
            {
                ClassSource ret = cp.find(className);
                if(ret != null)
                    return ret;
            }
            catch(JavaClassProvider.JarException e)
            {
                ex = e;
            }
        } while(true);
        if(ex != null)
            throw ex;
        iterator = additionalClassLoaders.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            final ClassLoader cl = (ClassLoader)iterator.next();
            try
            {
                ClassSource ret = (new ClassProvider() {

                    public ClassSource find(String className)
                    {
                        String fileName = (new StringBuilder()).append(className.replace('.', '/')).append(".class").toString();
                        InputStream stream = cl.getResourceAsStream(fileName);
                        return stream != null ? new CoffiClassSource(className, stream, fileName) : null;
                    }

                    final ClassLoader val$cl;
                    final SourceLocator this$0;

            
            {
                this.this$0 = SourceLocator.this;
                cl = classloader;
                super();
            }
                }
).find(className);
                if(ret != null)
                    return ret;
            }
            catch(JavaClassProvider.JarException e)
            {
                ex = e;
            }
        } while(true);
        if(ex != null)
            throw ex;
        if(className.startsWith("soot.rtlib.tamiflex."))
        {
            ClassLoader cl = getClass().getClassLoader();
            if(cl != null)
            {
                String fileName = (new StringBuilder()).append(className.replace('.', '/')).append(".class").toString();
                InputStream stream = cl.getResourceAsStream(fileName);
                if(stream != null)
                    return new CoffiClassSource(className, stream, fileName);
            }
        }
        return null;
    }

    public void additionalClassLoader(ClassLoader c)
    {
        additionalClassLoaders.add(c);
    }

    protected void setupClassProviders()
    {
        List classProviders = new LinkedList();
        if(java9Mode)
            classProviders.add(new AsmJava9ClassProvider());
        ClassProvider classFileClassProvider = ((ClassProvider) (Options.v().coffi() ? ((ClassProvider) (new CoffiClassProvider())) : ((ClassProvider) (new AsmClassProvider()))));
        switch(Options.v().src_prec())
        {
        case 1: // '\001'
            classProviders.add(classFileClassProvider);
            classProviders.add(new JimpleClassProvider());
            classProviders.add(new JavaClassProvider());
            break;

        case 2: // '\002'
            classProviders.add(classFileClassProvider);
            break;

        case 4: // '\004'
            classProviders.add(new JavaClassProvider());
            classProviders.add(classFileClassProvider);
            classProviders.add(new JimpleClassProvider());
            break;

        case 3: // '\003'
            classProviders.add(new JimpleClassProvider());
            classProviders.add(classFileClassProvider);
            classProviders.add(new JavaClassProvider());
            break;

        case 5: // '\005'
            classProviders.add(new DexClassProvider());
            classProviders.add(classFileClassProvider);
            classProviders.add(new JavaClassProvider());
            classProviders.add(new JimpleClassProvider());
            break;

        case 6: // '\006'
            classProviders.add(new DexClassProvider());
            classProviders.add(classFileClassProvider);
            classProviders.add(new JimpleClassProvider());
            break;

        case 7: // '\007'
            classProviders.add(new DotnetClassProvider());
            classProviders.add(new JimpleClassProvider());
            break;

        default:
            throw new RuntimeException("Other source precedences are not currently supported.");
        }
        this.classProviders = classProviders;
    }

    public void setClassProviders(List classProviders)
    {
        this.classProviders = classProviders;
    }

    public List classPath()
    {
        return classPath;
    }

    public void invalidateClassPath()
    {
        classPath = null;
        dexClassIndex = null;
    }

    public List sourcePath()
    {
        List sourcePath = this.sourcePath;
        if(sourcePath == null)
        {
            sourcePath = new ArrayList();
            Iterator iterator = classPath.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                String dir = (String)iterator.next();
                ClassSourceType cst = getClassSourceType(dir);
                if(cst != ClassSourceType.apk && cst != ClassSourceType.jar && cst != ClassSourceType.zip)
                    sourcePath.add(dir);
            } while(true);
            this.sourcePath = sourcePath;
        }
        return sourcePath;
    }

    protected ClassSourceType getClassSourceType(String path)
    {
        try
        {
            return (ClassSourceType)pathToSourceType.get(path);
        }
        catch(Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    public List getClassesUnder(String aPath)
    {
        return getClassesUnder(aPath, "");
    }

    public List getClassesUnder(String aPath, String prefix)
    {
        List classes;
        ClassSourceType cst;
        if("VIRTUAL_FS_FOR_JDK".equals(aPath))
        {
            ArrayList foundClasses = new ArrayList();
            List classesInModule;
            for(Iterator iterator = ModulePathSourceLocator.v().getClassUnderModulePath("jrt:/").values().iterator(); iterator.hasNext(); foundClasses.addAll(classesInModule))
                classesInModule = (List)iterator.next();

            return foundClasses;
        }
        classes = new ArrayList();
        cst = getClassSourceType(aPath);
        if(cst != ClassSourceType.apk && cst != ClassSourceType.dex) goto _L2; else goto _L1
_L1:
        Throwable e;
        try
        {
            soot.dexpler.DexFileProvider.DexContainer dex;
            for(Iterator iterator1 = DexFileProvider.v().getDexFromSource(new File(aPath)).iterator(); iterator1.hasNext(); classes.addAll(DexClassProvider.classesOfDex(dex.getBase().getDexFile())))
                dex = (soot.dexpler.DexFileProvider.DexContainer)iterator1.next();

        }
        // Misplaced declaration of an exception variable
        catch(Throwable e)
        {
            throw new CompilationDeathException("Error reading dex source", e);
        }
          goto _L3
_L2:
        if(cst != ClassSourceType.jar && cst != ClassSourceType.zip) goto _L5; else goto _L4
_L4:
        SharedCloseable archive;
        Throwable throwable;
        archive = archivePathToZip.getRef(aPath);
        throwable = null;
        try
        {
            Enumeration entries = ((ZipFile)archive.get()).entries();
            do
            {
                if(!entries.hasMoreElements())
                    break;
                ZipEntry entry = (ZipEntry)entries.nextElement();
                String entryName = entry.getName();
                if(entryName.endsWith(".class") || entryName.endsWith(".jimple"))
                    classes.add((new StringBuilder()).append(prefix).append(entryName.substring(0, entryName.lastIndexOf('.')).replace('/', '.')).toString());
            } while(true);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(archive != null)
            if(throwable != null)
                try
                {
                    archive.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                archive.close();
        break MISSING_BLOCK_LABEL_449;
        Exception exception;
        exception;
        if(archive != null)
            if(throwable != null)
                try
                {
                    archive.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                archive.close();
        throw exception;
        archive;
        throw new CompilationDeathException((new StringBuilder()).append("Error reading archive '").append(aPath).append("'").toString(), archive);
        try
        {
            soot.dexpler.DexFileProvider.DexContainer dex;
            for(Iterator iterator2 = DexFileProvider.v().getDexFromSource(new File(aPath)).iterator(); iterator2.hasNext(); classes.addAll(DexClassProvider.classesOfDex(dex.getBase().getDexFile())))
                dex = (soot.dexpler.DexFileProvider.DexContainer)iterator2.next();

        }
        // Misplaced declaration of an exception variable
        catch(Iterator iterator2) { }
        // Misplaced declaration of an exception variable
        catch(Iterator iterator2)
        {
            logger.debug(iterator2.getMessage());
        }
          goto _L3
_L5:
        if((Options.v().src_prec() != 7 || cst != ClassSourceType.directory) && cst != ClassSourceType.dll && cst != ClassSourceType.exe) goto _L7; else goto _L6
_L6:
        File afile[];
        int i;
        int k;
        if(Strings.isNullOrEmpty(Options.v().dotnet_nativehost_path()))
            throw new RuntimeException("Dotnet NativeHost Path is not set! Use -dotnet-nativehost-path Soot parameter!");
        File file = new File(aPath);
        File files[] = new File[1];
        if(cst == ClassSourceType.directory)
        {
            File fileList[] = file.listFiles();
            if(fileList == null)
                return classes;
            files = fileList;
        } else
        {
            files[0] = new File(aPath);
        }
        afile = files;
        i = afile.length;
        k = 0;
_L8:
        File element;
        if(k >= i)
            break; /* Loop/switch isn't completed */
        element = afile[k];
        if(element.isDirectory())
        {
            classes.addAll(getClassesUnder((new StringBuilder()).append(aPath).append(File.separatorChar).append(element.getName()).toString()));
            break MISSING_BLOCK_LABEL_881;
        }
        String fileName = element.getName();
        if(!fileName.endsWith(".dll") && !fileName.endsWith(".exe"))
            break MISSING_BLOCK_LABEL_881;
        AssemblyFile assemblyFile;
label0:
        {
            Map classContainerIndex = v().dexClassIndex();
            String canonicalPath = element.getCanonicalPath();
            if(classContainerIndex.containsKey(canonicalPath))
            {
                assemblyFile = (AssemblyFile)classContainerIndex.get(canonicalPath);
                break label0;
            }
            assemblyFile = new AssemblyFile(canonicalPath);
            if(!assemblyFile.isAssembly())
                break MISSING_BLOCK_LABEL_881;
        }
        try
        {
            List allClassNames = assemblyFile.getAllTypeNames();
            if(allClassNames != null)
                classes.addAll(allClassNames);
        }
        catch(IOException e)
        {
            logger.debug((new StringBuilder()).append("").append(e.getMessage()).toString());
        }
        k++;
        if(true) goto _L8; else goto _L3
_L7:
        if(cst == ClassSourceType.directory)
        {
            File file = new File(aPath);
            File files[] = file.listFiles();
            if(files == null)
                files = (new File[] {
                    file
                });
            File afile1[] = files;
            int j = afile1.length;
            for(int l = 0; l < j; l++)
            {
                element = afile1[l];
                if(element.isDirectory())
                {
                    classes.addAll(getClassesUnder((new StringBuilder()).append(aPath).append(File.separatorChar).append(element.getName()).toString(), (new StringBuilder()).append(prefix).append(element.getName()).append('.').toString()));
                } else
                {
                    String fileName = element.getName();
                    if(fileName.endsWith(".class"))
                        classes.add((new StringBuilder()).append(prefix).append(fileName.substring(0, fileName.lastIndexOf(".class"))).toString());
                    else
                    if(fileName.endsWith(".jimple"))
                        classes.add((new StringBuilder()).append(prefix).append(fileName.substring(0, fileName.lastIndexOf(".jimple"))).toString());
                    else
                    if(fileName.endsWith(".java"))
                        classes.add((new StringBuilder()).append(prefix).append(fileName.substring(0, fileName.lastIndexOf(".java"))).toString());
                    else
                    if(fileName.endsWith(".dex"))
                        try
                        {
                            soot.dexpler.DexFileProvider.DexContainer dex;
                            for(Iterator iterator3 = DexFileProvider.v().getDexFromSource(element).iterator(); iterator3.hasNext(); classes.addAll(DexClassProvider.classesOfDex(dex.getBase().getDexFile())))
                                dex = (soot.dexpler.DexFileProvider.DexContainer)iterator3.next();

                        }
                        catch(IOException e)
                        {
                            logger.debug(e.getMessage());
                        }
                }
            }

        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Invalid class source type ").append(cst).append(" for ").append(aPath).toString());
        }
_L3:
        return classes;
    }

    public String getFileNameFor(SootClass c, int rep)
    {
        if(rep == 12)
            return null;
        StringBuilder b = new StringBuilder();
        if(!Options.v().output_jar())
            b.append(getOutputDir());
        if(b.length() > 0 && b.charAt(b.length() - 1) != File.separatorChar)
            b.append(File.separatorChar);
        switch(rep)
        {
        case 15: // '\017'
            return getDavaFilenameFor(c, b);

        case 14: // '\016'
            b.append(c.getName().replace('.', File.separatorChar));
            break;

        case 16: // '\020'
            b.append(c.getName().replace('.', '_'));
            b.append("_Maker");
            break;

        default:
            if((rep == 1 || rep == 3) && Options.v().hierarchy_dirs())
                b.append(c.getName().replace('.', File.separatorChar));
            else
                b.append(c.getName());
            break;
        }
        b.append(getExtensionFor(rep));
        return b.toString();
    }

    private String getDavaFilenameFor(SootClass c, StringBuilder b)
    {
        b.append("dava").append(File.separatorChar);
        ensureDirectoryExists(new File((new StringBuilder()).append(b.toString()).append("classes").toString()));
        b.append("src").append(File.separatorChar);
        String fixedPackageName = c.getJavaPackageName();
        if(!fixedPackageName.isEmpty())
            b.append(fixedPackageName.replace('.', File.separatorChar)).append(File.separatorChar);
        ensureDirectoryExists(new File(b.toString()));
        b.append(c.getShortJavaStyleName()).append(".java");
        return b.toString();
    }

    public Set classesInDynamicPackage(String str)
    {
        HashSet set = new HashSet(0);
        StringTokenizer strtok = new StringTokenizer(Scene.v().getSootClassPath(), File.pathSeparator);
        do
        {
            if(!strtok.hasMoreTokens())
                break;
            String path = strtok.nextToken();
            if(getClassSourceType(path) == ClassSourceType.directory)
            {
                StringBuilder sb = getClassesUnder(path).iterator();
                do
                {
                    if(!sb.hasNext())
                        break;
                    String filename = (String)sb.next();
                    if(filename.startsWith(str))
                        set.add(filename);
                } while(true);
                sb = new StringBuilder(path);
                sb.append(File.separatorChar);
                StringTokenizer tok = new StringTokenizer(str, ".");
                do
                {
                    if(!tok.hasMoreTokens())
                        break;
                    sb.append(tok.nextToken());
                    if(tok.hasMoreTokens())
                        sb.append(File.separatorChar);
                } while(true);
                tok = getClassesUnder(sb.toString()).iterator();
                while(tok.hasNext()) 
                {
                    String string = (String)tok.next();
                    set.add((new StringBuilder()).append(str).append('.').append(string).toString());
                }
            }
        } while(true);
        return set;
    }

    public String getExtensionFor(int rep)
    {
        switch(rep)
        {
        case 5: // '\005'
            return ".baf";

        case 6: // '\006'
            return ".b";

        case 1: // '\001'
            return ".jimple";

        case 2: // '\002'
            return ".jimp";

        case 3: // '\003'
            return ".shimple";

        case 4: // '\004'
            return ".shimp";

        case 8: // '\b'
            return ".grimp";

        case 7: // '\007'
            return ".grimple";

        case 14: // '\016'
            return ".class";

        case 15: // '\017'
            return ".java";

        case 13: // '\r'
            return ".jasmin";

        case 9: // '\t'
            return ".xml";

        case 16: // '\020'
            return ".java";

        case 17: // '\021'
            return ".asm";

        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        default:
            throw new RuntimeException();
        }
    }

    public String getOutputDir()
    {
        String output_dir = Options.v().output_dir();
        File dir;
        if(output_dir.isEmpty())
        {
            dir = new File("sootOutput");
        } else
        {
            dir = new File(output_dir);
            if(dir.getPath().endsWith(".jar"))
            {
                dir = dir.getParentFile();
                if(dir == null)
                    dir = new File("");
            }
        }
        ensureDirectoryExists(dir);
        return dir.getPath();
    }

    public String getOutputJarName()
    {
        if(!Options.v().output_jar())
            return "";
        String output_dir = Options.v().output_dir();
        File dir;
        if(output_dir.isEmpty())
        {
            dir = new File("sootOutput/out.jar");
        } else
        {
            dir = new File(output_dir);
            if(!dir.getPath().endsWith(".jar"))
                dir = new File(dir.getPath(), "out.jar");
        }
        ensureDirectoryExists(dir.getParentFile());
        return dir.getPath();
    }

    public IFoundFile lookupInClassPath(String fileName)
    {
        for(Iterator iterator = classPath.iterator(); iterator.hasNext();)
        {
            String dir = (String)iterator.next();
            IFoundFile ret = null;
            ClassSourceType cst = getClassSourceType(dir);
            if(cst == ClassSourceType.zip || cst == ClassSourceType.jar)
                ret = lookupInArchive(dir, fileName);
            else
            if(cst == ClassSourceType.directory)
                ret = lookupInDir(dir, fileName);
            if(ret != null)
                return ret;
        }

        return null;
    }

    protected IFoundFile lookupInDir(String dir, String fileName)
    {
        File f = new File(dir, fileName);
        return !f.exists() || !f.canRead() ? null : new FoundFile(f);
    }

    protected IFoundFile lookupInArchive(String archivePath, String fileName)
    {
        Set entryNames = null;
        try
        {
            entryNames = (Set)archivePathToEntriesCache.get(archivePath);
        }
        catch(Exception e)
        {
            throw new RuntimeException((new StringBuilder()).append("Error: Failed to retrieve the archive entries list for the archive at path '").append(archivePath).append("'.").toString(), e);
        }
        return entryNames.contains(fileName) ? new FoundFile(archivePath, fileName) : null;
    }

    public String getSourceForClass(String className)
    {
        int i = className.indexOf('$');
        if(i > -1)
            return className.substring(0, i);
        else
            return className;
    }

    public Map dexClassIndex()
    {
        return dexClassIndex;
    }

    public void setDexClassIndex(Map index)
    {
        dexClassIndex = index;
    }

    public void extendClassPath(String newPathElement)
    {
        classPath = null;
        if(newPathElement.endsWith(".dex") || newPathElement.endsWith(".apk") || newPathElement.endsWith(".exe") || newPathElement.endsWith(".dll"))
        {
            Set dexClassPathExtensions = this.dexClassPathExtensions;
            if(dexClassPathExtensions == null)
            {
                dexClassPathExtensions = new HashSet();
                this.dexClassPathExtensions = dexClassPathExtensions;
            }
            this.dexClassPathExtensions.add(newPathElement);
        }
    }

    public Set getDexClassPathExtensions()
    {
        return dexClassPathExtensions;
    }

    public void clearDexClassPathExtensions()
    {
        dexClassPathExtensions = null;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/SourceLocator);
    protected final Set additionalClassLoaders = new HashSet();
    protected List classProviders;
    protected List classPath;
    protected List sourcePath;
    protected boolean java9Mode;
    private Set dexClassPathExtensions;
    private Map dexClassIndex;
    private static final int PATH_CACHE_CAPACITY = 0x186a0;
    final SharedZipFileCacheWrapper archivePathToZip = new SharedZipFileCacheWrapper(5, 0x186a0);
    protected final LoadingCache pathToSourceType = CacheBuilder.newBuilder().initialCapacity(5).maximumSize(0x186a0L).concurrencyLevel(Runtime.getRuntime().availableProcessors()).build(new CacheLoader() {

        public ClassSourceType load(String path)
            throws Exception
        {
            File f = new File(path);
            if(!f.exists() && !Options.v().ignore_classpath_errors())
                throw new Exception((new StringBuilder()).append("Error: The path '").append(path).append("' does not exist.").toString());
            if(!f.canRead() && !Options.v().ignore_classpath_errors())
                throw new Exception((new StringBuilder()).append("Error: The path '").append(path).append("' exists but is not readable.").toString());
            if(f.isFile())
            {
                String s = path.substring(path.length() - 4);
                byte byte0 = -1;
                switch(s.hashCode())
                {
                case 1490995: 
                    if(s.equals(".zip"))
                        byte0 = 0;
                    break;

                case 1475373: 
                    if(s.equals(".jar"))
                        byte0 = 1;
                    break;

                case 1469737: 
                    if(s.equals(".dex"))
                        byte0 = 2;
                    break;

                case 1471268: 
                    if(s.equals(".exe"))
                        byte0 = 3;
                    break;

                case 1469942: 
                    if(s.equals(".dll"))
                        byte0 = 4;
                    break;
                }
                switch(byte0)
                {
                case 0: // '\0'
                    return ClassSourceType.zip;

                case 1: // '\001'
                    return ClassSourceType.jar;

                case 2: // '\002'
                    return ClassSourceType.dex;

                case 3: // '\003'
                    return ClassSourceType.exe;

                case 4: // '\004'
                    return ClassSourceType.dll;
                }
                return Scene.isApk(new File(path)) ? ClassSourceType.apk : ClassSourceType.unknown;
            }
            if(f.isDirectory())
                return ClassSourceType.directory;
            else
                throw new Exception((new StringBuilder()).append("Error: The path '").append(path).append("' is neither file nor directory.").toString());
        }

        public volatile Object load(Object obj)
            throws Exception
        {
            return load((String)obj);
        }

        final SourceLocator this$0;

            
            {
                this.this$0 = SourceLocator.this;
                super();
            }
    }
);
    protected final LoadingCache archivePathToEntriesCache = CacheBuilder.newBuilder().initialCapacity(5).maximumSize(0x186a0L).softValues().concurrencyLevel(Runtime.getRuntime().availableProcessors()).build(new CacheLoader() {

        public Set load(String archivePath)
            throws Exception
        {
            SharedCloseable archive;
            Throwable throwable;
            archive = archivePathToZip.getRef(archivePath);
            throwable = null;
            Set set;
            try
            {
                Set ret = new HashSet();
                for(Enumeration it = ((ZipFile)archive.get()).entries(); it.hasMoreElements(); ret.add(((ZipEntry)it.nextElement()).getName()));
                set = Collections.unmodifiableSet(ret);
            }
            catch(Throwable throwable1)
            {
                throwable = throwable1;
                throw throwable1;
            }
            if(archive != null)
                if(throwable != null)
                    try
                    {
                        archive.close();
                    }
                    catch(Throwable throwable2)
                    {
                        throwable.addSuppressed(throwable2);
                    }
                else
                    archive.close();
            return set;
            Exception exception;
            exception;
            if(archive != null)
                if(throwable != null)
                    try
                    {
                        archive.close();
                    }
                    catch(Throwable throwable3)
                    {
                        throwable.addSuppressed(throwable3);
                    }
                else
                    archive.close();
            throw exception;
        }

        public volatile Object load(Object obj)
            throws Exception
        {
            return load((String)obj);
        }

        final SourceLocator this$0;

            
            {
                this.this$0 = SourceLocator.this;
                super();
            }
    }
);

}
