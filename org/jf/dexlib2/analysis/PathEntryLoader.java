// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PathEntryLoader.java

package org.jf.dexlib2.analysis;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.io.File;
import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.DexFileFactory;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.dexbacked.OatFile;
import org.jf.dexlib2.iface.MultiDexContainer;

// Referenced classes of package org.jf.dexlib2.analysis:
//            DexClassProvider, ClassPathResolver

public class PathEntryLoader
{
    static class NoDexException extends Exception
    {

        public transient NoDexException(String message, Object formatArgs[])
        {
            super(String.format(message, formatArgs));
        }
    }


    public Opcodes getOpcodes()
    {
        return opcodes;
    }

    public List getClassProviders()
    {
        return classProviders;
    }

    public PathEntryLoader(Opcodes opcodes)
    {
        this.opcodes = opcodes;
    }

    public List getResolvedClassProviders()
    {
        return classProviders;
    }

    public void loadEntry(File entryFile, boolean loadOatDependencies)
        throws IOException, NoDexException
    {
        if(loadedFiles.contains(entryFile))
            return;
        MultiDexContainer container;
        try
        {
            container = DexFileFactory.loadDexContainer(entryFile, opcodes);
        }
        catch(org.jf.dexlib2.DexFileFactory.UnsupportedFileTypeException ex)
        {
            throw new ClassPathResolver.ResolveException(ex);
        }
        List entryNames = container.getDexEntryNames();
        if(entryNames.isEmpty())
            throw new NoDexException("%s contains no dex file", new Object[] {
                entryFile
            });
        loadedFiles.add(entryFile);
        String entryName;
        for(Iterator iterator = entryNames.iterator(); iterator.hasNext(); classProviders.add(new DexClassProvider(container.getEntry(entryName).getDexFile())))
            entryName = (String)iterator.next();

        if(loadOatDependencies && (container instanceof OatFile))
        {
            List oatDependencies = ((OatFile)container).getBootClassPath();
            if(!oatDependencies.isEmpty())
                try
                {
                    loadOatDependencies(entryFile.getParentFile(), oatDependencies);
                }
                catch(ClassPathResolver.NotFoundException ex)
                {
                    throw new ClassPathResolver.ResolveException(ex, "Error while loading oat file %s", new Object[] {
                        entryFile
                    });
                }
                catch(NoDexException ex)
                {
                    throw new ClassPathResolver.ResolveException(ex, "Error while loading dependencies for oat file %s", new Object[] {
                        entryFile
                    });
                }
        }
    }

    private void loadOatDependencies(File directory, List oatDependencies)
        throws IOException, NoDexException, ClassPathResolver.NotFoundException
    {
        File file;
        for(Iterator iterator = oatDependencies.iterator(); iterator.hasNext(); loadEntry(file, false))
        {
            String oatDependency = (String)iterator.next();
            String oatDependencyName = getFilenameForOatDependency(oatDependency);
            file = new File(directory, oatDependencyName);
            if(!file.exists())
                throw new ClassPathResolver.NotFoundException("Cannot find dependency %s in %s", new Object[] {
                    oatDependencyName, directory
                });
        }

    }

    private String getFilenameForOatDependency(String oatDependency)
    {
        int index = oatDependency.lastIndexOf('/');
        String dependencyLeaf = oatDependency.substring(index + 1);
        if(dependencyLeaf.endsWith(".art"))
            return (new StringBuilder()).append(dependencyLeaf.substring(0, dependencyLeaf.length() - 4)).append(".oat").toString();
        else
            return dependencyLeaf;
    }

    Opcodes opcodes;
    final Set loadedFiles = Sets.newHashSet();
    final List classProviders = Lists.newArrayList();
}
