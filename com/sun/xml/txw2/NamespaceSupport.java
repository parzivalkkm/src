// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamespaceSupport.java

package com.sun.xml.txw2;

import java.util.*;

final class NamespaceSupport
{
    final class Context
    {

        void setParent(Context parent)
        {
            this.parent = parent;
            declarations = null;
            prefixTable = parent.prefixTable;
            uriTable = parent.uriTable;
            elementNameTable = parent.elementNameTable;
            attributeNameTable = parent.attributeNameTable;
            defaultNS = parent.defaultNS;
            declSeen = false;
        }

        void clear()
        {
            parent = null;
            prefixTable = null;
            uriTable = null;
            elementNameTable = null;
            attributeNameTable = null;
            defaultNS = "";
        }

        void declarePrefix(String prefix, String uri)
        {
            if(!declSeen)
                copyTables();
            if(declarations == null)
                declarations = new Vector();
            prefix = prefix.intern();
            uri = uri.intern();
            if("".equals(prefix))
            {
                defaultNS = uri;
            } else
            {
                prefixTable.put(prefix, uri);
                uriTable.put(uri, prefix);
            }
            declarations.addElement(prefix);
        }

        String[] processName(String qName, boolean isAttribute)
        {
            Hashtable table;
            if(isAttribute)
                table = attributeNameTable;
            else
                table = elementNameTable;
            String name[] = (String[])table.get(qName);
            if(name != null)
                return name;
            name = new String[3];
            name[2] = qName.intern();
            int index = qName.indexOf(':');
            if(index == -1)
            {
                if(isAttribute)
                {
                    if(qName == "xmlns" && namespaceDeclUris)
                        name[0] = "http://www.w3.org/xmlns/2000/";
                    else
                        name[0] = "";
                } else
                {
                    name[0] = defaultNS;
                }
                name[1] = name[2];
            } else
            {
                String prefix = qName.substring(0, index);
                String local = qName.substring(index + 1);
                String uri;
                if("".equals(prefix))
                    uri = defaultNS;
                else
                    uri = (String)prefixTable.get(prefix);
                if(uri == null || !isAttribute && "xmlns".equals(prefix))
                    return null;
                name[0] = uri;
                name[1] = local.intern();
            }
            table.put(name[2], name);
            return name;
        }

        String getURI(String prefix)
        {
            if("".equals(prefix))
                return defaultNS;
            if(prefixTable == null)
                return null;
            else
                return (String)prefixTable.get(prefix);
        }

        String getPrefix(String uri)
        {
            if(uriTable != null)
            {
                String uriPrefix = (String)uriTable.get(uri);
                if(uriPrefix == null)
                    return null;
                String verifyNamespace = (String)prefixTable.get(uriPrefix);
                if(uri.equals(verifyNamespace))
                    return uriPrefix;
            }
            return null;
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
        final NamespaceSupport this$0;

        Context()
        {
            this.this$0 = NamespaceSupport.this;
            super();
            defaultNS = "";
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
        int max = contexts.length;
        contextPos++;
        if(contextPos >= max)
        {
            Context newContexts[] = new Context[max * 2];
            System.arraycopy(contexts, 0, newContexts, 0, max);
            max *= 2;
            contexts = newContexts;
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

    public boolean declarePrefix(String prefix, String uri)
    {
        if(prefix.equals("xml") || prefix.equals("xmlns"))
        {
            return false;
        } else
        {
            currentContext.declarePrefix(prefix, uri);
            return true;
        }
    }

    public String[] processName(String qName, String parts[], boolean isAttribute)
    {
        String myParts[] = currentContext.processName(qName, isAttribute);
        if(myParts == null)
        {
            return null;
        } else
        {
            parts[0] = myParts[0];
            parts[1] = myParts[1];
            parts[2] = myParts[2];
            return parts;
        }
    }

    public String getURI(String prefix)
    {
        return currentContext.getURI(prefix);
    }

    public Enumeration getPrefixes()
    {
        return currentContext.getPrefixes();
    }

    public String getPrefix(String uri)
    {
        return currentContext.getPrefix(uri);
    }

    public Enumeration getPrefixes(String uri)
    {
        Vector prefixes = new Vector();
        Enumeration allPrefixes = getPrefixes();
        do
        {
            if(!allPrefixes.hasMoreElements())
                break;
            String prefix = (String)allPrefixes.nextElement();
            if(uri.equals(getURI(prefix)))
                prefixes.addElement(prefix);
        } while(true);
        return prefixes.elements();
    }

    public Enumeration getDeclaredPrefixes()
    {
        return currentContext.getDeclaredPrefixes();
    }

    public void setNamespaceDeclUris(boolean value)
    {
        if(contextPos != 0)
            throw new IllegalStateException();
        if(value == namespaceDeclUris)
            return;
        namespaceDeclUris = value;
        if(value)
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
