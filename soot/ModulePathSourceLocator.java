// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModulePathSourceLocator.java

package soot;

import com.google.common.base.Optional;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.asm.AsmModuleClassProvider;
import soot.util.Chain;

// Referenced classes of package soot:
//            SourceLocator, SootClass, ClassProvider, CompilationDeathException, 
//            SootModuleInfo, FoundFile, IFoundFile, G, 
//            ModuleUtil, ModuleScene, JavaClassProvider, SootModuleResolver, 
//            Scene, Singletons, ClassSource

public class ModulePathSourceLocator extends SourceLocator
{
    private static class Patterns
    {

        static final Pattern VERSION = Pattern.compile("-(\\d+(\\.|$))");
        static final Pattern ALPHA_NUM = Pattern.compile("[^A-Za-z0-9]");
        static final Pattern REPEATING_DOTS = Pattern.compile("(\\.)(\\1)+");
        static final Pattern LEADING_DOTS = Pattern.compile("^\\.");
        static final Pattern TRAILING_DOTS = Pattern.compile("\\.$");


        private Patterns()
        {
        }
    }


    public ModulePathSourceLocator(Singletons.Global g)
    {
        super(g);
        nextPathEntry = 0;
    }

    public static ModulePathSourceLocator v()
    {
        return G.v().soot_ModulePathSourceLocator();
    }

    public ClassSource getClassSource(String className)
    {
        ModuleUtil.ModuleClassNameWrapper wrapper = ModuleUtil.v().makeWrapper(className);
        return getClassSource(wrapper.getClassName(), wrapper.getModuleNameOptional());
    }

    public ClassSource getClassSource(String className, Optional moduleName)
    {
        Set classesToLoad = this.classesToLoad;
        if(classesToLoad == null)
        {
            classesToLoad = new HashSet(ModuleScene.v().getBasicClasses());
            SootClass c;
            for(Iterator iterator = ModuleScene.v().getApplicationClasses().iterator(); iterator.hasNext(); classesToLoad.add(c.getName()))
                c = (SootClass)iterator.next();

            this.classesToLoad = classesToLoad;
        }
        if(modulePath == null)
            modulePath = explodeModulePath(ModuleScene.v().getSootModulePath());
        if(classProviders == null)
            setupClassProviders();
        JavaClassProvider.JarException ex = null;
        String searchFor = moduleName.isPresent() ? (new StringBuilder()).append((String)moduleName.get()).append(':').append(className).toString() : className;
        Iterator iterator1 = classProviders.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            ClassProvider cp = (ClassProvider)iterator1.next();
            try
            {
                ClassSource ret = cp.find(searchFor);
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
        else
            return null;
    }

    public static List explodeModulePath(String classPath)
    {
        List ret = new ArrayList();
        for(StringTokenizer tokenizer = new StringTokenizer(classPath, File.pathSeparator); tokenizer.hasMoreTokens();)
        {
            String originalDir = tokenizer.nextToken();
            try
            {
                String canonicalDir = (new File(originalDir)).getCanonicalPath();
                if("VIRTUAL_FS_FOR_JDK".equals(originalDir))
                    canonicalDir = "jrt:/";
                ret.add(canonicalDir);
            }
            catch(IOException e)
            {
                throw new CompilationDeathException((new StringBuilder()).append("Couldn't resolve classpath entry ").append(originalDir).append(": ").append(e).toString());
            }
        }

        return ret;
    }

    public void additionalClassLoader(ClassLoader c)
    {
        additionalClassLoaders.add(c);
    }

    public List classPath()
    {
        return modulePath;
    }

    public void invalidateClassPath()
    {
        modulePath = null;
        super.invalidateClassPath();
    }

    public List sourcePath()
    {
        List sourcePath = this.sourcePath;
        if(sourcePath == null)
        {
            sourcePath = new ArrayList();
            Iterator iterator = modulePath.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                String dir = (String)iterator.next();
                SourceLocator.ClassSourceType cst = getClassSourceType(dir);
                if(cst != SourceLocator.ClassSourceType.apk && cst != SourceLocator.ClassSourceType.jar && cst != SourceLocator.ClassSourceType.zip)
                    sourcePath.add(dir);
            } while(true);
            this.sourcePath = sourcePath;
        }
        return sourcePath;
    }

    public List getClassesUnder(String aPath)
    {
        List classes = new ArrayList();
        for(Iterator iterator = getClassUnderModulePath(aPath).entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Iterator iterator1 = ((List)entry.getValue()).iterator();
            while(iterator1.hasNext()) 
            {
                String className = (String)iterator1.next();
                classes.add((new StringBuilder()).append((String)entry.getKey()).append(':').append(className).toString());
            }
        }

        return classes;
    }

    public Map getClassUnderModulePath(String aPath)
    {
        static class _cls2
        {

            static final int $SwitchMap$soot$SourceLocator$ClassSourceType[];

            static 
            {
                $SwitchMap$soot$SourceLocator$ClassSourceType = new int[SourceLocator.ClassSourceType.values().length];
                try
                {
                    $SwitchMap$soot$SourceLocator$ClassSourceType[SourceLocator.ClassSourceType.jrt.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$SourceLocator$ClassSourceType[SourceLocator.ClassSourceType.unknown.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$SourceLocator$ClassSourceType[SourceLocator.ClassSourceType.jar.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$SourceLocator$ClassSourceType[SourceLocator.ClassSourceType.zip.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$SourceLocator$ClassSourceType[SourceLocator.ClassSourceType.directory.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
            }
        }

        Path path;
        switch(_cls2..SwitchMap.soot.SourceLocator.ClassSourceType[getClassSourceType(aPath).ordinal()])
        {
        case 1: // '\001'
            path = getRootModulesPathOfJDK();
            break;

        case 2: // '\002'
            path = null;
            break;

        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        default:
            path = Paths.get(aPath, new String[0]);
            break;
        }
        if(classProviders == null)
            setupClassProviders();
        if(path == null)
            throw new RuntimeException((new StringBuilder()).append("[Error] The path ").append(aPath).append("is not a valid path.").toString());
        BasicFileAttributes attrs = null;
        try
        {
            attrs = Files.readAttributes(path, java/nio/file/attribute/BasicFileAttributes, new LinkOption[0]);
        }
        catch(IOException e)
        {
            logger.debug(e.getMessage(), e);
        }
        if(!$assertionsDisabled && attrs == null)
            throw new AssertionError();
        Map mapModuleClasses = new HashMap();
        if(attrs.isDirectory())
        {
            if(!Files.exists(path.resolve("module-info.class"), new LinkOption[0]))
                mapModuleClasses.putAll(discoverModulesIn(path));
            else
                mapModuleClasses.putAll(buildModuleForExplodedModule(path));
        } else
        if(attrs.isRegularFile() && path.getFileName().toString().endsWith(".jar"))
            mapModuleClasses.putAll(buildModuleForJar(path));
        return mapModuleClasses;
    }

    public static Path getRootModulesPathOfJDK()
    {
        Path p = Paths.get(URI.create("jrt:/"));
        if(p.endsWith("modules"))
            return p;
        else
            return p.resolve("modules");
    }

    private Map discoverModulesIn(Path path)
    {
        Map mapModuleClasses = new HashMap();
        DirectoryStream stream;
        Throwable throwable;
        stream = Files.newDirectoryStream(path);
        throwable = null;
        try
        {
            Iterator iterator = stream.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Path entry = (Path)iterator.next();
                BasicFileAttributes attrs;
                try
                {
                    attrs = Files.readAttributes(entry, java/nio/file/attribute/BasicFileAttributes, new LinkOption[0]);
                }
                catch(NoSuchFileException ignore)
                {
                    continue;
                }
                if(attrs.isDirectory())
                {
                    if(Files.exists(entry.resolve("module-info.class"), new LinkOption[0]))
                        mapModuleClasses.putAll(buildModuleForExplodedModule(entry));
                } else
                if(attrs.isRegularFile() && entry.getFileName().toString().endsWith(".jar"))
                    mapModuleClasses.putAll(buildModuleForJar(entry));
            } while(true);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(stream != null)
            if(throwable != null)
                try
                {
                    stream.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                stream.close();
        break MISSING_BLOCK_LABEL_262;
        Exception exception;
        exception;
        if(stream != null)
            if(throwable != null)
                try
                {
                    stream.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                stream.close();
        throw exception;
        IOException e;
        e;
        logger.debug(e.getMessage(), e);
        return mapModuleClasses;
    }

    private Map buildModuleForJar(Path jar)
    {
        Map moduleClassMap = new HashMap();
        FileSystem zipFileSystem;
        Throwable throwable;
        zipFileSystem = FileSystems.newFileSystem(jar, getClass().getClassLoader());
        throwable = null;
        SootModuleInfo moduleInfo;
        String moduleName;
        Map map;
        Path mi = zipFileSystem.getPath("module-info.class", new String[0]);
        if(Files.exists(mi, new LinkOption[0]))
        {
            FoundFile foundFile = new FoundFile(mi);
            Iterator iterator = classProviders.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                ClassProvider cp = (ClassProvider)iterator.next();
                if(cp instanceof AsmModuleClassProvider)
                {
                    String moduleName = ((AsmModuleClassProvider)cp).getModuleName(foundFile);
                    SootModuleInfo moduleInfo = (SootModuleInfo)SootModuleResolver.v().makeClassRef("module-info", Optional.of(moduleName));
                    moduleNameToPath.put(moduleName, jar);
                    List classesInJar = super.getClassesUnder(jar.toAbsolutePath().toString());
                    Iterator iterator2 = classesInJar.iterator();
                    do
                    {
                        if(!iterator2.hasNext())
                            break;
                        String foundClass = (String)iterator2.next();
                        int index = foundClass.lastIndexOf('.');
                        if(index > 0)
                            moduleInfo.addModulePackage(foundClass.substring(0, index));
                    } while(true);
                    moduleClassMap.put(moduleName, classesInJar);
                }
            } while(true);
            break MISSING_BLOCK_LABEL_474;
        }
        moduleName = createModuleNameForAutomaticModule(jar.getFileName().toString());
        if(!ModuleScene.v().containsClass("module-info", Optional.of(moduleName)))
        {
            moduleInfo = new SootModuleInfo("module-info", moduleName, true);
            Scene.v().addClass(moduleInfo);
            moduleInfo.setApplicationClass();
            break MISSING_BLOCK_LABEL_362;
        }
        moduleInfo = (SootModuleInfo)ModuleScene.v().getSootClass("module-info", Optional.of(moduleName));
        if(moduleInfo.resolvingLevel() == 0)
            break MISSING_BLOCK_LABEL_362;
        map = moduleClassMap;
        if(zipFileSystem != null)
            if(throwable != null)
                try
                {
                    zipFileSystem.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                zipFileSystem.close();
        return map;
        try
        {
            List classesInJar = super.getClassesUnder(jar.toAbsolutePath().toString());
            Iterator iterator1 = classesInJar.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                String foundClass = (String)iterator1.next();
                int index = foundClass.lastIndexOf('.');
                if(index > 0)
                    moduleInfo.addModulePackage(foundClass.substring(0, index));
            } while(true);
            moduleInfo.setResolvingLevel(3);
            moduleInfo.setAutomaticModule(true);
            moduleNameToPath.put(moduleName, jar);
            moduleClassMap.put(moduleName, classesInJar);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(zipFileSystem != null)
            if(throwable != null)
                try
                {
                    zipFileSystem.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                zipFileSystem.close();
        break MISSING_BLOCK_LABEL_572;
        Exception exception;
        exception;
        if(zipFileSystem != null)
            if(throwable != null)
                try
                {
                    zipFileSystem.close();
                }
                catch(Throwable throwable4)
                {
                    throwable.addSuppressed(throwable4);
                }
            else
                zipFileSystem.close();
        throw exception;
        IOException e;
        e;
        logger.debug(e.getMessage(), e);
        return moduleClassMap;
    }

    private String createModuleNameForAutomaticModule(String filename)
    {
        int i = filename.lastIndexOf(File.separatorChar);
        if(i != -1)
            filename = filename.substring(i + 1);
        String moduleName = filename.substring(0, filename.length() - 4);
        Matcher matcher = Patterns.VERSION.matcher(moduleName);
        if(matcher.find())
            moduleName = moduleName.substring(0, matcher.start());
        moduleName = Patterns.ALPHA_NUM.matcher(moduleName).replaceAll(".");
        moduleName = Patterns.REPEATING_DOTS.matcher(moduleName).replaceAll(".");
        int len = moduleName.length();
        if(len > 0 && moduleName.charAt(0) == '.')
            moduleName = Patterns.LEADING_DOTS.matcher(moduleName).replaceAll("");
        len = moduleName.length();
        if(len > 0 && moduleName.charAt(len - 1) == '.')
            moduleName = Patterns.TRAILING_DOTS.matcher(moduleName).replaceAll("");
        return moduleName;
    }

    private Map buildModuleForExplodedModule(Path dir)
    {
        Map moduleClassesMap = new HashMap();
        Path mi = dir.resolve("module-info.class");
        Iterator iterator = classProviders.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ClassProvider cp = (ClassProvider)iterator.next();
            if(cp instanceof AsmModuleClassProvider)
            {
                String moduleName = ((AsmModuleClassProvider)cp).getModuleName(new FoundFile(mi));
                SootModuleInfo moduleInfo = (SootModuleInfo)SootModuleResolver.v().makeClassRef("module-info", Optional.of(moduleName));
                moduleNameToPath.put(moduleName, dir);
                List classes = getClassesUnderDirectory(dir);
                Iterator iterator1 = classes.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    String foundClass = (String)iterator1.next();
                    int index = foundClass.lastIndexOf('.');
                    if(index > 0)
                        moduleInfo.addModulePackage(foundClass.substring(0, index));
                } while(true);
                moduleClassesMap.put(moduleName, classes);
            }
        } while(true);
        return moduleClassesMap;
    }

    public Set classesInDynamicPackage(String str)
    {
        HashSet set = new HashSet(0);
        for(StringTokenizer strtok = new StringTokenizer(ModuleScene.v().getSootModulePath(), File.pathSeparator); strtok.hasMoreTokens();)
        {
            String path = strtok.nextToken();
            StringBuilder sb = super.getClassesUnder(path).iterator();
            do
            {
                if(!sb.hasNext())
                    break;
                String filename = (String)sb.next();
                if(filename.startsWith(str))
                    set.add(filename);
            } while(true);
            sb = new StringBuilder(path);
            sb.append(File.pathSeparatorChar);
            StringTokenizer tok = new StringTokenizer(str, ".");
            do
            {
                if(!tok.hasMoreTokens())
                    break;
                sb.append(tok.nextToken());
                if(tok.hasMoreTokens())
                    sb.append(File.pathSeparatorChar);
            } while(true);
            tok = super.getClassesUnder(sb.toString()).iterator();
            while(tok.hasNext()) 
            {
                String string = (String)tok.next();
                set.add((new StringBuilder()).append(str).append('.').append(string).toString());
            }
        }

        return set;
    }

    public IFoundFile lookupInClassPath(String fileName)
    {
        return lookUpInModulePath(fileName);
    }

    private SourceLocator.ClassSourceType getClassSourceType(Path path)
    {
        if(path.toUri().toString().startsWith("jrt:/"))
            return SourceLocator.ClassSourceType.jrt;
        else
            return super.getClassSourceType(path.toAbsolutePath().toString());
    }

    protected SourceLocator.ClassSourceType getClassSourceType(String path)
    {
        if(path.startsWith("jrt:/"))
            return SourceLocator.ClassSourceType.jrt;
        else
            return super.getClassSourceType(path);
    }

    public IFoundFile lookUpInModulePath(String fileName)
    {
        String moduleAndClassName[] = fileName.split(":");
        String className = moduleAndClassName[moduleAndClassName.length - 1];
        String moduleName = moduleAndClassName[0];
        if(className.isEmpty() || moduleName.isEmpty())
            throw new RuntimeException("No module given!");
        Path foundModulePath = discoverModule(moduleName);
        if(foundModulePath == null)
            return null;
        String uriString = foundModulePath.toUri().toString();
        String dir = uriString.startsWith("jrt:/") ? uriString : foundModulePath.toAbsolutePath().toString();
        SourceLocator.ClassSourceType cst = getClassSourceType(foundModulePath);
        if(null != cst)
            switch(_cls2..SwitchMap.soot.SourceLocator.ClassSourceType[cst.ordinal()])
            {
            case 3: // '\003'
            case 4: // '\004'
                return lookupInArchive(dir, className);

            case 5: // '\005'
                return lookupInDir(dir, className);

            case 1: // '\001'
                return lookUpInVirtualFileSystem(dir, className);
            }
        return null;
    }

    private Path discoverModule(String moduleName)
    {
        Path pathToModule = (Path)moduleNameToPath.get(moduleName);
        if(pathToModule != null)
            return pathToModule;
        while(nextPathEntry < modulePath.size()) 
        {
            getClassUnderModulePath((String)modulePath.get(nextPathEntry));
            nextPathEntry++;
            pathToModule = (Path)moduleNameToPath.get(moduleName);
            if(pathToModule != null)
                return pathToModule;
        }
        return null;
    }

    protected IFoundFile lookupInDir(String dir, String fileName)
    {
        Path dirPath = Paths.get(dir, new String[0]);
        Path foundFile = dirPath.resolve(fileName);
        if(foundFile != null && Files.isRegularFile(foundFile, new LinkOption[0]))
            return new FoundFile(foundFile);
        else
            return null;
    }

    protected IFoundFile lookupInArchive(String archivePath, String fileName)
    {
        Path archive = Paths.get(archivePath, new String[0]);
        FileSystem zipFileSystem;
        Throwable throwable;
        zipFileSystem = FileSystems.newFileSystem(archive, getClass().getClassLoader());
        throwable = null;
        Object obj;
        Path entry = zipFileSystem.getPath(fileName, new String[0]);
        if(entry != null && Files.isRegularFile(entry, new LinkOption[0]))
            break MISSING_BLOCK_LABEL_95;
        obj = null;
        if(zipFileSystem != null)
            if(throwable != null)
                try
                {
                    zipFileSystem.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                zipFileSystem.close();
        return ((IFoundFile) (obj));
        try
        {
            obj = new FoundFile(archive.toAbsolutePath().toString(), fileName);
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(zipFileSystem != null)
            if(throwable != null)
                try
                {
                    zipFileSystem.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                zipFileSystem.close();
        return ((IFoundFile) (obj));
        Exception exception;
        exception;
        if(zipFileSystem != null)
            if(throwable != null)
                try
                {
                    zipFileSystem.close();
                }
                catch(Throwable throwable4)
                {
                    throwable.addSuppressed(throwable4);
                }
            else
                zipFileSystem.close();
        throw exception;
        IOException e;
        e;
        throw new RuntimeException((new StringBuilder()).append("Caught IOException ").append(e).append(" looking in archive file ").append(archivePath).append(" for file ").append(fileName).toString());
    }

    public IFoundFile lookUpInVirtualFileSystem(String archivePath, String fileName)
    {
        Path foundFile = Paths.get(URI.create(archivePath)).resolve(fileName);
        if(foundFile != null && Files.isRegularFile(foundFile, new LinkOption[0]))
            return new FoundFile(foundFile);
        else
            return null;
    }

    protected void setupClassProviders()
    {
        LinkedList classProviders = new LinkedList();
        classProviders.add(new AsmModuleClassProvider());
        this.classProviders = classProviders;
    }

    private List getClassesUnderDirectory(final Path aPath)
    {
        SourceLocator.ClassSourceType cst = getClassSourceType(aPath);
        if(cst != SourceLocator.ClassSourceType.directory && cst != SourceLocator.ClassSourceType.jrt)
            throw new RuntimeException("Invalid class source type");
        final List classes = new ArrayList();
        FileVisitor fileVisitor = new FileVisitor() {

            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs)
                throws IOException
            {
                return FileVisitResult.CONTINUE;
            }

            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs)
                throws IOException
            {
                String fileName = aPath.relativize(file).toString().replace(file.getFileSystem().getSeparator(), ".");
                if(fileName.endsWith(".class"))
                    classes.add(fileName.substring(0, fileName.lastIndexOf(".class")));
                else
                if(fileName.endsWith(".jimple"))
                    classes.add(fileName.substring(0, fileName.lastIndexOf(".jimple")));
                else
                if(fileName.endsWith(".java"))
                    classes.add(fileName.substring(0, fileName.lastIndexOf(".java")));
                return FileVisitResult.CONTINUE;
            }

            public FileVisitResult visitFileFailed(Path file, IOException exc)
                throws IOException
            {
                return FileVisitResult.CONTINUE;
            }

            public FileVisitResult postVisitDirectory(Path dir, IOException exc)
                throws IOException
            {
                return FileVisitResult.CONTINUE;
            }

            public volatile FileVisitResult postVisitDirectory(Object obj, IOException ioexception)
                throws IOException
            {
                return postVisitDirectory((Path)obj, ioexception);
            }

            public volatile FileVisitResult visitFileFailed(Object obj, IOException ioexception)
                throws IOException
            {
                return visitFileFailed((Path)obj, ioexception);
            }

            public volatile FileVisitResult visitFile(Object obj, BasicFileAttributes basicfileattributes)
                throws IOException
            {
                return visitFile((Path)obj, basicfileattributes);
            }

            public volatile FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicfileattributes)
                throws IOException
            {
                return preVisitDirectory((Path)obj, basicfileattributes);
            }

            final Path val$aPath;
            final List val$classes;
            final ModulePathSourceLocator this$0;

            
            {
                this.this$0 = ModulePathSourceLocator.this;
                aPath = path;
                classes = list;
                super();
            }
        }
;
        try
        {
            Files.walkFileTree(aPath, fileVisitor);
        }
        catch(IOException e)
        {
            logger.debug(e.getMessage(), e);
        }
        return classes;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/ModulePathSourceLocator);
    public static final String DUMMY_CLASSPATH_JDK9_FS = "VIRTUAL_FS_FOR_JDK";
    private final HashMap moduleNameToPath = new HashMap();
    private Set classesToLoad;
    private List modulePath;
    private int nextPathEntry;
    static final boolean $assertionsDisabled = !soot/ModulePathSourceLocator.desiredAssertionStatus();

}
