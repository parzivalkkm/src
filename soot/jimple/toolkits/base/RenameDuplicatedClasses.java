// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RenameDuplicatedClasses.java

package soot.jimple.toolkits.base;

import java.io.File;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.util.Chain;

public class RenameDuplicatedClasses extends SceneTransformer
{

    public RenameDuplicatedClasses(soot.Singletons.Global g)
    {
    }

    public static RenameDuplicatedClasses v()
    {
        return G.v().soot_jimple_toolkits_base_RenameDuplicatedClasses();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        if(isFileSystemCaseSensitive())
            return;
        Set fixedClassNames = new HashSet(Arrays.asList(PhaseOptions.getString(options, "fixedClassNames").split("-")));
        duplicatedCheck(fixedClassNames);
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("The fixed class names are: ").append(fixedClassNames).toString());
        int count = 0;
        Map lowerCaseClassNameToReal = new HashMap();
        for(Iterator iter = Scene.v().getClasses().snapshotIterator(); iter.hasNext();)
        {
            SootClass sootClass = (SootClass)iter.next();
            String className = sootClass.getName();
            if(lowerCaseClassNameToReal.containsKey(className.toLowerCase()))
            {
                if(fixedClassNames.contains(className))
                {
                    sootClass = Scene.v().getSootClass((String)lowerCaseClassNameToReal.get(className.toLowerCase()));
                    className = (String)lowerCaseClassNameToReal.get(className.toLowerCase());
                }
                String newClassName = (new StringBuilder()).append(className).append(count++).toString();
                sootClass.rename(newClassName);
                logger.debug((new StringBuilder()).append("Rename duplicated class ").append(className).append(" to class ").append(newClassName).toString());
            } else
            {
                lowerCaseClassNameToReal.put(className.toLowerCase(), className);
            }
        }

    }

    public void duplicatedCheck(Iterable classNames)
    {
        Set classNameSet = new HashSet();
        String className;
        for(Iterator iterator = classNames.iterator(); iterator.hasNext(); classNameSet.add(className.toLowerCase()))
        {
            className = (String)iterator.next();
            if(classNameSet.contains(className.toLowerCase()))
                throw new RuntimeException("The fixed class names cannot contain duplicated class names.");
        }

    }

    public boolean isFileSystemCaseSensitive()
    {
        File allFiles[] = (new File(".")).listFiles();
        if(allFiles != null)
        {
            File afile[] = allFiles;
            int i = afile.length;
            for(int j = 0; j < i; j++)
            {
                File f = afile[j];
                if(f.isFile() && (!(new File(f.getAbsolutePath().toLowerCase())).exists() || !(new File(f.getAbsolutePath().toUpperCase())).exists()))
                    return true;
            }

        }
        return false;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/base/RenameDuplicatedClasses);
    private static final String FIXED_CLASS_NAME_SPERATOR = "-";

}
