// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexClassProvider.java

package soot;

import java.io.File;
import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.iface.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.dexpler.DexFileProvider;
import soot.dexpler.Util;
import soot.options.Options;

// Referenced classes of package soot:
//            DexClassSource, ClassProvider, ClassSource, SourceLocator

public class DexClassProvider
    implements ClassProvider
{

    public DexClassProvider()
    {
    }

    public static Set classesOfDex(DexFile dexFile)
    {
        Set classes = new HashSet();
        ClassDef c;
        for(Iterator iterator = dexFile.getClasses().iterator(); iterator.hasNext(); classes.add(Util.dottedClassName(c.getType())))
            c = (ClassDef)iterator.next();

        return classes;
    }

    public ClassSource find(String className)
    {
        ensureDexIndex();
        File file = (File)SourceLocator.v().dexClassIndex().get(className);
        return file != null ? new DexClassSource(className, file) : null;
    }

    protected void ensureDexIndex()
    {
        SourceLocator loc = SourceLocator.v();
        Map index = loc.dexClassIndex();
        if(index == null)
        {
            index = new HashMap();
            buildDexIndex(index, loc.classPath());
            loc.setDexClassIndex(index);
        }
        Set extensions = loc.getDexClassPathExtensions();
        if(extensions != null)
        {
            buildDexIndex(index, new ArrayList(extensions));
            loc.clearDexClassPathExtensions();
        }
    }

    private void buildDexIndex(Map index, List classPath)
    {
        Iterator iterator = classPath.iterator();
label0:
        do
        {
            if(!iterator.hasNext())
                break;
            String path = (String)iterator.next();
            try
            {
                File dexFile = new File(path);
                if(!dexFile.exists())
                    continue;
                Iterator iterator1 = DexFileProvider.v().getDexFromSource(dexFile).iterator();
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    soot.dexpler.DexFileProvider.DexContainer container = (soot.dexpler.DexFileProvider.DexContainer)iterator1.next();
                    Iterator iterator2 = classesOfDex(container.getBase().getDexFile()).iterator();
                    while(iterator2.hasNext()) 
                    {
                        String className = (String)iterator2.next();
                        if(!index.containsKey(className))
                            index.put(className, container.getFilePath());
                        else
                        if(Options.v().verbose())
                            logger.debug(String.format("Warning: Duplicate of class '%s' found in dex file '%s' from source '%s'. Omitting class.", new Object[] {
                                className, container.getDexName(), container.getFilePath().getCanonicalPath()
                            }));
                    }
                } while(true);
            }
            catch(IOException e)
            {
                logger.warn((new StringBuilder()).append("IO error while processing dex file '").append(path).append("'").toString());
                logger.debug((new StringBuilder()).append("Exception: ").append(e).toString());
                continue;
            }
            catch(Exception e)
            {
                logger.warn((new StringBuilder()).append("exception while processing dex file '").append(path).append("'").toString());
                logger.debug((new StringBuilder()).append("Exception: ").append(e).toString());
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/DexClassProvider);

}
