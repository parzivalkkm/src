// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexFileFactory.java

package org.jf.dexlib2;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.io.ByteStreams;
import com.google.common.io.Files;
import java.io.*;
import java.util.Iterator;
import java.util.List;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBackedOdexFile;
import org.jf.dexlib2.dexbacked.OatFile;
import org.jf.dexlib2.dexbacked.ZipDexContainer;
import org.jf.dexlib2.iface.DexFile;
import org.jf.dexlib2.iface.MultiDexContainer;
import org.jf.dexlib2.writer.pool.DexPool;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2:
//            Opcodes

public final class DexFileFactory
{
    public static class FilenameVdexProvider
        implements org.jf.dexlib2.dexbacked.OatFile.VdexProvider
    {

        public byte[] getVdex()
        {
            if(!loadedVdex)
            {
                File candidateFile = vdexFile;
                if(!candidateFile.exists())
                {
                    File parentDirectory = candidateFile.getParentFile().getParentFile();
                    if(parentDirectory != null)
                        candidateFile = new File(parentDirectory, vdexFile.getName());
                }
                if(candidateFile.exists())
                    try
                    {
                        buf = ByteStreams.toByteArray(new FileInputStream(candidateFile));
                    }
                    catch(FileNotFoundException e)
                    {
                        buf = null;
                    }
                    catch(IOException ex)
                    {
                        throw new RuntimeException(ex);
                    }
                loadedVdex = true;
            }
            return buf;
        }

        private final File vdexFile;
        private byte buf[];
        private boolean loadedVdex;

        public FilenameVdexProvider(File oatFile)
        {
            buf = null;
            loadedVdex = false;
            File oatParent = oatFile.getAbsoluteFile().getParentFile();
            String baseName = Files.getNameWithoutExtension(oatFile.getAbsolutePath());
            vdexFile = new File(oatParent, (new StringBuilder()).append(baseName).append(".vdex").toString());
        }
    }

    private static class SingletonMultiDexContainer
        implements MultiDexContainer
    {

        public List getDexEntryNames()
        {
            return ImmutableList.of(entryName);
        }

        public org.jf.dexlib2.iface.MultiDexContainer.DexEntry getEntry(final String entryName)
        {
            if(entryName.equals(this.entryName))
                return new org.jf.dexlib2.iface.MultiDexContainer.DexEntry() {

                    public String getEntryName()
                    {
                        return entryName;
                    }

                    public DexBackedDexFile getDexFile()
                    {
                        return dexFile;
                    }

                    public MultiDexContainer getContainer()
                    {
                        return SingletonMultiDexContainer.this;
                    }

                    public volatile DexFile getDexFile()
                    {
                        return getDexFile();
                    }

                    final String val$entryName;
                    final SingletonMultiDexContainer this$0;

                
                {
                    this.this$0 = SingletonMultiDexContainer.this;
                    entryName = s;
                    super();
                }
                }
;
            else
                return null;
        }

        private final String entryName;
        private final DexBackedDexFile dexFile;


        public SingletonMultiDexContainer(String entryName, DexBackedDexFile dexFile)
        {
            this.entryName = entryName;
            this.dexFile = dexFile;
        }
    }

    protected static class DexEntryFinder
    {

        public org.jf.dexlib2.iface.MultiDexContainer.DexEntry findEntry(String targetEntry, boolean exactMatch)
            throws IOException
        {
            if(exactMatch)
                try
                {
                    org.jf.dexlib2.iface.MultiDexContainer.DexEntry entry = dexContainer.getEntry(targetEntry);
                    if(entry == null)
                        throw new DexFileNotFoundException("Could not find entry %s in %s.", new Object[] {
                            targetEntry, filename
                        });
                    else
                        return entry;
                }
                catch(org.jf.dexlib2.dexbacked.DexBackedDexFile.NotADexFile ex)
                {
                    throw new UnsupportedFileTypeException("Entry %s in %s is not a dex file", new Object[] {
                        targetEntry, filename
                    });
                }
            List fullMatches = Lists.newArrayList();
            List fullEntries = Lists.newArrayList();
            List partialMatches = Lists.newArrayList();
            List partialEntries = Lists.newArrayList();
            Iterator iterator = dexContainer.getDexEntryNames().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                String entry = (String)iterator.next();
                if(DexFileFactory.fullEntryMatch(entry, targetEntry))
                {
                    fullMatches.add(entry);
                    org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry = dexContainer.getEntry(entry);
                    if(!$assertionsDisabled && dexEntry == null)
                        throw new AssertionError();
                    fullEntries.add(dexEntry);
                } else
                if(DexFileFactory.partialEntryMatch(entry, targetEntry))
                {
                    partialMatches.add(entry);
                    org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry = dexContainer.getEntry(entry);
                    if(!$assertionsDisabled && dexEntry == null)
                        throw new AssertionError();
                    partialEntries.add(dexEntry);
                }
            } while(true);
            if(fullEntries.size() == 1)
                try
                {
                    org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry = (org.jf.dexlib2.iface.MultiDexContainer.DexEntry)fullEntries.get(0);
                    if(!$assertionsDisabled && dexEntry == null)
                        throw new AssertionError();
                    else
                        return dexEntry;
                }
                catch(org.jf.dexlib2.dexbacked.DexBackedDexFile.NotADexFile ex)
                {
                    throw new UnsupportedFileTypeException("Entry %s in %s is not a dex file", new Object[] {
                        fullMatches.get(0), filename
                    });
                }
            if(fullEntries.size() > 1)
                throw new MultipleMatchingDexEntriesException(String.format("Multiple entries in %s match %s: %s", new Object[] {
                    filename, targetEntry, Joiner.on(", ").join(fullMatches)
                }), new Object[0]);
            if(partialEntries.size() == 0)
                throw new DexFileNotFoundException("Could not find a dex entry in %s matching %s", new Object[] {
                    filename, targetEntry
                });
            if(partialEntries.size() > 1)
                throw new MultipleMatchingDexEntriesException(String.format("Multiple dex entries in %s match %s: %s", new Object[] {
                    filename, targetEntry, Joiner.on(", ").join(partialMatches)
                }), new Object[0]);
            else
                return (org.jf.dexlib2.iface.MultiDexContainer.DexEntry)partialEntries.get(0);
        }

        private final String filename;
        private final MultiDexContainer dexContainer;
        static final boolean $assertionsDisabled = !org/jf/dexlib2/DexFileFactory.desiredAssertionStatus();


        public DexEntryFinder(String filename, MultiDexContainer dexContainer)
        {
            this.filename = filename;
            this.dexContainer = dexContainer;
        }
    }

    public static class UnsupportedFileTypeException extends ExceptionWithContext
    {

        public transient UnsupportedFileTypeException(String message, Object formatArgs[])
        {
            super(String.format(message, formatArgs), new Object[0]);
        }
    }

    public static class MultipleMatchingDexEntriesException extends ExceptionWithContext
    {

        public transient MultipleMatchingDexEntriesException(String message, Object formatArgs[])
        {
            super(String.format(message, formatArgs), new Object[0]);
        }
    }

    public static class UnsupportedOatVersionException extends ExceptionWithContext
    {

        public final OatFile oatFile;

        public UnsupportedOatVersionException(OatFile oatFile)
        {
            super("Unsupported oat version: %d", new Object[] {
                Integer.valueOf(oatFile.getOatVersion())
            });
            this.oatFile = oatFile;
        }
    }

    public static class DexFileNotFoundException extends ExceptionWithContext
    {

        public transient DexFileNotFoundException(String message, Object formatArgs[])
        {
            super(message, formatArgs);
        }

        public transient DexFileNotFoundException(Throwable cause, String message, Object formatArgs[])
        {
            super(cause, message, formatArgs);
        }
    }


    public static DexBackedDexFile loadDexFile(String path, Opcodes opcodes)
        throws IOException
    {
        return loadDexFile(new File(path), opcodes);
    }

    public static DexBackedDexFile loadDexFile(File file, Opcodes opcodes)
        throws IOException
    {
        InputStream inputStream;
        if(!file.exists())
            throw new DexFileNotFoundException("%s does not exist", new Object[] {
                file.getName()
            });
        try
        {
            ZipDexContainer container = new ZipDexContainer(file, opcodes);
            return (DexBackedDexFile)(new DexEntryFinder(file.getPath(), container)).findEntry("classes.dex", true).getDexFile();
        }
        catch(org.jf.dexlib2.dexbacked.ZipDexContainer.NotAZipFileException notazipfileexception)
        {
            inputStream = new BufferedInputStream(new FileInputStream(file));
        }
        Object obj = DexBackedDexFile.fromInputStream(opcodes, inputStream);
        inputStream.close();
        return ((DexBackedDexFile) (obj));
        Object obj1;
        obj1;
        obj1 = DexBackedOdexFile.fromInputStream(opcodes, inputStream);
        inputStream.close();
        return ((DexBackedDexFile) (obj1));
        obj1;
        DexBackedDexFile dexbackeddexfile;
        OatFile oatFile = null;
        try
        {
            oatFile = OatFile.fromInputStream(inputStream, new FilenameVdexProvider(file));
        }
        catch(org.jf.dexlib2.dexbacked.OatFile.NotAnOatFileException notanoatfileexception) { }
        if(oatFile == null)
            break MISSING_BLOCK_LABEL_205;
        if(oatFile.isSupportedVersion() == 0)
            throw new UnsupportedOatVersionException(oatFile);
        List oatDexFiles = oatFile.getDexFiles();
        if(oatDexFiles.size() == 0)
            throw new DexFileNotFoundException("Oat file %s contains no dex files", new Object[] {
                file.getName()
            });
        dexbackeddexfile = (DexBackedDexFile)oatDexFiles.get(0);
        inputStream.close();
        return dexbackeddexfile;
        inputStream.close();
        break MISSING_BLOCK_LABEL_221;
        Exception exception;
        exception;
        inputStream.close();
        throw exception;
        throw new UnsupportedFileTypeException("%s is not an apk, dex, odex or oat file.", new Object[] {
            file.getPath()
        });
    }

    public static org.jf.dexlib2.iface.MultiDexContainer.DexEntry loadDexEntry(File file, String dexEntry, boolean exactMatch, Opcodes opcodes)
        throws IOException
    {
        InputStream inputStream;
        if(!file.exists())
            throw new DexFileNotFoundException("Container file %s does not exist", new Object[] {
                file.getName()
            });
        try
        {
            ZipDexContainer container = new ZipDexContainer(file, opcodes);
            return (new DexEntryFinder(file.getPath(), container)).findEntry(dexEntry, exactMatch);
        }
        catch(org.jf.dexlib2.dexbacked.ZipDexContainer.NotAZipFileException notazipfileexception)
        {
            inputStream = new BufferedInputStream(new FileInputStream(file));
        }
        org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexentry;
        OatFile oatFile = null;
        try
        {
            oatFile = OatFile.fromInputStream(inputStream, new FilenameVdexProvider(file));
        }
        catch(org.jf.dexlib2.dexbacked.OatFile.NotAnOatFileException notanoatfileexception) { }
        if(oatFile == null)
            break MISSING_BLOCK_LABEL_189;
        if(oatFile.isSupportedVersion() == 0)
            throw new UnsupportedOatVersionException(oatFile);
        List oatDexFiles = oatFile.getDexFiles();
        if(oatDexFiles.size() == 0)
            throw new DexFileNotFoundException("Oat file %s contains no dex files", new Object[] {
                file.getName()
            });
        dexentry = (new DexEntryFinder(file.getPath(), oatFile)).findEntry(dexEntry, exactMatch);
        inputStream.close();
        return dexentry;
        inputStream.close();
        break MISSING_BLOCK_LABEL_207;
        Exception exception;
        exception;
        inputStream.close();
        throw exception;
        throw new UnsupportedFileTypeException("%s is not an apk or oat file.", new Object[] {
            file.getPath()
        });
    }

    public static MultiDexContainer loadDexContainer(File file, Opcodes opcodes)
        throws IOException
    {
        InputStream inputStream;
        if(!file.exists())
            throw new DexFileNotFoundException("%s does not exist", new Object[] {
                file.getName()
            });
        ZipDexContainer zipDexContainer = new ZipDexContainer(file, opcodes);
        if(zipDexContainer.isZipFile())
            return zipDexContainer;
        inputStream = new BufferedInputStream(new FileInputStream(file));
        Object obj1;
        DexBackedDexFile dexFile = DexBackedDexFile.fromInputStream(opcodes, inputStream);
        obj1 = new SingletonMultiDexContainer(file.getPath(), dexFile);
        inputStream.close();
        return ((MultiDexContainer) (obj1));
        Object obj;
        obj;
        DexBackedOdexFile odexFile = DexBackedOdexFile.fromInputStream(opcodes, inputStream);
        obj1 = new SingletonMultiDexContainer(file.getPath(), odexFile);
        inputStream.close();
        return ((MultiDexContainer) (obj1));
        odexFile;
        OatFile oatFile = null;
        try
        {
            oatFile = OatFile.fromInputStream(inputStream, new FilenameVdexProvider(file));
        }
        catch(org.jf.dexlib2.dexbacked.OatFile.NotAnOatFileException notanoatfileexception) { }
        if(oatFile == null)
            break MISSING_BLOCK_LABEL_181;
        if(oatFile.isSupportedVersion() == 0)
            throw new UnsupportedOatVersionException(oatFile);
        notanoatfileexception = oatFile;
        inputStream.close();
        return notanoatfileexception;
        inputStream.close();
        break MISSING_BLOCK_LABEL_197;
        Exception exception;
        exception;
        inputStream.close();
        throw exception;
        throw new UnsupportedFileTypeException("%s is not an apk, dex, odex or oat file.", new Object[] {
            file.getPath()
        });
    }

    public static void writeDexFile(String path, DexFile dexFile)
        throws IOException
    {
        DexPool.writeTo(path, dexFile);
    }

    private DexFileFactory()
    {
    }

    private static boolean fullEntryMatch(String entry, String targetEntry)
    {
        if(entry.equals(targetEntry))
            return true;
        if(entry.charAt(0) == '/')
            entry = entry.substring(1);
        if(targetEntry.charAt(0) == '/')
            targetEntry = targetEntry.substring(1);
        return entry.equals(targetEntry);
    }

    private static boolean partialEntryMatch(String entry, String targetEntry)
    {
        if(entry.equals(targetEntry))
            return true;
        if(!entry.endsWith(targetEntry))
        {
            return false;
        } else
        {
            char precedingChar = entry.charAt(entry.length() - targetEntry.length() - 1);
            char firstTargetChar = targetEntry.charAt(0);
            return firstTargetChar == ':' || firstTargetChar == '/' || firstTargetChar == '!' || precedingChar == ':' || precedingChar == '/' || precedingChar == '!';
        }
    }


}
