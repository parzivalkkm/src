// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexFileProvider.java

package soot.dexpler;

import com.google.common.io.Files;
import java.io.File;
import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.DexFileFactory;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.DexFile;
import org.jf.dexlib2.iface.MultiDexContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;

public class DexFileProvider
{
    public static final class DexContainer
    {

        public org.jf.dexlib2.iface.MultiDexContainer.DexEntry getBase()
        {
            return base;
        }

        public String getDexName()
        {
            return name;
        }

        public File getFilePath()
        {
            return filePath;
        }

        private final org.jf.dexlib2.iface.MultiDexContainer.DexEntry base;
        private final String name;
        private final File filePath;

        public DexContainer(org.jf.dexlib2.iface.MultiDexContainer.DexEntry base, String name, File filePath)
        {
            this.base = base;
            this.name = name;
            this.filePath = filePath;
        }
    }


    public DexFileProvider(soot.Singletons.Global g)
    {
    }

    public static DexFileProvider v()
    {
        return G.v().soot_dexpler_DexFileProvider();
    }

    public List getDexFromSource(File dexSource)
        throws IOException
    {
        return getDexFromSource(dexSource, DEFAULT_PRIORITIZER);
    }

    public List getDexFromSource(File dexSource, Comparator prioritizer)
        throws IOException
    {
        ArrayList resultList = new ArrayList();
        List allSources = allSourcesFromFile(dexSource);
        updateIndex(allSources);
        File theSource;
        for(Iterator iterator = allSources.iterator(); iterator.hasNext(); resultList.addAll(((Map)dexMap.get(theSource.getCanonicalPath())).values()))
            theSource = (File)iterator.next();

        if(resultList.size() > 1)
            Collections.sort(resultList, Collections.reverseOrder(prioritizer));
        return resultList;
    }

    public DexContainer getDexFromSource(File dexSource, String dexName)
        throws IOException
    {
        List allSources = allSourcesFromFile(dexSource);
        updateIndex(allSources);
        for(Iterator iterator = allSources.iterator(); iterator.hasNext();)
        {
            File theSource = (File)iterator.next();
            DexContainer dexFile = (DexContainer)((Map)dexMap.get(theSource.getCanonicalPath())).get(dexName);
            if(dexFile != null)
                return dexFile;
        }

        throw new CompilationDeathException((new StringBuilder()).append("Dex file with name '").append(dexName).append("' not found in ").append(dexSource).toString());
    }

    private List allSourcesFromFile(File dexSource)
        throws IOException
    {
        if(dexSource.isDirectory())
        {
            List dexFiles = getAllDexFilesInDirectory(dexSource);
            if(dexFiles.size() > 1 && !Options.v().process_multiple_dex())
            {
                File file = (File)dexFiles.get(0);
                logger.warn((new StringBuilder()).append("Multiple dex files detected, only processing '").append(file.getCanonicalPath()).append("'. Use '-process-multiple-dex' option to process them all.").toString());
                return Collections.singletonList(file);
            } else
            {
                return dexFiles;
            }
        }
        String ext = Files.getFileExtension(dexSource.getName()).toLowerCase();
        if((ext.equals("jar") || ext.equals("zip")) && !Options.v().search_dex_in_archives())
            return Collections.emptyList();
        else
            return Collections.singletonList(dexSource);
    }

    private void updateIndex(List dexSources)
        throws IOException
    {
        Iterator iterator = dexSources.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            File theSource = (File)iterator.next();
            String key = theSource.getCanonicalPath();
            Map dexFiles = (Map)dexMap.get(key);
            if(dexFiles == null)
                try
                {
                    dexFiles = mappingForFile(theSource);
                    dexMap.put(key, dexFiles);
                }
                catch(IOException e)
                {
                    throw new CompilationDeathException("Error parsing dex source", e);
                }
        } while(true);
    }

    private Map mappingForFile(File dexSourceFile)
        throws IOException
    {
        int api = Scene.v().getAndroidAPIVersion();
        boolean multiple_dex = Options.v().process_multiple_dex();
        MultiDexContainer dexContainer = DexFileFactory.loadDexContainer(dexSourceFile, Opcodes.forApi(api));
        List dexEntryNameList = dexContainer.getDexEntryNames();
        int dexFileCount = dexEntryNameList.size();
        if(dexFileCount < 1)
        {
            if(Options.v().verbose())
                logger.debug((new StringBuilder()).append("").append(String.format("Warning: No dex file found in '%s'", new Object[] {
                    dexSourceFile
                })).toString());
            return Collections.emptyMap();
        }
        Map dexMap = new HashMap(dexFileCount);
        ListIterator entryNameIterator = dexEntryNameList.listIterator(dexFileCount);
        do
        {
            if(!entryNameIterator.hasPrevious())
                break;
            String entryName = (String)entryNameIterator.previous();
            org.jf.dexlib2.iface.MultiDexContainer.DexEntry entry = dexContainer.getEntry(entryName);
            entryName = deriveDexName(entryName);
            logger.debug((new StringBuilder()).append("").append(String.format("Found dex file '%s' with %d classes in '%s'", new Object[] {
                entryName, Integer.valueOf(entry.getDexFile().getClasses().size()), dexSourceFile.getCanonicalPath()
            })).toString());
            if(multiple_dex)
                dexMap.put(entryName, new DexContainer(entry, entryName, dexSourceFile));
            else
            if(dexMap.isEmpty() && (entryName.equals("classes.dex") || !entryNameIterator.hasPrevious()))
            {
                dexMap = Collections.singletonMap(entryName, new DexContainer(entry, entryName, dexSourceFile));
                if(dexFileCount > 1)
                    logger.warn((new StringBuilder()).append("Multiple dex files detected, only processing '").append(entryName).append("'. Use '-process-multiple-dex' option to process them all.").toString());
            }
        } while(true);
        return Collections.unmodifiableMap(dexMap);
    }

    private String deriveDexName(String entryName)
    {
        return (new File(entryName)).getName();
    }

    private List getAllDexFilesInDirectory(File path)
    {
        Queue toVisit = new ArrayDeque();
        Set visited = new HashSet();
        List ret = new ArrayList();
        toVisit.add(path);
        do
        {
            if(toVisit.isEmpty())
                break;
            File cur = (File)toVisit.poll();
            if(!visited.contains(cur))
            {
                visited.add(cur);
                if(cur.isDirectory())
                    toVisit.addAll(Arrays.asList(cur.listFiles()));
                else
                if(cur.isFile() && cur.getName().endsWith(".dex"))
                    ret.add(cur);
            }
        } while(true);
        return ret;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dexpler/DexFileProvider);
    private static final Comparator DEFAULT_PRIORITIZER = new Comparator() {

        public int compare(DexContainer o1, DexContainer o2)
        {
            String s1 = o1.getDexName();
            String s2 = o2.getDexName();
            if(s1.equals("classes.dex"))
                return 1;
            if(s2.equals("classes.dex"))
                return -1;
            boolean s1StartsClasses = s1.startsWith("classes");
            boolean s2StartsClasses = s2.startsWith("classes");
            if(s1StartsClasses && !s2StartsClasses)
                return 1;
            if(s2StartsClasses && !s1StartsClasses)
                return -1;
            else
                return s1.compareTo(s2);
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((DexContainer)obj, (DexContainer)obj1);
        }

    }
;
    private final Map dexMap = new HashMap();

}
