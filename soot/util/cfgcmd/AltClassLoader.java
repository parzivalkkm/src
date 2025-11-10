// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AltClassLoader.java

package soot.util.cfgcmd;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.G;
import soot.Singletons;

public class AltClassLoader extends ClassLoader
{

    public AltClassLoader(soot.Singletons.Global g)
    {
    }

    public static AltClassLoader v()
    {
        return G.v().soot_util_cfgcmd_AltClassLoader();
    }

    public void setAltClassPath(String altClassPath)
    {
        List locationList = new LinkedList();
        String location;
        for(StringTokenizer tokens = new StringTokenizer(altClassPath, File.pathSeparator, false); tokens.hasMoreTokens(); locationList.add(location))
            location = tokens.nextToken();

        locations = (String[])locationList.toArray(new String[locationList.size()]);
    }

    public void setAltClasses(String classNames[])
    {
        nameToMangledName.clear();
        String as[] = classNames;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String origName = as[j];
            String mangledName = mangleName(origName);
            nameToMangledName.put(origName, mangledName);
            mangledNameToName.put(mangledName, origName);
        }

    }

    private static String mangleName(String origName)
        throws IllegalArgumentException
    {
        char dot = '.';
        char dotReplacement = '_';
        int lastDot = origName.lastIndexOf('.');
        StringBuilder mangledName = new StringBuilder(origName);
        int replacements = 0;
        for(int nextDot = lastDot; (nextDot = origName.lastIndexOf('.', nextDot - 1)) >= 0;)
        {
            mangledName.setCharAt(nextDot, '_');
            replacements++;
        }

        if(replacements <= 0)
            throw new IllegalArgumentException((new StringBuilder()).append("AltClassLoader.mangleName()'s crude classname mangling cannot deal with ").append(origName).toString());
        else
            return mangledName.toString();
    }

    protected Class findClass(String maybeMangledName)
        throws ClassNotFoundException
    {
        String name;
        String pathTail;
        String as[];
        int i;
        int j;
        Class result = (Class)alreadyFound.get(maybeMangledName);
        if(result != null)
            return result;
        name = (String)mangledNameToName.get(maybeMangledName);
        if(name == null)
            name = maybeMangledName;
        pathTail = (new StringBuilder()).append("/").append(name.replace('.', File.separatorChar)).append(".class").toString();
        as = locations;
        i = as.length;
        j = 0;
_L3:
        if(j >= i) goto _L2; else goto _L1
_L1:
        String path;
        String element = as[j];
        path = (new StringBuilder()).append(element).append(pathTail).toString();
        FileInputStream stream;
        Throwable throwable;
        stream = new FileInputStream(path);
        throwable = null;
        Class class1;
        try
        {
            byte classBytes[] = new byte[stream.available()];
            stream.read(classBytes);
            replaceAltClassNames(classBytes);
            Class result = defineClass(maybeMangledName, classBytes, 0, classBytes.length);
            alreadyFound.put(maybeMangledName, result);
            class1 = result;
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(stream != null)
            if(throwable != null)
                try
                {
                    stream.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                stream.close();
        return class1;
        Exception exception;
        exception;
        if(stream != null)
            if(throwable != null)
                try
                {
                    stream.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                stream.close();
        throw exception;
        Object obj;
        obj;
        continue; /* Loop/switch isn't completed */
        obj;
        j++;
          goto _L3
_L2:
        throw new ClassNotFoundException((new StringBuilder()).append("Unable to find class").append(name).append(" in alternate classpath").toString());
    }

    public Class loadClass(String name)
        throws ClassNotFoundException
    {
        String nameForParent = (String)nameToMangledName.get(name);
        if(nameForParent == null)
            nameForParent = name;
        return super.loadClass(nameForParent, false);
    }

    private void replaceAltClassNames(byte classBytes[])
    {
        String origName;
        String mangledName;
        for(Iterator iterator = nameToMangledName.entrySet().iterator(); iterator.hasNext(); findAndReplace(classBytes, stringToTypeStringPattern(origName), stringToTypeStringPattern(mangledName)))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            origName = ((String)entry.getKey()).replace('.', '/');
            mangledName = ((String)entry.getValue()).replace('.', '/');
            findAndReplace(classBytes, stringToUtf8Pattern(origName), stringToUtf8Pattern(mangledName));
        }

    }

    private static byte[] stringToUtf8Pattern(String s)
    {
        byte origBytes[] = s.getBytes();
        int length = origBytes.length;
        byte CONSTANT_Utf8 = 1;
        byte result[] = new byte[length + 3];
        result[0] = 1;
        result[1] = (byte)(length & 0xff00);
        result[2] = (byte)(length & 0xff);
        System.arraycopy(origBytes, 0, result, 3, length);
        return result;
    }

    private static byte[] stringToTypeStringPattern(String s)
    {
        byte origBytes[] = s.getBytes();
        int length = origBytes.length;
        byte result[] = new byte[length + 2];
        result[0] = 76;
        System.arraycopy(origBytes, 0, result, 1, length);
        result[length + 1] = 59;
        return result;
    }

    private static void findAndReplace(byte text[], byte pattern[], byte replacement[])
        throws IllegalArgumentException
    {
        int patternLength = pattern.length;
        if(patternLength != replacement.length)
            throw new IllegalArgumentException("findAndReplace(): The lengths of the pattern and replacement must match.");
        for(int match = 0; (match = findMatch(text, pattern, match)) >= 0; match += patternLength)
            replace(text, replacement, match);

    }

    private static int findMatch(byte text[], byte pattern[], int start)
    {
        int textLength = text.length;
        int patternLength = pattern.length;
        int base = start;
label0:
        do
        {
label1:
            {
                if(base >= textLength)
                    break label0;
                int t = base;
                for(int p = 0; p < patternLength; p++)
                {
                    if(text[t] != pattern[p])
                        break label1;
                    t++;
                }

                return base;
            }
            base++;
        } while(true);
        return -1;
    }

    private static void replace(byte text[], byte replacement[], int start)
    {
        int t = start;
        for(int p = 0; p < replacement.length; p++)
        {
            text[t] = replacement[p];
            t++;
        }

    }

    public static void main(String argv[])
        throws ClassNotFoundException
    {
        v().setAltClassPath(argv[0]);
        for(int i = 1; i < argv.length; i++)
        {
            v().setAltClasses(new String[] {
                argv[i]
            });
            logger.debug((new StringBuilder()).append("main() loadClass(").append(argv[i]).append(")").toString());
            v().loadClass(argv[i]);
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/util/cfgcmd/AltClassLoader);
    private static final boolean DEBUG = false;
    private String locations[];
    private final Map alreadyFound = new HashMap();
    private final Map nameToMangledName = new HashMap();
    private final Map mangledNameToName = new HashMap();

}
