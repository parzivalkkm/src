// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.namespace;

import java.io.*;
import java.security.AccessController;
import java.security.PrivilegedAction;

public class QName
    implements Serializable
{

    public QName(String s, String s1)
    {
        this(s, s1, "");
    }

    public QName(String s, String s1, String s2)
    {
        if(s == null)
            namespaceURI = "";
        else
            namespaceURI = s;
        if(s1 == null)
            throw new IllegalArgumentException("local part cannot be \"null\" when creating a QName");
        localPart = s1;
        if(s2 == null)
        {
            throw new IllegalArgumentException("prefix cannot be \"null\" when creating a QName");
        } else
        {
            prefix = s2;
            return;
        }
    }

    public QName(String s)
    {
        this("", s, "");
    }

    public String getNamespaceURI()
    {
        return namespaceURI;
    }

    public String getLocalPart()
    {
        return localPart;
    }

    public String getPrefix()
    {
        return prefix;
    }

    public final boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(obj instanceof QName)
        {
            QName qname = (QName)obj;
            return localPart.equals(qname.localPart) && namespaceURI.equals(qname.namespaceURI);
        } else
        {
            return false;
        }
    }

    public final int hashCode()
    {
        return namespaceURI.hashCode() ^ localPart.hashCode();
    }

    public String toString()
    {
        String s = qNameAsString;
        if(s == null)
        {
            int i = namespaceURI.length();
            if(i == 0)
            {
                s = localPart;
            } else
            {
                StringBuffer stringbuffer = new StringBuffer(i + localPart.length() + 2);
                stringbuffer.append('{');
                stringbuffer.append(namespaceURI);
                stringbuffer.append('}');
                stringbuffer.append(localPart);
                s = stringbuffer.toString();
            }
            qNameAsString = s;
        }
        return s;
    }

    public static QName valueOf(String s)
    {
        if(s == null)
            throw new IllegalArgumentException("cannot create QName from \"null\" or \"\" String");
        if(s.length() == 0)
            return new QName("", s, "");
        if(s.charAt(0) != '{')
            return new QName("", s, "");
        if(s.startsWith("{}"))
            throw new IllegalArgumentException("Namespace URI .equals(XMLConstants.NULL_NS_URI), .equals(\"\"), only the local part, \"" + s.substring(2 + "".length()) + "\", " + "should be provided.");
        int i = s.indexOf('}');
        if(i == -1)
            throw new IllegalArgumentException("cannot create QName from \"" + s + "\", missing closing \"}\"");
        else
            return new QName(s.substring(1, i), s.substring(i + 1), "");
    }

    private void readObject(ObjectInputStream objectinputstream)
        throws IOException, ClassNotFoundException
    {
        objectinputstream.defaultReadObject();
        if(prefix == null)
            prefix = "";
    }

    private static final long serialVersionUID;
    private static final long defaultSerialVersionUID = 0x816da82dfc3bdd6cL;
    private static final long compatabilitySerialVersionUID = 0x3d521a30bc76fdffL;
    private final String namespaceURI;
    private final String localPart;
    private String prefix;
    private transient String qNameAsString;

    static 
    {
        String s = null;
        try
        {
            s = (String)AccessController.doPrivileged(new PrivilegedAction() {

                public Object run()
                {
                    return System.getProperty("org.apache.xml.namespace.QName.useCompatibleSerialVersionUID");
                }

            }
);
        }
        catch(Exception exception) { }
        serialVersionUID = "1.0".equals(s) ? 0x3d521a30bc76fdffL : 0x816da82dfc3bdd6cL;
    }
}
