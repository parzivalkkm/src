// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MimetypesFileTypeMap.java

package javax.activation;

import com.sun.activation.registries.LogSupport;
import com.sun.activation.registries.MimeTypeFile;
import java.io.*;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Vector;

// Referenced classes of package javax.activation:
//            FileTypeMap, SecuritySupport

public class MimetypesFileTypeMap extends FileTypeMap
{

    public MimetypesFileTypeMap()
    {
        Vector dbv = new Vector(5);
        MimeTypeFile mf = null;
        dbv.addElement(null);
        LogSupport.log("MimetypesFileTypeMap: load HOME");
        try
        {
            String user_home = System.getProperty("user.home");
            if(user_home != null)
            {
                String path = (new StringBuilder()).append(user_home).append(File.separator).append(".mime.types").toString();
                mf = loadFile(path);
                if(mf != null)
                    dbv.addElement(mf);
            }
        }
        catch(SecurityException securityexception) { }
        LogSupport.log("MimetypesFileTypeMap: load SYS");
        try
        {
            if(confDir != null)
            {
                mf = loadFile((new StringBuilder()).append(confDir).append("mime.types").toString());
                if(mf != null)
                    dbv.addElement(mf);
            }
        }
        catch(SecurityException securityexception1) { }
        LogSupport.log("MimetypesFileTypeMap: load JAR");
        loadAllResources(dbv, "META-INF/mime.types");
        LogSupport.log("MimetypesFileTypeMap: load DEF");
        mf = loadResource("/META-INF/mimetypes.default");
        if(mf != null)
            dbv.addElement(mf);
        DB = new MimeTypeFile[dbv.size()];
        dbv.copyInto(DB);
    }

    private MimeTypeFile loadResource(String name)
    {
        InputStream clis = null;
        MimeTypeFile mimetypefile;
        clis = SecuritySupport.getResourceAsStream(getClass(), name);
        if(clis == null)
            break MISSING_BLOCK_LABEL_71;
        MimeTypeFile mf = new MimeTypeFile(clis);
        if(LogSupport.isLoggable())
            LogSupport.log((new StringBuilder()).append("MimetypesFileTypeMap: successfully loaded mime types file: ").append(name).toString());
        mimetypefile = mf;
        try
        {
            if(clis != null)
                clis.close();
        }
        catch(IOException ioexception3) { }
        return mimetypefile;
        if(LogSupport.isLoggable())
            LogSupport.log((new StringBuilder()).append("MimetypesFileTypeMap: not loading mime types file: ").append(name).toString());
        try
        {
            if(clis != null)
                clis.close();
        }
        catch(IOException ioexception) { }
        break MISSING_BLOCK_LABEL_222;
        IOException e;
        e;
        if(LogSupport.isLoggable())
            LogSupport.log((new StringBuilder()).append("MimetypesFileTypeMap: can't load ").append(name).toString(), e);
        try
        {
            if(clis != null)
                clis.close();
        }
        catch(IOException ioexception1) { }
        break MISSING_BLOCK_LABEL_222;
        SecurityException sex;
        sex;
        if(LogSupport.isLoggable())
            LogSupport.log((new StringBuilder()).append("MimetypesFileTypeMap: can't load ").append(name).toString(), sex);
        try
        {
            if(clis != null)
                clis.close();
        }
        catch(IOException ioexception2) { }
        break MISSING_BLOCK_LABEL_222;
        Exception exception;
        exception;
        try
        {
            if(clis != null)
                clis.close();
        }
        catch(IOException ioexception4) { }
        throw exception;
        return null;
    }

    private void loadAllResources(Vector v, String name)
    {
        boolean anyLoaded = false;
        java.net.URL urls[];
        ClassLoader cld = null;
        cld = SecuritySupport.getContextClassLoader();
        if(cld == null)
            cld = getClass().getClassLoader();
        if(cld != null)
            urls = SecuritySupport.getResources(cld, name);
        else
            urls = SecuritySupport.getSystemResources(name);
        if(urls == null) goto _L2; else goto _L1
_L1:
        int i;
        if(LogSupport.isLoggable())
            LogSupport.log("MimetypesFileTypeMap: getResources");
        i = 0;
_L4:
        java.net.URL url;
        InputStream clis;
        if(i >= urls.length)
            break; /* Loop/switch isn't completed */
        url = urls[i];
        clis = null;
        if(LogSupport.isLoggable())
            LogSupport.log((new StringBuilder()).append("MimetypesFileTypeMap: URL ").append(url).toString());
        clis = SecuritySupport.openStream(url);
        if(clis != null)
        {
            v.addElement(new MimeTypeFile(clis));
            anyLoaded = true;
            if(LogSupport.isLoggable())
                LogSupport.log((new StringBuilder()).append("MimetypesFileTypeMap: successfully loaded mime types from URL: ").append(url).toString());
        } else
        if(LogSupport.isLoggable())
            LogSupport.log((new StringBuilder()).append("MimetypesFileTypeMap: not loading mime types from URL: ").append(url).toString());
        try
        {
            if(clis != null)
                clis.close();
        }
        catch(IOException ioexception) { }
          goto _L3
        IOException ioex;
        ioex;
        if(LogSupport.isLoggable())
            LogSupport.log((new StringBuilder()).append("MimetypesFileTypeMap: can't load ").append(url).toString(), ioex);
        try
        {
            if(clis != null)
                clis.close();
        }
        catch(IOException ioexception1) { }
          goto _L3
        SecurityException sex;
        sex;
        if(LogSupport.isLoggable())
            LogSupport.log((new StringBuilder()).append("MimetypesFileTypeMap: can't load ").append(url).toString(), sex);
        try
        {
            if(clis != null)
                clis.close();
        }
        catch(IOException ioexception2) { }
          goto _L3
        Exception exception;
        exception;
        try
        {
            if(clis != null)
                clis.close();
        }
        catch(IOException ioexception3) { }
        throw exception;
_L3:
        i++;
        if(true) goto _L4; else goto _L2
        Exception ex;
        ex;
        if(LogSupport.isLoggable())
            LogSupport.log((new StringBuilder()).append("MimetypesFileTypeMap: can't load ").append(name).toString(), ex);
_L2:
        if(!anyLoaded)
        {
            LogSupport.log("MimetypesFileTypeMap: !anyLoaded");
            MimeTypeFile mf = loadResource((new StringBuilder()).append("/").append(name).toString());
            if(mf != null)
                v.addElement(mf);
        }
        return;
    }

    private MimeTypeFile loadFile(String name)
    {
        MimeTypeFile mtf = null;
        try
        {
            mtf = new MimeTypeFile(name);
        }
        catch(IOException ioexception) { }
        return mtf;
    }

    public MimetypesFileTypeMap(String mimeTypeFileName)
        throws IOException
    {
        this();
        DB[0] = new MimeTypeFile(mimeTypeFileName);
    }

    public MimetypesFileTypeMap(InputStream is)
    {
        this();
        try
        {
            DB[0] = new MimeTypeFile(is);
        }
        catch(IOException ioexception) { }
    }

    public synchronized void addMimeTypes(String mime_types)
    {
        if(DB[0] == null)
            DB[0] = new MimeTypeFile();
        DB[0].appendToRegistry(mime_types);
    }

    public String getContentType(File f)
    {
        return getContentType(f.getName());
    }

    public synchronized String getContentType(String filename)
    {
        int dot_pos = filename.lastIndexOf(".");
        if(dot_pos < 0)
            return "application/octet-stream";
        String file_ext = filename.substring(dot_pos + 1);
        if(file_ext.length() == 0)
            return "application/octet-stream";
        for(int i = 0; i < DB.length; i++)
        {
            if(DB[i] == null)
                continue;
            String result = DB[i].getMIMETypeString(file_ext);
            if(result != null)
                return result;
        }

        return "application/octet-stream";
    }

    private MimeTypeFile DB[];
    private static final int PROG = 0;
    private static final String defaultType = "application/octet-stream";
    private static final String confDir;

    static 
    {
        String dir = null;
        try
        {
            dir = (String)AccessController.doPrivileged(new PrivilegedAction() {

                public Object run()
                {
                    String home = System.getProperty("java.home");
                    String newdir = (new StringBuilder()).append(home).append(File.separator).append("conf").toString();
                    File conf = new File(newdir);
                    if(conf.exists())
                        return (new StringBuilder()).append(newdir).append(File.separator).toString();
                    else
                        return (new StringBuilder()).append(home).append(File.separator).append("lib").append(File.separator).toString();
                }

            }
);
        }
        catch(Exception exception) { }
        confDir = dir;
    }
}
