// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLSummaryProvider.java

package soot.jimple.infoflow.methodSummary.data.provider;

import java.io.*;
import java.net.*;
import java.nio.channels.ClosedChannelException;
import java.nio.file.*;
import java.nio.file.spi.FileSystemProvider;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.infoflow.methodSummary.data.summary.*;
import soot.jimple.infoflow.methodSummary.xml.MetaDataReader;
import soot.jimple.infoflow.methodSummary.xml.SummaryReader;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.provider:
//            IMethodSummaryProvider

public abstract class XMLSummaryProvider
    implements IMethodSummaryProvider
{

    protected XMLSummaryProvider()
    {
        metaDataReader = new MetaDataReader();
        summaries = createClassSummaries();
        loadedClasses = new HashSet();
        subsigMethodsWithSummaries = new HashSet();
    }

    protected ClassSummaries createClassSummaries()
    {
        return new ClassSummaries();
    }

    protected void loadSummariesFromFiles(List files, Consumer summaryLoader)
    {
        SummaryMetaData metadata = null;
        for(Iterator iterator = files.iterator(); iterator.hasNext();)
        {
            File f = (File)iterator.next();
            if(!f.exists())
                throw new RuntimeException((new StringBuilder()).append("Input file does not exist: ").append(f).toString());
            if(f.isFile())
                summaryLoader.accept(f);
            else
            if(f.isDirectory())
            {
                File filesInDir[] = f.listFiles(new FilenameFilter() {

                    public boolean accept(File dir, String name)
                    {
                        return name.toLowerCase().endsWith(".xml");
                    }

                    final XMLSummaryProvider this$0;

            
            {
                this.this$0 = XMLSummaryProvider.this;
                super();
            }
                }
);
                if(filesInDir == null)
                    throw new RuntimeException((new StringBuilder()).append("Could not get files in directory ").append(f).toString());
                File afile[] = filesInDir;
                int i = afile.length;
                int j = 0;
                while(j < i) 
                {
                    File f2 = afile[j];
                    if(f2.getName().equals("SummaryMetaData.xml"))
                    {
                        metadata = loadMetaDataFile(f2);
                        summaries.setMetaData(metadata);
                    } else
                    {
                        summaryLoader.accept(f2);
                    }
                    j++;
                }
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Invalid input file: ").append(f).toString());
            }
        }

        if(metadata != null)
            metadata.mergeHierarchyData(summaries);
    }

    protected void loadSummariesFromJAR(String folderInJar, Class parentClass, Consumer summaryLoader)
        throws URISyntaxException, IOException
    {
        SummaryMetaData metadata;
        Stream walk;
        Throwable throwable;
        metadata = null;
        Path path = getPathInJar(folderInJar, parentClass);
        walk = Files.walk(path, 1, new FileVisitOption[0]);
        throwable = null;
        try
        {
            Iterator it = walk.iterator();
            do
            {
                if(!it.hasNext())
                    break;
                Path classp = (Path)it.next();
                String name = getFileName(classp);
                if(name.endsWith(".xml"))
                    if(name.equals("SummaryMetaData.xml"))
                    {
                        metadata = loadMetaDataFile(classp);
                        summaries.setMetaData(metadata);
                    } else
                    {
                        summaryLoader.accept(classp);
                    }
            } while(true);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(walk != null)
            if(throwable != null)
                try
                {
                    walk.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                walk.close();
        break MISSING_BLOCK_LABEL_211;
        Exception exception;
        exception;
        if(walk != null)
            if(throwable != null)
                try
                {
                    walk.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                walk.close();
        throw exception;
        if(metadata != null)
            metadata.mergeHierarchyData(summaries);
        return;
    }

    protected SummaryMetaData loadMetaDataFile(File f)
    {
        Reader rdr;
        Throwable throwable;
        rdr = new InputStreamReader(new FileInputStream(f));
        throwable = null;
        SummaryMetaData summarymetadata;
        try
        {
            summarymetadata = metaDataReader.read(rdr);
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(rdr != null)
            if(throwable != null)
                try
                {
                    rdr.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                rdr.close();
        return summarymetadata;
        Exception exception;
        exception;
        if(rdr != null)
            if(throwable != null)
                try
                {
                    rdr.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                rdr.close();
        throw exception;
        Exception e;
        e;
        logger.error(String.format("An error occurred while loading the meta data of %s", new Object[] {
            f.getAbsolutePath()
        }));
        return null;
    }

    protected SummaryMetaData loadMetaDataFile(Path path)
    {
        if(hasLoadingErrors)
            break MISSING_BLOCK_LABEL_168;
        Reader rdr;
        Throwable throwable;
        rdr = new InputStreamReader(path.getFileSystem().provider().newInputStream(path, new OpenOption[0]));
        throwable = null;
        SummaryMetaData summarymetadata;
        try
        {
            summarymetadata = metaDataReader.read(rdr);
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(rdr != null)
            if(throwable != null)
                try
                {
                    rdr.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                rdr.close();
        return summarymetadata;
        Exception exception;
        exception;
        if(rdr != null)
            if(throwable != null)
                try
                {
                    rdr.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                rdr.close();
        throw exception;
        ClosedChannelException e;
        e;
        logger.error("Channel closed for path loading, ending summary loading.");
        hasLoadingErrors = true;
        break MISSING_BLOCK_LABEL_168;
        e;
        logger.error(String.format("An error occurred while loading the meta data of %s", new Object[] {
            path.toString()
        }));
        return null;
    }

    protected Path getPathInJar(String folderInJar, Class parentClass)
        throws URISyntaxException, IOException
    {
        URI uri = null;
        String jarRelativePath = folderInJar.startsWith("/") ? folderInJar : (new StringBuilder()).append("/").append(folderInJar).toString();
        URL resourceURL = parentClass.getResource(jarRelativePath);
        if(resourceURL == null)
        {
            logger.warn(String.format("Could not find folder %s in JAR, trying normal folder on disk...", new Object[] {
                folderInJar
            }));
            String classLocation = parentClass.getProtectionDomain().getCodeSource().getLocation().getPath();
            File classFile = new File(new URI((new StringBuilder()).append("file:///").append(classLocation).toString()));
            if(classFile.getCanonicalPath().endsWith((new StringBuilder()).append("build").append(File.separator).append("classes").toString()))
                classFile = classFile.getParentFile().getParentFile();
            classFile = new File(classFile, folderInJar);
            if(classFile.exists())
                uri = classFile.toURI();
        } else
        {
            uri = resourceURL.toURI();
        }
        if(uri == null)
            throw new RuntimeException(String.format("Could not find summaries in folder %s", new Object[] {
                folderInJar
            }));
        FileSystem fileSystem = null;
        Path path;
        if(uri.getScheme().equals("jar"))
        {
            try
            {
                fileSystem = FileSystems.getFileSystem(uri);
            }
            catch(FileSystemNotFoundException e)
            {
                fileSystem = FileSystems.newFileSystem(uri, Collections.emptyMap());
            }
            path = fileSystem.getPath(folderInJar, new String[0]);
        } else
        {
            path = Paths.get(uri);
        }
        return path;
    }

    protected String getFileName(Path path)
    {
        return path.getFileName().toString();
    }

    protected SummaryReader getSummaryReader()
    {
        return summaryReader;
    }

    public boolean supportsClass(String clazz)
    {
        return loadedClasses.contains(clazz);
    }

    public ClassSummaries getMethodFlows(Set classes, String methodSignature)
    {
        return summaries.filterForMethod(classes, methodSignature);
    }

    public ClassMethodSummaries getMethodFlows(String className, String methodSignature)
    {
        ClassMethodSummaries classSummaries = getClassSummaries(className);
        return classSummaries != null ? classSummaries.filterForMethod(methodSignature) : null;
    }

    protected ClassMethodSummaries getClassSummaries(String className)
    {
        ClassMethodSummaries classSummaries = summaries.getClassSummaries(className);
        return classSummaries;
    }

    protected void loadClass(Path path)
    {
        loadClass(fileToClass(getFileName(path)), path);
    }

    protected void loadClass(String clazz, Path path)
    {
        InputStream inputStream;
        Throwable throwable;
        inputStream = Files.newInputStream(path, new OpenOption[] {
            StandardOpenOption.READ
        });
        throwable = null;
        try
        {
            ClassMethodSummaries classSummaries = new ClassMethodSummaries(clazz);
            summaryReader.read(new InputStreamReader(inputStream), classSummaries);
            addMethodSummaries(classSummaries);
            onClassSummariesLoaded(clazz);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(inputStream != null)
            if(throwable != null)
                try
                {
                    inputStream.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                inputStream.close();
        break MISSING_BLOCK_LABEL_172;
        Exception exception;
        exception;
        if(inputStream != null)
            if(throwable != null)
                try
                {
                    inputStream.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                inputStream.close();
        throw exception;
        Exception e;
        e;
        LoggerFactory.getLogger(getClass()).error(String.format("An error occurred while loading the summary of %s", new Object[] {
            clazz
        }), e);
        hasLoadingErrors = true;
    }

    protected void loadClass(File f)
    {
        loadClass(fileToClass(f), f);
    }

    protected void loadClass(String clazz, File f)
    {
        try
        {
            ClassMethodSummaries classSummaries = new ClassMethodSummaries(clazz);
            summaryReader.read(f, classSummaries);
            addMethodSummaries(classSummaries);
            onClassSummariesLoaded(clazz);
        }
        catch(Exception e)
        {
            LoggerFactory.getLogger(getClass()).error(String.format("An error occurred while loading the summary of %s", new Object[] {
                clazz
            }), e);
            hasLoadingErrors = true;
        }
    }

    protected void onClassSummariesLoaded(String s)
    {
    }

    protected void addMethodSummaries(ClassMethodSummaries newSummaries)
    {
        addSubsigsForMethod(newSummaries.getMethodSummaries());
        summaries.merge(newSummaries);
        loadedClasses.add(newSummaries.getClassName());
    }

    protected void addSubsigsForMethod(MethodSummaries read)
    {
        MultiMap flows = read.getFlows();
        MultiMap clears = read.getClears();
        if(flows != null)
            subsigMethodsWithSummaries.addAll(flows.keySet());
        if(clears != null)
            subsigMethodsWithSummaries.addAll(clears.keySet());
    }

    public boolean hasLoadingErrors()
    {
        return hasLoadingErrors;
    }

    protected String fileToClass(File f)
    {
        return fileToClass(f.getName());
    }

    protected String fileToClass(String s)
    {
        int idx = s.lastIndexOf(".");
        if(idx >= 0)
        {
            String ext = s.substring(idx);
            if(ext.equals(".xml"))
                s = s.substring(0, idx);
        }
        return s;
    }

    public Set getSupportedClasses()
    {
        return loadedClasses;
    }

    public ClassSummaries getSummaries()
    {
        return summaries;
    }

    public ClassMethodSummaries getClassFlows(String className)
    {
        return summaries.getClassSummaries(className);
    }

    public boolean mayHaveSummaryForMethod(String subsig)
    {
        return subsigMethodsWithSummaries.contains(subsig);
    }

    public boolean isMethodExcluded(String className, String subSignature)
    {
        ClassMethodSummaries summaries = getClassSummaries(className);
        return summaries != null && summaries.getMethodSummaries().isExcluded(subSignature);
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    protected static final String FILE_META_DATA = "SummaryMetaData.xml";
    protected final SummaryReader summaryReader = new SummaryReader();
    protected MetaDataReader metaDataReader;
    protected ClassSummaries summaries;
    protected Set loadedClasses;
    protected Set subsigMethodsWithSummaries;
    protected boolean hasLoadingErrors;
}
