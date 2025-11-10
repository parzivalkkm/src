// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import java.util.*;

public class NamespaceSupport
{
    final class Context
    {

        void setParent(Context context)
        {
            parent = context;
            declarations = null;
            prefixTable = context.prefixTable;
            uriTable = context.uriTable;
            elementNameTable = context.elementNameTable;
            attributeNameTable = context.attributeNameTable;
            defaultNS = context.defaultNS;
            declSeen = false;
        }

        void clear()
        {
            parent = null;
            prefixTable = null;
            uriTable = null;
            elementNameTable = null;
            attributeNameTable = null;
            defaultNS = null;
        }

        void declarePrefix(String s, String s1)
        {
            if(!declSeen)
                copyTables();
            if(declarations == null)
                declarations = new Vector();
            s = s.intern();
            s1 = s1.intern();
            if("".equals(s))
            {
                if("".equals(s1))
                    defaultNS = null;
                else
                    defaultNS = s1;
            } else
            {
                prefixTable.put(s, s1);
                uriTable.put(s1, s);
            }
            declarations.addElement(s);
        }

        String[] processName(String s, boolean flag)
        {
            Hashtable hashtable;
            if(flag)
                hashtable = attributeNameTable;
            else
                hashtable = elementNameTable;
            String as[] = (String[])hashtable.get(s);
            if(as != null)
                return as;
            as = new String[3];
            as[2] = s.intern();
            int i = s.indexOf(':');
            if(i == -1)
            {
                if(flag)
                {
                    if(s == "xmlns" && namespaceDeclUris)
                        as[0] = "http://www.w3.org/xmlns/2000/";
                    else
                        as[0] = "";
                } else
                if(defaultNS == null)
                    as[0] = "";
                else
                    as[0] = defaultNS;
                as[1] = as[2];
            } else
            {
                String s1 = s.substring(0, i);
                String s2 = s.substring(i + 1);
                String s3;
                if("".equals(s1))
                    s3 = defaultNS;
                else
                    s3 = (String)prefixTable.get(s1);
                if(s3 == null || !flag && "xmlns".equals(s1))
                    return null;
                as[0] = s3;
                as[1] = s2.intern();
            }
            hashtable.put(as[2], as);
            return as;
        }

        String getURI(String s)
        {
            if("".equals(s))
                return defaultNS;
            if(prefixTable == null)
                return null;
            else
                return (String)prefixTable.get(s);
        }

        String getPrefix(String s)
        {
            if(uriTable == null)
                return null;
            else
                return (String)uriTable.get(s);
        }

        Enumeration getDeclaredPrefixes()
        {
            if(declarations == null)
                return NamespaceSupport.EMPTY_ENUMERATION;
            else
                return declarations.elements();
        }

        Enumeration getPrefixes()
        {
            if(prefixTable == null)
                return NamespaceSupport.EMPTY_ENUMERATION;
            else
                return prefixTable.keys();
        }

        private void copyTables()
        {
            if(prefixTable != null)
                prefixTable = (Hashtable)prefixTable.clone();
            else
                prefixTable = new Hashtable();
            if(uriTable != null)
                uriTable = (Hashtable)uriTable.clone();
            else
                uriTable = new Hashtable();
            elementNameTable = new Hashtable();
            attributeNameTable = new Hashtable();
            declSeen = true;
        }

        Hashtable prefixTable;
        Hashtable uriTable;
        Hashtable elementNameTable;
        Hashtable attributeNameTable;
        String defaultNS;
        private Vector declarations;
        private boolean declSeen;
        private Context parent;

        Context()
        {
            defaultNS = null;
            declarations = null;
            declSeen = false;
            parent = null;
            copyTables();
        }
    }


    public NamespaceSupport()
    {
        reset();
    }

    public void reset()
    {
        contexts = new Context[32];
        namespaceDeclUris = false;
        contextPos = 0;
        contexts[contextPos] = currentContext = new Context();
        currentContext.declarePrefix("xml", "http://www.w3.org/XML/1998/namespace");
    }

    public void pushContext()
    {
        int i = contexts.length;
        contextPos++;
        if(contextPos >= i)
        {
            Context acontext[] = new Context[i * 2];
            System.arraycopy(contexts, 0, acontext, 0, i);
            i *= 2;
            contexts = acontext;
        }
        currentContext = contexts[contextPos];
        if(currentContext == null)
            contexts[contextPos] = currentContext = new Context();
        if(contextPos > 0)
            currentContext.setParent(contexts[contextPos - 1]);
    }

    public void popContext()
    {
        contexts[contextPos].clear();
        contextPos--;
        if(contextPos < 0)
        {
            throw new EmptyStackException();
        } else
        {
            currentContext = contexts[contextPos];
            return;
        }
    }

    public boolean declarePrefix(String s, String s1)
    {
        if(s.equals("xml") || s.equals("xmlns"))
        {
            return false;
        } else
        {
            currentContext.declarePrefix(s, s1);
            return true;
        }
    }

    public String[] processName(String s, String as[], boolean flag)
    {
        String as1[] = currentContext.processName(s, flag);
        if(as1 == null)
        {
            return null;
        } else
        {
            as[0] = as1[0];
            as[1] = as1[1];
            as[2] = as1[2];
            return as;
        }
    }

    public String getURI(String s)
    {
        return currentContext.getURI(s);
    }

    public Enumeration getPrefixes()
    {
        return currentContext.getPrefixes();
    }

    public String getPrefix(String s)
    {
        return currentContext.getPrefix(s);
    }

    public Enumeration getPrefixes(String s)
    {
        Vector vector = new Vector();
        for(Enumeration enumeration = getPrefixes(); enumeration.hasMoreElements();)
        {
            String s1 = (String)enumeration.nextElement();
            if(s.equals(getURI(s1)))
                vector.addElement(s1);
        }

        return vector.elements();
    }

    public Enumeration getDeclaredPrefixes()
    {
        return currentContext.getDeclaredPrefixes();
    }

    public void setNamespaceDeclUris(boolean flag)
    {
        if(contextPos != 0)
            throw new IllegalStateException();
        if(flag == namespaceDeclUris)
            return;
        namespaceDeclUris = flag;
        if(flag)
        {
            currentContext.declarePrefix("xmlns", "http://www.w3.org/xmlns/2000/");
        } else
        {
            contexts[contextPos] = currentContext = new Context();
            currentContext.declarePrefix("xml", "http://www.w3.org/XML/1998/namespace");
        }
    }

    public boolean isNamespaceDeclUris()
    {
        return namespaceDeclUris;
    }

    public static final String XMLNS = "http://www.w3.org/XML/1998/namespace";
    public static final String NSDECL = "http://www.w3.org/xmlns/2000/";
    private static final Enumeration EMPTY_ENUMERATION = (new Vector()).elements();
    private Context contexts[];
    private Context currentContext;
    private int contextPos;
    private boolean namespaceDeclUris;



}
