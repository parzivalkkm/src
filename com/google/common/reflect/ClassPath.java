// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassPath.java

package com.google.common.reflect;

import com.google.common.base.*;
import com.google.common.collect.*;
import com.google.common.io.*;
import java.io.File;
import java.io.IOException;
import java.net.*;
import java.nio.charset.Charset;
import java.util.*;
import java.util.jar.*;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.reflect:
//            Reflection

public final class ClassPath
{
    static final class DefaultScanner extends Scanner
    {

        ImmutableSet getResources()
        {
            com.google.common.collect.ImmutableSet.Builder builder = ImmutableSet.builder();
            java.util.Map.Entry entry;
            for(Iterator iterator = resources.entries().iterator(); iterator.hasNext(); builder.add(ResourceInfo.of((String)entry.getValue(), (ClassLoader)entry.getKey())))
                entry = (java.util.Map.Entry)iterator.next();

            return builder.build();
        }

        protected void scanJarFile(ClassLoader classloader, JarFile file)
        {
            Enumeration entries = file.entries();
            do
            {
                if(!entries.hasMoreElements())
                    break;
                JarEntry entry = (JarEntry)entries.nextElement();
                if(!entry.isDirectory() && !entry.getName().equals("META-INF/MANIFEST.MF"))
                    resources.get(classloader).add(entry.getName());
            } while(true);
        }

        protected void scanDirectory(ClassLoader classloader, File directory)
            throws IOException
        {
            Set currentPath = new HashSet();
            currentPath.add(directory.getCanonicalFile());
            scanDirectory(directory, classloader, "", currentPath);
        }

        private void scanDirectory(File directory, ClassLoader classloader, String packagePrefix, Set currentPath)
            throws IOException
        {
            File files[] = directory.listFiles();
            if(files == null)
            {
                ClassPath.logger.warning((new StringBuilder()).append("Cannot read directory ").append(directory).toString());
                return;
            }
            File afile[] = files;
            int i = afile.length;
            for(int j = 0; j < i; j++)
            {
                File f = afile[j];
                String name = f.getName();
                if(f.isDirectory())
                {
                    File deref = f.getCanonicalFile();
                    if(currentPath.add(deref))
                    {
                        scanDirectory(deref, classloader, (new StringBuilder()).append(packagePrefix).append(name).append("/").toString(), currentPath);
                        currentPath.remove(deref);
                    }
                    continue;
                }
                String resourceName = (new StringBuilder()).append(packagePrefix).append(name).toString();
                if(!resourceName.equals("META-INF/MANIFEST.MF"))
                    resources.get(classloader).add(resourceName);
            }

        }

        private final SetMultimap resources = MultimapBuilder.hashKeys().linkedHashSetValues().build();

        DefaultScanner()
        {
        }
    }

    static abstract class Scanner
    {

        public final void scan(ClassLoader classloader)
            throws IOException
        {
            java.util.Map.Entry entry;
            for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = getClassPathEntries(classloader).entrySet().iterator(); unmodifiableiterator.hasNext(); scan((File)entry.getKey(), (ClassLoader)entry.getValue()))
                entry = (java.util.Map.Entry)unmodifiableiterator.next();

        }

        final void scan(File file, ClassLoader classloader)
            throws IOException
        {
            if(scannedUris.add(file.getCanonicalFile()))
                scanFrom(file, classloader);
        }

        protected abstract void scanDirectory(ClassLoader classloader, File file)
            throws IOException;

        protected abstract void scanJarFile(ClassLoader classloader, JarFile jarfile)
            throws IOException;

        private void scanFrom(File file, ClassLoader classloader)
            throws IOException
        {
            try
            {
                if(!file.exists())
                    return;
            }
            catch(SecurityException e)
            {
                ClassPath.logger.warning((new StringBuilder()).append("Cannot access ").append(file).append(": ").append(e).toString());
                return;
            }
            if(file.isDirectory())
                scanDirectory(classloader, file);
            else
                scanJar(file, classloader);
        }

        private void scanJar(File file, ClassLoader classloader)
            throws IOException
        {
            JarFile jarFile;
            try
            {
                jarFile = new JarFile(file);
            }
            catch(IOException e)
            {
                return;
            }
            File path;
            for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = getClassPathFromManifest(file, jarFile.getManifest()).iterator(); unmodifiableiterator.hasNext(); scan(path, classloader))
                path = (File)unmodifiableiterator.next();

            scanJarFile(classloader, jarFile);
            try
            {
                jarFile.close();
            }
            catch(IOException ioexception) { }
            break MISSING_BLOCK_LABEL_92;
            Exception exception;
            exception;
            try
            {
                jarFile.close();
            }
            catch(IOException ioexception1) { }
            throw exception;
        }

        static ImmutableSet getClassPathFromManifest(File jarFile, Manifest manifest)
        {
            if(manifest == null)
                return ImmutableSet.of();
            com.google.common.collect.ImmutableSet.Builder builder = ImmutableSet.builder();
            String classpathAttribute = manifest.getMainAttributes().getValue(java.util.jar.Attributes.Name.CLASS_PATH.toString());
            if(classpathAttribute != null)
            {
                Iterator iterator = ClassPath.CLASS_PATH_ATTRIBUTE_SEPARATOR.split(classpathAttribute).iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    String path = (String)iterator.next();
                    URL url;
                    try
                    {
                        url = getClassPathEntry(jarFile, path);
                    }
                    catch(MalformedURLException e)
                    {
                        ClassPath.logger.warning((new StringBuilder()).append("Invalid Class-Path entry: ").append(path).toString());
                        continue;
                    }
                    if(url.getProtocol().equals("file"))
                        builder.add(ClassPath.toFile(url));
                } while(true);
            }
            return builder.build();
        }

        static ImmutableMap getClassPathEntries(ClassLoader classloader)
        {
            LinkedHashMap entries = Maps.newLinkedHashMap();
            ClassLoader parent = classloader.getParent();
            if(parent != null)
                entries.putAll(getClassPathEntries(parent));
            com.google.common.collect.UnmodifiableIterator unmodifiableiterator = getClassLoaderUrls(classloader).iterator();
            do
            {
                if(!unmodifiableiterator.hasNext())
                    break;
                URL url = (URL)unmodifiableiterator.next();
                if(url.getProtocol().equals("file"))
                {
                    File file = ClassPath.toFile(url);
                    if(!entries.containsKey(file))
                        entries.put(file, classloader);
                }
            } while(true);
            return ImmutableMap.copyOf(entries);
        }

        private static ImmutableList getClassLoaderUrls(ClassLoader classloader)
        {
            if(classloader instanceof URLClassLoader)
                return ImmutableList.copyOf(((URLClassLoader)classloader).getURLs());
            if(classloader.equals(ClassLoader.getSystemClassLoader()))
                return parseJavaClassPath();
            else
                return ImmutableList.of();
        }

        static ImmutableList parseJavaClassPath()
        {
            com.google.common.collect.ImmutableList.Builder urls = ImmutableList.builder();
            for(Iterator iterator = Splitter.on(StandardSystemProperty.PATH_SEPARATOR.value()).split(StandardSystemProperty.JAVA_CLASS_PATH.value()).iterator(); iterator.hasNext();)
            {
                String entry = (String)iterator.next();
                try
                {
                    try
                    {
                        urls.add((new File(entry)).toURI().toURL());
                    }
                    catch(SecurityException e)
                    {
                        urls.add(new URL("file", null, (new File(entry)).getAbsolutePath()));
                    }
                }
                catch(MalformedURLException e)
                {
                    ClassPath.logger.log(Level.WARNING, (new StringBuilder()).append("malformed classpath entry: ").append(entry).toString(), e);
                }
            }

            return urls.build();
        }

        static URL getClassPathEntry(File jarFile, String path)
            throws MalformedURLException
        {
            return new URL(jarFile.toURI().toURL(), path);
        }

        private final Set scannedUris = Sets.newHashSet();

        Scanner()
        {
        }
    }

    public static final class ClassInfo extends ResourceInfo
    {

        public String getPackageName()
        {
            return Reflection.getPackageName(className);
        }

        public String getSimpleName()
        {
            int lastDollarSign = className.lastIndexOf('$');
            if(lastDollarSign != -1)
            {
                String innerClassName = className.substring(lastDollarSign + 1);
                return CharMatcher.digit().trimLeadingFrom(innerClassName);
            }
            String packageName = getPackageName();
            if(packageName.isEmpty())
                return className;
            else
                return className.substring(packageName.length() + 1);
        }

        public String getName()
        {
            return className;
        }

        public Class load()
        {
            try
            {
                return loader.loadClass(className);
            }
            catch(ClassNotFoundException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public String toString()
        {
            return className;
        }

        private final String className;


        ClassInfo(String resourceName, ClassLoader loader)
        {
            super(resourceName, loader);
            className = ClassPath.getClassName(resourceName);
        }
    }

    public static class ResourceInfo
    {

        static ResourceInfo of(String resourceName, ClassLoader loader)
        {
            if(resourceName.endsWith(".class"))
                return new ClassInfo(resourceName, loader);
            else
                return new ResourceInfo(resourceName, loader);
        }

        public final URL url()
        {
            URL url = loader.getResource(resourceName);
            if(url == null)
                throw new NoSuchElementException(resourceName);
            else
                return url;
        }

        public final ByteSource asByteSource()
        {
            return Resources.asByteSource(url());
        }

        public final CharSource asCharSource(Charset charset)
        {
            return Resources.asCharSource(url(), charset);
        }

        public final String getResourceName()
        {
            return resourceName;
        }

        public int hashCode()
        {
            return resourceName.hashCode();
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof ResourceInfo)
            {
                ResourceInfo that = (ResourceInfo)obj;
                return resourceName.equals(that.resourceName) && loader == that.loader;
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            return resourceName;
        }

        private final String resourceName;
        final ClassLoader loader;

        ResourceInfo(String resourceName, ClassLoader loader)
        {
            this.resourceName = (String)Preconditions.checkNotNull(resourceName);
            this.loader = (ClassLoader)Preconditions.checkNotNull(loader);
        }
    }


    private ClassPath(ImmutableSet resources)
    {
        this.resources = resources;
    }

    public static ClassPath from(ClassLoader classloader)
        throws IOException
    {
        DefaultScanner scanner = new DefaultScanner();
        scanner.scan(classloader);
        return new ClassPath(scanner.getResources());
    }

    public ImmutableSet getResources()
    {
        return resources;
    }

    public ImmutableSet getAllClasses()
    {
        return FluentIterable.from(resources).filter(com/google/common/reflect/ClassPath$ClassInfo).toSet();
    }

    public ImmutableSet getTopLevelClasses()
    {
        return FluentIterable.from(resources).filter(com/google/common/reflect/ClassPath$ClassInfo).filter(IS_TOP_LEVEL).toSet();
    }

    public ImmutableSet getTopLevelClasses(String packageName)
    {
        Preconditions.checkNotNull(packageName);
        com.google.common.collect.ImmutableSet.Builder builder = ImmutableSet.builder();
        com.google.common.collect.UnmodifiableIterator unmodifiableiterator = getTopLevelClasses().iterator();
        do
        {
            if(!unmodifiableiterator.hasNext())
                break;
            ClassInfo classInfo = (ClassInfo)unmodifiableiterator.next();
            if(classInfo.getPackageName().equals(packageName))
                builder.add(classInfo);
        } while(true);
        return builder.build();
    }

    public ImmutableSet getTopLevelClassesRecursive(String packageName)
    {
        Preconditions.checkNotNull(packageName);
        String packagePrefix = (new StringBuilder()).append(packageName).append('.').toString();
        com.google.common.collect.ImmutableSet.Builder builder = ImmutableSet.builder();
        com.google.common.collect.UnmodifiableIterator unmodifiableiterator = getTopLevelClasses().iterator();
        do
        {
            if(!unmodifiableiterator.hasNext())
                break;
            ClassInfo classInfo = (ClassInfo)unmodifiableiterator.next();
            if(classInfo.getName().startsWith(packagePrefix))
                builder.add(classInfo);
        } while(true);
        return builder.build();
    }

    static String getClassName(String filename)
    {
        int classNameEnd = filename.length() - ".class".length();
        return filename.substring(0, classNameEnd).replace('/', '.');
    }

    static File toFile(URL url)
    {
        Preconditions.checkArgument(url.getProtocol().equals("file"));
        try
        {
            return new File(url.toURI());
        }
        catch(URISyntaxException e)
        {
            return new File(url.getPath());
        }
    }

    private static final Logger logger = Logger.getLogger(com/google/common/reflect/ClassPath.getName());
    private static final Predicate IS_TOP_LEVEL = new Predicate() {

        public boolean apply(ClassInfo info)
        {
            return info.className.indexOf('$') == -1;
        }

        public volatile boolean apply(Object obj)
        {
            return apply((ClassInfo)obj);
        }

    }
;
    private static final Splitter CLASS_PATH_ATTRIBUTE_SEPARATOR = Splitter.on(" ").omitEmptyStrings();
    private static final String CLASS_FILE_NAME_EXTENSION = ".class";
    private final ImmutableSet resources;



}
