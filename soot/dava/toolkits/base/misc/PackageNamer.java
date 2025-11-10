// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackageNamer.java

package soot.dava.toolkits.base.misc;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.jar.JarFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.dava.Dava;
import soot.util.Chain;
import soot.util.IterableSet;

public class PackageNamer
{
    private class NameHolder
    {

        public NameHolder get_Parent()
        {
            return parent;
        }

        public void set_ClassAttr()
        {
            isClass = true;
        }

        public boolean is_Class()
        {
            if(children.isEmpty())
                return true;
            else
                return isClass;
        }

        public boolean is_Package()
        {
            return !children.isEmpty();
        }

        public String get_PackageName()
        {
            return packageName;
        }

        public String get_ClassName()
        {
            return className;
        }

        public void set_PackageName(String packageName)
        {
            this.packageName = packageName;
        }

        public void set_ClassName(String className)
        {
            this.className = className;
        }

        public String get_OriginalName()
        {
            return originalName;
        }

        public ArrayList get_Children()
        {
            return children;
        }

        public String get_FixedPackageName()
        {
            if(parent == null)
                return "";
            else
                return parent.retrieve_FixedPackageName();
        }

        public String retrieve_FixedPackageName()
        {
            if(parent == null)
                return packageName;
            else
                return (new StringBuilder()).append(parent.get_FixedPackageName()).append(".").append(packageName).toString();
        }

        public String get_FixedName(StringTokenizer st, boolean forClass)
        {
            if(!st.nextToken().equals(originalName))
                throw new RuntimeException("Unable to resolve naming.");
            else
                return retrieve_FixedName(st, forClass);
        }

        private String retrieve_FixedName(StringTokenizer st, boolean forClass)
        {
            if(!st.hasMoreTokens())
                if(forClass)
                    return className;
                else
                    return packageName;
            String subName = st.nextToken();
            for(Iterator cit = children.iterator(); cit.hasNext();)
            {
                NameHolder h = (NameHolder)cit.next();
                if(h.get_OriginalName().equals(subName))
                    if(forClass)
                        return h.retrieve_FixedName(st, forClass);
                    else
                        return (new StringBuilder()).append(packageName).append(".").append(h.retrieve_FixedName(st, forClass)).toString();
            }

            throw new RuntimeException("Unable to resolve naming.");
        }

        public String get_OriginalPackageName(StringTokenizer st)
        {
            if(!st.hasMoreTokens())
                return get_OriginalName();
            String subName = st.nextToken();
            for(Iterator cit = children.iterator(); cit.hasNext();)
            {
                NameHolder h = (NameHolder)cit.next();
                if(h.get_PackageName().equals(subName))
                {
                    String originalSubPackageName = h.get_OriginalPackageName(st);
                    if(originalSubPackageName == null)
                        return null;
                    else
                        return (new StringBuilder()).append(get_OriginalName()).append(".").append(originalSubPackageName).toString();
                }
            }

            return null;
        }

        public boolean contains_OriginalName(StringTokenizer st, boolean forClass)
        {
            if(!get_OriginalName().equals(st.nextToken()))
                return false;
            else
                return finds_OriginalName(st, forClass);
        }

        private boolean finds_OriginalName(StringTokenizer st, boolean forClass)
        {
            if(!st.hasMoreTokens())
                return forClass && is_Class() || !forClass && is_Package();
            String subName = st.nextToken();
            for(Iterator cit = children.iterator(); cit.hasNext();)
            {
                NameHolder h = (NameHolder)cit.next();
                if(h.get_OriginalName().equals(subName))
                    return h.finds_OriginalName(st, forClass);
            }

            return false;
        }

        public void fix_ClassNames(String curPackName)
        {
            if(is_Class() && keywords.contains(className))
            {
                String tClassName = className;
                if(Character.isLowerCase(className.charAt(0)))
                {
                    tClassName = (new StringBuilder()).append(tClassName.substring(0, 1).toUpperCase()).append(tClassName.substring(1)).toString();
                    className = tClassName;
                }
                for(int i = 0; keywords.contains(className); i++)
                    className = (new StringBuilder()).append(tClassName).append("_c").append(i).toString();

            }
            for(Iterator it = children.iterator(); it.hasNext(); ((NameHolder)it.next()).fix_ClassNames((new StringBuilder()).append(curPackName).append(".").append(packageName).toString()));
        }

        public void fix_PackageNames()
        {
            if(is_Package() && !verify_PackageName())
            {
                String tPackageName = packageName;
                if(Character.isUpperCase(packageName.charAt(0)))
                {
                    tPackageName = (new StringBuilder()).append(tPackageName.substring(0, 1).toLowerCase()).append(tPackageName.substring(1)).toString();
                    packageName = tPackageName;
                }
                for(int i = 0; !verify_PackageName(); i++)
                    packageName = (new StringBuilder()).append(tPackageName).append("_p").append(i).toString();

            }
            for(Iterator it = children.iterator(); it.hasNext(); ((NameHolder)it.next()).fix_PackageNames());
        }

        public boolean verify_PackageName()
        {
            return !keywords.contains(packageName) && !siblingClashes(packageName) && (!is_Class() || !className.equals(packageName));
        }

        public boolean siblingClashes(String name)
        {
            Iterator it = null;
            if(parent == null)
            {
                if(appRoots.contains(this))
                    it = appRoots.iterator();
                else
                    throw new RuntimeException("Unable to find package siblings.");
            } else
            {
                it = parent.get_Children().iterator();
            }
            while(it.hasNext()) 
            {
                NameHolder sibling = (NameHolder)it.next();
                if(sibling != this && (sibling.is_Package() && sibling.get_PackageName().equals(name) || sibling.is_Class() && sibling.get_ClassName().equals(name)))
                    return true;
            }
            return false;
        }

        public void dump(String indentation)
        {
            PackageNamer.logger.debug((new StringBuilder()).append("").append(indentation).append("\"").append(originalName).append("\", \"").append(packageName).append("\", \"").append(className).append("\" (").toString());
            if(is_Class())
                PackageNamer.logger.debug("c");
            if(is_Package())
                PackageNamer.logger.debug("p");
            PackageNamer.logger.debug(")");
            for(Iterator it = children.iterator(); it.hasNext(); ((NameHolder)it.next()).dump((new StringBuilder()).append(indentation).append("  ").toString()));
        }

        private final String originalName;
        private String packageName;
        private String className;
        private final ArrayList children = new ArrayList();
        private NameHolder parent;
        private boolean isClass;
        final PackageNamer this$0;

        public NameHolder(String name, NameHolder parent, boolean isClass)
        {
            this$0 = PackageNamer.this;
            super();
            originalName = name;
            className = name;
            packageName = name;
            this.parent = parent;
            this.isClass = isClass;
        }
    }


    public PackageNamer(soot.Singletons.Global g)
    {
        fixed = false;
    }

    public static PackageNamer v()
    {
        return G.v().soot_dava_toolkits_base_misc_PackageNamer();
    }

    public boolean has_FixedNames()
    {
        return fixed;
    }

    public boolean use_ShortName(String fixedPackageName, String fixedShortClassName)
    {
        IterableSet packageContext;
        int count;
        StringTokenizer st;
        if(!fixed)
            return false;
        if(fixedPackageName.equals(Dava.v().get_CurrentPackage()))
            return true;
        packageContext = Dava.v().get_CurrentPackageContext();
        if(packageContext == null)
            return true;
        packageContext = patch_PackageContext(packageContext);
        count = 0;
        st = new StringTokenizer(classPath, pathSep);
_L2:
        String classpathDir;
        Iterator packIt;
        if(!st.hasMoreTokens())
            break MISSING_BLOCK_LABEL_128;
        classpathDir = st.nextToken();
        packIt = packageContext.iterator();
_L4:
        if(!packIt.hasNext()) goto _L2; else goto _L1
_L1:
        if(!package_ContainsClass(classpathDir, (String)packIt.next(), fixedShortClassName) || ++count <= 1) goto _L4; else goto _L3
_L3:
        return false;
        return true;
    }

    public String get_FixedClassName(String originalFullClassName)
    {
        if(!fixed)
            return originalFullClassName;
        for(Iterator it = appRoots.iterator(); it.hasNext();)
        {
            NameHolder h = (NameHolder)it.next();
            if(h.contains_OriginalName(new StringTokenizer(originalFullClassName, "."), true))
                return h.get_FixedName(new StringTokenizer(originalFullClassName, "."), true);
        }

        return originalFullClassName.substring(originalFullClassName.lastIndexOf(".") + 1);
    }

    public String get_FixedPackageName(String originalPackageName)
    {
        if(!fixed)
            return originalPackageName;
        if(originalPackageName.equals(""))
            return "";
        for(Iterator it = appRoots.iterator(); it.hasNext();)
        {
            NameHolder h = (NameHolder)it.next();
            if(h.contains_OriginalName(new StringTokenizer(originalPackageName, "."), false))
                return h.get_FixedName(new StringTokenizer(originalPackageName, "."), false);
        }

        return originalPackageName;
    }

    public void fixNames()
    {
        if(fixed)
            return;
        String keywordArray[] = {
            "abstract", "default", "if", "private", "this", "boolean", "do", "implements", "protected", "throw", 
            "break", "double", "import", "public", "throws", "byte", "else", "instanceof", "return", "transient", 
            "case", "extends", "int", "short", "try", "catch", "final", "interface", "static", "void", 
            "char", "finally", "long", "strictfp", "volatile", "class", "float", "native", "super", "while", 
            "const", "for", "new", "switch", "continue", "goto", "package", "synchronized", "true", "false", 
            "null"
        };
        String as[] = keywordArray;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String element = as[j];
            keywords.add(element);
        }

        for(Iterator classIt = Scene.v().getLibraryClasses().iterator(); classIt.hasNext(); add_ClassName(((SootClass)classIt.next()).getName(), otherRoots));
        for(Iterator classIt = Scene.v().getApplicationClasses().iterator(); classIt.hasNext(); add_ClassName(((SootClass)classIt.next()).getName(), appRoots));
        for(Iterator arit = appRoots.iterator(); arit.hasNext(); ((NameHolder)arit.next()).fix_ClassNames(""));
        for(Iterator arit = appRoots.iterator(); arit.hasNext(); ((NameHolder)arit.next()).fix_PackageNames());
        fileSep = System.getProperty("file.separator").charAt(0);
        pathSep = System.getProperty("path.separator");
        classPath = System.getProperty("java.class.path");
        fixed = true;
    }

    private void add_ClassName(String className, ArrayList roots)
    {
        ArrayList children = roots;
        NameHolder curNode = null;
        for(StringTokenizer st = new StringTokenizer(className, "."); st.hasMoreTokens();)
        {
            String curName = st.nextToken();
            NameHolder child = null;
            boolean found = false;
            Iterator lit = children.iterator();
            do
            {
                if(!lit.hasNext())
                    break;
                child = (NameHolder)lit.next();
                if(!child.get_OriginalName().equals(curName))
                    continue;
                if(!st.hasMoreTokens())
                    child.set_ClassAttr();
                found = true;
                break;
            } while(true);
            if(!found)
            {
                child = new NameHolder(curName, curNode, !st.hasMoreTokens());
                children.add(child);
            }
            curNode = child;
            children = child.get_Children();
        }

    }

    public boolean package_ContainsClass(String classpathDir, String packageName, String className)
    {
        File p = new File(classpathDir);
        if(!p.exists())
            return false;
        packageName = packageName.replace('.', fileSep);
        if(packageName.length() > 0 && packageName.charAt(packageName.length() - 1) != fileSep)
            packageName = (new StringBuilder()).append(packageName).append(fileSep).toString();
        String name = (new StringBuilder()).append(packageName).append(className).append(".class").toString();
        if(p.isDirectory())
        {
            if(classpathDir.length() > 0 && classpathDir.charAt(classpathDir.length() - 1) != fileSep)
                classpathDir = (new StringBuilder()).append(classpathDir).append(fileSep).toString();
            return (new File((new StringBuilder()).append(classpathDir).append(name).toString())).exists();
        }
        JarFile jf = null;
        try
        {
            jf = new JarFile(p);
        }
        catch(IOException ioe)
        {
            return false;
        }
        return jf.getJarEntry(name) != null;
    }

    IterableSet patch_PackageContext(IterableSet currentContext)
    {
        IterableSet newContext = new IterableSet();
        Iterator it = currentContext.iterator();
        do
        {
            if(!it.hasNext())
                break;
            String currentPackage = (String)it.next();
            String newPackage = null;
            StringTokenizer st = new StringTokenizer(currentPackage, ".");
            if(!st.hasMoreTokens())
            {
                newContext.add(currentPackage);
                continue;
            }
            String firstToken = st.nextToken();
            Iterator arit = appRoots.iterator();
            do
            {
                if(!arit.hasNext())
                    break;
                NameHolder h = (NameHolder)arit.next();
                if(!h.get_PackageName().equals(firstToken))
                    continue;
                newPackage = h.get_OriginalPackageName(st);
                break;
            } while(true);
            if(newPackage != null)
                newContext.add(newPackage);
            else
                newContext.add(currentPackage);
        } while(true);
        return newContext;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dava/toolkits/base/misc/PackageNamer);
    private boolean fixed;
    private final ArrayList appRoots = new ArrayList();
    private final ArrayList otherRoots = new ArrayList();
    private final HashSet keywords = new HashSet();
    private char fileSep;
    private String classPath;
    private String pathSep;




}
