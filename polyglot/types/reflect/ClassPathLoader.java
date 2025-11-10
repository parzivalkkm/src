// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassPathLoader.java

package polyglot.types.reflect;

import java.io.File;
import java.util.*;
import polyglot.main.Report;

// Referenced classes of package polyglot.types.reflect:
//            ClassFileLoader, ClassFile

public class ClassPathLoader
{

    public ClassPathLoader(List classpath, ClassFileLoader loader)
    {
        this.classpath = new ArrayList(classpath);
        this.loader = loader;
    }

    public ClassPathLoader(String classpath, ClassFileLoader loader)
    {
        this.classpath = new ArrayList();
        String s;
        for(StringTokenizer st = new StringTokenizer(classpath, File.pathSeparator); st.hasMoreTokens(); this.classpath.add(new File(s)))
            s = st.nextToken();

        this.loader = loader;
    }

    public String classpath()
    {
        return classpath.toString();
    }

    public boolean packageExists(String name)
    {
        for(Iterator i = classpath.iterator(); i.hasNext();)
        {
            File dir = (File)i.next();
            if(loader.packageExists(dir, name))
                return true;
        }

        return false;
    }

    public ClassFile loadClass(String name)
    {
        if(Report.should_report(verbose, 2))
        {
            Report.report(2, "attempting to load class " + name);
            Report.report(2, "classpath = " + classpath);
        }
        for(Iterator i = classpath.iterator(); i.hasNext();)
        {
            File dir = (File)i.next();
            ClassFile cf = loader.loadClass(dir, name);
            if(cf != null)
                return cf;
        }

        return null;
    }

    List classpath;
    ClassFileLoader loader;
    static Collection verbose;

    static 
    {
        verbose = new HashSet();
        verbose.add("loader");
    }
}
