// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommandMap.java

package javax.activation;

import java.util.Map;
import java.util.WeakHashMap;

// Referenced classes of package javax.activation:
//            MailcapCommandMap, SecuritySupport, CommandInfo, DataSource, 
//            DataContentHandler

public abstract class CommandMap
{

    public CommandMap()
    {
    }

    public static synchronized CommandMap getDefaultCommandMap()
    {
        if(defaultCommandMap != null)
            return defaultCommandMap;
        ClassLoader tccl = SecuritySupport.getContextClassLoader();
        CommandMap def = (CommandMap)map.get(tccl);
        if(def == null)
        {
            def = new MailcapCommandMap();
            map.put(tccl, def);
        }
        return def;
    }

    public static synchronized void setDefaultCommandMap(CommandMap commandMap)
    {
        SecurityManager security = System.getSecurityManager();
        if(security != null)
            try
            {
                security.checkSetFactory();
            }
            catch(SecurityException ex)
            {
                ClassLoader cl = javax/activation/CommandMap.getClassLoader();
                if(cl == null || cl.getParent() == null || cl != commandMap.getClass().getClassLoader())
                    throw ex;
            }
        map.remove(SecuritySupport.getContextClassLoader());
        defaultCommandMap = commandMap;
    }

    public abstract CommandInfo[] getPreferredCommands(String s);

    public CommandInfo[] getPreferredCommands(String mimeType, DataSource ds)
    {
        return getPreferredCommands(mimeType);
    }

    public abstract CommandInfo[] getAllCommands(String s);

    public CommandInfo[] getAllCommands(String mimeType, DataSource ds)
    {
        return getAllCommands(mimeType);
    }

    public abstract CommandInfo getCommand(String s, String s1);

    public CommandInfo getCommand(String mimeType, String cmdName, DataSource ds)
    {
        return getCommand(mimeType, cmdName);
    }

    public abstract DataContentHandler createDataContentHandler(String s);

    public DataContentHandler createDataContentHandler(String mimeType, DataSource ds)
    {
        return createDataContentHandler(mimeType);
    }

    public String[] getMimeTypes()
    {
        return null;
    }

    private static CommandMap defaultCommandMap = null;
    private static Map map = new WeakHashMap();

}
