// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileTypeMap.java

package javax.activation;

import java.io.File;
import java.util.Map;
import java.util.WeakHashMap;

// Referenced classes of package javax.activation:
//            MimetypesFileTypeMap, SecuritySupport

public abstract class FileTypeMap
{

    public FileTypeMap()
    {
    }

    public abstract String getContentType(File file);

    public abstract String getContentType(String s);

    public static synchronized void setDefaultFileTypeMap(FileTypeMap fileTypeMap)
    {
        SecurityManager security = System.getSecurityManager();
        if(security != null)
            try
            {
                security.checkSetFactory();
            }
            catch(SecurityException ex)
            {
                ClassLoader cl = javax/activation/FileTypeMap.getClassLoader();
                if(cl == null || cl.getParent() == null || cl != fileTypeMap.getClass().getClassLoader())
                    throw ex;
            }
        map.remove(SecuritySupport.getContextClassLoader());
        defaultMap = fileTypeMap;
    }

    public static synchronized FileTypeMap getDefaultFileTypeMap()
    {
        if(defaultMap != null)
            return defaultMap;
        ClassLoader tccl = SecuritySupport.getContextClassLoader();
        FileTypeMap def = (FileTypeMap)map.get(tccl);
        if(def == null)
        {
            def = new MimetypesFileTypeMap();
            map.put(tccl, def);
        }
        return def;
    }

    private static FileTypeMap defaultMap = null;
    private static Map map = new WeakHashMap();

}
