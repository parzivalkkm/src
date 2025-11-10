// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamespaceContextImplementation.java

package com.sun.xml.fastinfoset.util;

import java.util.*;
import javax.xml.namespace.NamespaceContext;

public final class NamespaceContextImplementation
    implements NamespaceContext
{

    public NamespaceContextImplementation()
    {
        prefixes = new String[DEFAULT_SIZE];
        namespaceURIs = new String[DEFAULT_SIZE];
        contexts = new int[DEFAULT_SIZE];
        prefixes[0] = "xml";
        namespaceURIs[0] = "http://www.w3.org/XML/1998/namespace";
        prefixes[1] = "xmlns";
        namespaceURIs[1] = "http://www.w3.org/2000/xmlns/";
        currentContext = namespacePosition = 2;
    }

    public String getNamespaceURI(String prefix)
    {
        if(prefix == null)
            throw new IllegalArgumentException();
        for(int i = namespacePosition - 1; i >= 0; i--)
        {
            String declaredPrefix = prefixes[i];
            if(declaredPrefix.equals(prefix))
                return namespaceURIs[i];
        }

        return "";
    }

    public String getPrefix(String namespaceURI)
    {
        if(namespaceURI == null)
            throw new IllegalArgumentException();
        for(int i = namespacePosition - 1; i >= 0; i--)
        {
            String declaredNamespaceURI = namespaceURIs[i];
            if(!declaredNamespaceURI.equals(namespaceURI))
                continue;
            String declaredPrefix = prefixes[i];
            boolean isOutOfScope = false;
            int j = i + 1;
            do
            {
                if(j >= namespacePosition)
                    break;
                if(declaredPrefix.equals(prefixes[j]))
                {
                    isOutOfScope = true;
                    break;
                }
                j++;
            } while(true);
            if(!isOutOfScope)
                return declaredPrefix;
        }

        return null;
    }

    public String getNonDefaultPrefix(String namespaceURI)
    {
        if(namespaceURI == null)
            throw new IllegalArgumentException();
        for(int i = namespacePosition - 1; i >= 0; i--)
        {
            String declaredNamespaceURI = namespaceURIs[i];
            if(declaredNamespaceURI.equals(namespaceURI) && prefixes[i].length() > 0)
            {
                String declaredPrefix = prefixes[i];
                for(i++; i < namespacePosition; i++)
                    if(declaredPrefix.equals(prefixes[i]))
                        return null;

                return declaredPrefix;
            }
        }

        return null;
    }

    public Iterator getPrefixes(String namespaceURI)
    {
        if(namespaceURI == null)
            throw new IllegalArgumentException();
        List l = new ArrayList();
label0:
        for(int i = namespacePosition - 1; i >= 0; i--)
        {
            String declaredNamespaceURI = namespaceURIs[i];
            if(!declaredNamespaceURI.equals(namespaceURI))
                continue;
            String declaredPrefix = prefixes[i];
            for(int j = i + 1; j < namespacePosition; j++)
                if(declaredPrefix.equals(prefixes[j]))
                    continue label0;

            l.add(declaredPrefix);
        }

        return l.iterator();
    }

    public String getPrefix(int index)
    {
        return prefixes[index];
    }

    public String getNamespaceURI(int index)
    {
        return namespaceURIs[index];
    }

    public int getCurrentContextStartIndex()
    {
        return currentContext;
    }

    public int getCurrentContextEndIndex()
    {
        return namespacePosition;
    }

    public boolean isCurrentContextEmpty()
    {
        return currentContext == namespacePosition;
    }

    public void declarePrefix(String prefix, String namespaceURI)
    {
        prefix = prefix.intern();
        namespaceURI = namespaceURI.intern();
        if(prefix == "xml" || prefix == "xmlns")
            return;
        for(int i = currentContext; i < namespacePosition; i++)
        {
            String declaredPrefix = prefixes[i];
            if(declaredPrefix == prefix)
            {
                prefixes[i] = prefix;
                namespaceURIs[i] = namespaceURI;
                return;
            }
        }

        if(namespacePosition == namespaceURIs.length)
            resizeNamespaces();
        prefixes[namespacePosition] = prefix;
        namespaceURIs[namespacePosition++] = namespaceURI;
    }

    private void resizeNamespaces()
    {
        int newLength = (namespaceURIs.length * 3) / 2 + 1;
        String newPrefixes[] = new String[newLength];
        System.arraycopy(prefixes, 0, newPrefixes, 0, prefixes.length);
        prefixes = newPrefixes;
        String newNamespaceURIs[] = new String[newLength];
        System.arraycopy(namespaceURIs, 0, newNamespaceURIs, 0, namespaceURIs.length);
        namespaceURIs = newNamespaceURIs;
    }

    public void pushContext()
    {
        if(contextPosition == contexts.length)
            resizeContexts();
        contexts[contextPosition++] = currentContext = namespacePosition;
    }

    private void resizeContexts()
    {
        int newContexts[] = new int[(contexts.length * 3) / 2 + 1];
        System.arraycopy(contexts, 0, newContexts, 0, contexts.length);
        contexts = newContexts;
    }

    public void popContext()
    {
        if(contextPosition > 0)
            namespacePosition = currentContext = contexts[--contextPosition];
    }

    public void reset()
    {
        currentContext = namespacePosition = 2;
    }

    private static int DEFAULT_SIZE = 8;
    private String prefixes[];
    private String namespaceURIs[];
    private int namespacePosition;
    private int contexts[];
    private int contextPosition;
    private int currentContext;

}
