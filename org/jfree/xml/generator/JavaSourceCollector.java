// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaSourceCollector.java

package org.jfree.xml.generator;

import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import org.jfree.ui.ExtensionFileFilter;
import org.jfree.util.Log;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.xml.generator:
//            SourceCollector

public class JavaSourceCollector
    implements SourceCollector
{
    private static class CollectorFileFilter extends ExtensionFileFilter
        implements FileFilter
    {

        public CollectorFileFilter(String description, String extension)
        {
            super(description, extension);
        }
    }


    public JavaSourceCollector(File startDirectory)
    {
        this(startDirectory, "");
    }

    public JavaSourceCollector(File startDirectory, String packageName)
    {
        eff = new CollectorFileFilter("<ignore>", ".java");
        fileList = new ArrayList();
        this.startDirectory = startDirectory;
        initialPackageName = packageName;
        ignoredPackages = new ArrayList();
        ignoredBaseClasses = new ArrayList();
    }

    public void addIgnoredPackage(String pkg)
    {
        Log.debug(new org.jfree.util.Log.SimpleMessage("Added IgnPackage: ", pkg));
        ignoredPackages.add(pkg);
    }

    public void addIgnoredBaseClass(String baseClass)
    {
        Class loadedClass = loadClass(baseClass);
        if(loadedClass != null)
        {
            Log.debug(new org.jfree.util.Log.SimpleMessage("Added IgnClass: ", baseClass));
            ignoredBaseClasses.add(loadedClass);
        }
    }

    public void addIgnoredBaseClass(Class baseClass)
    {
        ignoredBaseClasses.add(baseClass);
    }

    protected boolean isIgnoredPackage(String classname)
    {
        for(int i = 0; i < ignoredPackages.size(); i++)
        {
            String ignoredPackage = (String)ignoredPackages.get(i);
            if(classname.startsWith(ignoredPackage))
                return true;
        }

        return false;
    }

    protected boolean isIgnoredBaseClass(Class c)
    {
        for(int i = 0; i < ignoredBaseClasses.size(); i++)
        {
            Class ignoredClass = (Class)ignoredBaseClasses.get(i);
            if(ignoredClass.isAssignableFrom(c))
                return true;
        }

        return false;
    }

    public void collectFiles()
    {
        collectFiles(startDirectory, initialPackageName);
    }

    protected void collectFiles(File directory, String packageName)
    {
        File files[] = directory.listFiles(eff);
        for(int i = 0; i < files.length; i++)
        {
            if(files[i].isDirectory())
            {
                collectFiles(files[i], buildJavaName(packageName, files[i].getName()));
                continue;
            }
            String fname = files[i].getName();
            String className = fname.substring(0, fname.length() - 5);
            String fullName = buildJavaName(packageName, className);
            if(isIgnoredPackage(fullName))
            {
                Log.debug(new org.jfree.util.Log.SimpleMessage("Do not process: Ignored: ", className));
                continue;
            }
            Class jclass = loadClass(fullName);
            if(jclass == null || isIgnoredBaseClass(jclass))
                continue;
            if(jclass.isInterface() || Modifier.isAbstract(jclass.getModifiers()))
            {
                Log.debug(new org.jfree.util.Log.SimpleMessage("Do not process: Abstract: ", className));
                continue;
            }
            if(!Modifier.isPublic(jclass.getModifiers()))
                Log.debug(new org.jfree.util.Log.SimpleMessage("Do not process: Not public: ", className));
            else
                fileList.add(jclass);
        }

    }

    protected Class loadClass(String name)
    {
        return ObjectUtilities.getClassLoader(org.jfree.xml.generator.JavaSourceCollector.class).loadClass(name);
        Exception e;
        e;
        Log.warn(new org.jfree.util.Log.SimpleMessage("Do not process: Failed to load class:", name));
        return null;
    }

    protected String buildJavaName(String packageName, String newPackage)
    {
        if(packageName.length() == 0)
            return newPackage;
        else
            return packageName + "." + newPackage;
    }

    public Class[] getClasses()
    {
        return (Class[])(Class[])fileList.toArray(new Class[0]);
    }

    private CollectorFileFilter eff;
    private ArrayList fileList;
    private ArrayList ignoredPackages;
    private ArrayList ignoredBaseClasses;
    private File startDirectory;
    private String initialPackageName;
}
