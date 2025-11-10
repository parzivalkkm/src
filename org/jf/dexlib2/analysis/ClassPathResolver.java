// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassPathResolver.java

package org.jf.dexlib2.analysis;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.jf.dexlib2.DexFileFactory;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.dexbacked.DexBackedOdexFile;
import org.jf.dexlib2.dexbacked.OatFile;
import org.jf.dexlib2.iface.DexFile;
import org.jf.dexlib2.iface.MultiDexContainer;

// Referenced classes of package org.jf.dexlib2.analysis:
//            PathEntryLoader, DexClassProvider

public class ClassPathResolver
{
    public static class ResolveException extends RuntimeException
    {

        public transient ResolveException(String message, Object formatArgs[])
        {
            super(String.format(message, formatArgs));
        }

        public ResolveException(Throwable cause)
        {
            super(cause);
        }

        public transient ResolveException(Throwable cause, String message, Object formatArgs[])
        {
            super(String.format(message, formatArgs), cause);
        }
    }

    static class NotFoundException extends Exception
    {

        public transient NotFoundException(String message, Object formatArgs[])
        {
            super(String.format(message, formatArgs));
        }
    }


    public ClassPathResolver(List bootClassPathDirs, List bootClassPathEntries, List extraClassPathEntries, org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry)
        throws IOException
    {
        DexFile dexFile = dexEntry.getDexFile();
        classPathDirs = bootClassPathDirs;
        pathEntryLoader = new PathEntryLoader(dexEntry.getDexFile().getOpcodes());
        if(bootClassPathEntries == null)
            bootClassPathEntries = getDefaultBootClassPath(dexEntry, dexFile.getOpcodes().api);
        for(Iterator iterator = bootClassPathEntries.iterator(); iterator.hasNext();)
        {
            String entry = (String)iterator.next();
            try
            {
                loadLocalOrDeviceBootClassPathEntry(entry);
            }
            catch(PathEntryLoader.NoDexException ex)
            {
                if(entry.endsWith(".jar"))
                {
                    String odexEntry = (new StringBuilder()).append(entry.substring(0, entry.length() - 4)).append(".odex").toString();
                    try
                    {
                        loadLocalOrDeviceBootClassPathEntry(odexEntry);
                    }
                    catch(PathEntryLoader.NoDexException ex2)
                    {
                        throw new ResolveException("Neither %s nor %s contain a dex file", new Object[] {
                            entry, odexEntry
                        });
                    }
                    catch(NotFoundException ex2)
                    {
                        throw new ResolveException(ex);
                    }
                } else
                {
                    throw new ResolveException(ex);
                }
            }
            catch(NotFoundException ex)
            {
                if(entry.endsWith(".odex"))
                {
                    String jarEntry = (new StringBuilder()).append(entry.substring(0, entry.length() - 5)).append(".jar").toString();
                    try
                    {
                        loadLocalOrDeviceBootClassPathEntry(jarEntry);
                    }
                    catch(PathEntryLoader.NoDexException ex2)
                    {
                        throw new ResolveException("Neither %s nor %s contain a dex file", new Object[] {
                            entry, jarEntry
                        });
                    }
                    catch(NotFoundException ex2)
                    {
                        throw new ResolveException(ex);
                    }
                } else
                {
                    throw new ResolveException(ex);
                }
            }
        }

        for(Iterator iterator1 = extraClassPathEntries.iterator(); iterator1.hasNext();)
        {
            String entry = (String)iterator1.next();
            try
            {
                loadLocalClassPathEntry(entry);
            }
            catch(PathEntryLoader.NoDexException ex)
            {
                throw new ResolveException(ex);
            }
        }

        MultiDexContainer container = dexEntry.getContainer();
        org.jf.dexlib2.iface.MultiDexContainer.DexEntry tempDexEntry;
        for(Iterator iterator2 = container.getDexEntryNames().iterator(); iterator2.hasNext(); pathEntryLoader.getClassProviders().add(new DexClassProvider(tempDexEntry.getDexFile())))
        {
            String entry = (String)iterator2.next();
            tempDexEntry = container.getEntry(entry);
            if(!$assertionsDisabled && tempDexEntry == null)
                throw new AssertionError();
        }

    }

    public ClassPathResolver(List bootClassPathDirs, List extraClassPathEntries, org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry)
        throws IOException
    {
        this(bootClassPathDirs, null, extraClassPathEntries, dexEntry);
    }

    public List getResolvedClassProviders()
    {
        return pathEntryLoader.getResolvedClassProviders();
    }

    private boolean loadLocalClassPathEntry(String entry)
        throws PathEntryLoader.NoDexException, IOException
    {
        File entryFile = new File(entry);
        if(entryFile.exists() && entryFile.isFile())
            try
            {
                pathEntryLoader.loadEntry(entryFile, true);
                return true;
            }
            catch(org.jf.dexlib2.DexFileFactory.UnsupportedFileTypeException ex)
            {
                throw new ResolveException(ex, "Couldn't load classpath entry %s", new Object[] {
                    entry
                });
            }
        else
            return false;
    }

    private void loadLocalOrDeviceBootClassPathEntry(String entry)
        throws IOException, PathEntryLoader.NoDexException, NotFoundException
    {
        if(loadLocalClassPathEntry(entry))
            return;
        List pathComponents = splitDevicePath(entry);
        Joiner pathJoiner = Joiner.on(File.separatorChar);
        Iterator iterator = classPathDirs.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String directory = (String)iterator.next();
            File directoryFile = new File(directory);
            if(directoryFile.exists())
            {
                int i = 0;
                while(i < pathComponents.size()) 
                {
                    String partialPath = pathJoiner.join(pathComponents.subList(i, pathComponents.size()));
                    File entryFile = new File(directoryFile, partialPath);
                    if(entryFile.exists() && entryFile.isFile())
                    {
                        pathEntryLoader.loadEntry(entryFile, true);
                        return;
                    }
                    i++;
                }
            }
        } while(true);
        throw new NotFoundException("Could not find classpath entry %s", new Object[] {
            entry
        });
    }

    private static List splitDevicePath(String path)
    {
        return Lists.newArrayList(Splitter.on('/').split(path));
    }

    private static List getDefaultBootClassPath(org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry, int apiLevel)
    {
        MultiDexContainer container = dexEntry.getContainer();
        if(container instanceof OatFile)
            return bootClassPathForOat((OatFile)container);
        DexFile dexFile = dexEntry.getDexFile();
        if(dexFile instanceof DexBackedOdexFile)
            return ((DexBackedOdexFile)dexFile).getDependencies();
        if(apiLevel <= 8)
            return Lists.newArrayList(new String[] {
                "/system/framework/core.jar", "/system/framework/ext.jar", "/system/framework/framework.jar", "/system/framework/android.policy.jar", "/system/framework/services.jar"
            });
        if(apiLevel <= 11)
            return Lists.newArrayList(new String[] {
                "/system/framework/core.jar", "/system/framework/bouncycastle.jar", "/system/framework/ext.jar", "/system/framework/framework.jar", "/system/framework/android.policy.jar", "/system/framework/services.jar", "/system/framework/core-junit.jar"
            });
        if(apiLevel <= 13)
            return Lists.newArrayList(new String[] {
                "/system/framework/core.jar", "/system/framework/apache-xml.jar", "/system/framework/bouncycastle.jar", "/system/framework/ext.jar", "/system/framework/framework.jar", "/system/framework/android.policy.jar", "/system/framework/services.jar", "/system/framework/core-junit.jar"
            });
        if(apiLevel <= 15)
            return Lists.newArrayList(new String[] {
                "/system/framework/core.jar", "/system/framework/core-junit.jar", "/system/framework/bouncycastle.jar", "/system/framework/ext.jar", "/system/framework/framework.jar", "/system/framework/android.policy.jar", "/system/framework/services.jar", "/system/framework/apache-xml.jar", "/system/framework/filterfw.jar"
            });
        if(apiLevel <= 17)
            return Lists.newArrayList(new String[] {
                "/system/framework/core.jar", "/system/framework/core-junit.jar", "/system/framework/bouncycastle.jar", "/system/framework/ext.jar", "/system/framework/framework.jar", "/system/framework/telephony-common.jar", "/system/framework/mms-common.jar", "/system/framework/android.policy.jar", "/system/framework/services.jar", "/system/framework/apache-xml.jar"
            });
        if(apiLevel <= 18)
            return Lists.newArrayList(new String[] {
                "/system/framework/core.jar", "/system/framework/core-junit.jar", "/system/framework/bouncycastle.jar", "/system/framework/ext.jar", "/system/framework/framework.jar", "/system/framework/telephony-common.jar", "/system/framework/voip-common.jar", "/system/framework/mms-common.jar", "/system/framework/android.policy.jar", "/system/framework/services.jar", 
                "/system/framework/apache-xml.jar"
            });
        if(apiLevel <= 19)
            return Lists.newArrayList(new String[] {
                "/system/framework/core.jar", "/system/framework/conscrypt.jar", "/system/framework/core-junit.jar", "/system/framework/bouncycastle.jar", "/system/framework/ext.jar", "/system/framework/framework.jar", "/system/framework/framework2.jar", "/system/framework/telephony-common.jar", "/system/framework/voip-common.jar", "/system/framework/mms-common.jar", 
                "/system/framework/android.policy.jar", "/system/framework/services.jar", "/system/framework/apache-xml.jar", "/system/framework/webviewchromium.jar"
            });
        if(apiLevel <= 22)
            return Lists.newArrayList(new String[] {
                "/system/framework/core-libart.jar", "/system/framework/conscrypt.jar", "/system/framework/okhttp.jar", "/system/framework/core-junit.jar", "/system/framework/bouncycastle.jar", "/system/framework/ext.jar", "/system/framework/framework.jar", "/system/framework/telephony-common.jar", "/system/framework/voip-common.jar", "/system/framework/ims-common.jar", 
                "/system/framework/mms-common.jar", "/system/framework/android.policy.jar", "/system/framework/apache-xml.jar"
            });
        if(apiLevel <= 23)
            return Lists.newArrayList(new String[] {
                "/system/framework/core-libart.jar", "/system/framework/conscrypt.jar", "/system/framework/okhttp.jar", "/system/framework/core-junit.jar", "/system/framework/bouncycastle.jar", "/system/framework/ext.jar", "/system/framework/framework.jar", "/system/framework/telephony-common.jar", "/system/framework/voip-common.jar", "/system/framework/ims-common.jar", 
                "/system/framework/apache-xml.jar", "/system/framework/org.apache.http.legacy.boot.jar"
            });
        else
            return Lists.newArrayList(new String[] {
                "/system/framework/core-oj.jar", "/system/framework/core-libart.jar", "/system/framework/conscrypt.jar", "/system/framework/okhttp.jar", "/system/framework/core-junit.jar", "/system/framework/bouncycastle.jar", "/system/framework/ext.jar", "/system/framework/framework.jar", "/system/framework/telephony-common.jar", "/system/framework/voip-common.jar", 
                "/system/framework/ims-common.jar", "/system/framework/apache-xml.jar", "/system/framework/org.apache.http.legacy.boot.jar"
            });
    }

    private static List bootClassPathForOat(OatFile oatFile)
    {
        List bcp = oatFile.getBootClassPath();
        if(bcp.isEmpty())
            return Lists.newArrayList(new String[] {
                "boot.oat"
            });
        else
            return replaceElementsSuffix(bcp, ".art", ".oat");
    }

    private static List replaceElementsSuffix(List bcp, String originalSuffix, String newSuffix)
    {
        for(int i = 0; i < bcp.size(); i++)
        {
            String entry = (String)bcp.get(i);
            if(entry.endsWith(originalSuffix))
                bcp.set(i, (new StringBuilder()).append(entry.substring(0, entry.length() - originalSuffix.length())).append(newSuffix).toString());
        }

        return bcp;
    }

    private final Iterable classPathDirs;
    private final PathEntryLoader pathEntryLoader;
    static final boolean $assertionsDisabled = !org/jf/dexlib2/analysis/ClassPathResolver.desiredAssertionStatus();

}
