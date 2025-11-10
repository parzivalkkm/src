// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vocabulary.java

package org.jvnet.fastinfoset;

import java.util.LinkedHashSet;
import java.util.Set;

public class Vocabulary
{

    public Vocabulary()
    {
    }

    public final Set restrictedAlphabets = new LinkedHashSet();
    public final Set encodingAlgorithms = new LinkedHashSet();
    public final Set prefixes = new LinkedHashSet();
    public final Set namespaceNames = new LinkedHashSet();
    public final Set localNames = new LinkedHashSet();
    public final Set otherNCNames = new LinkedHashSet();
    public final Set otherURIs = new LinkedHashSet();
    public final Set attributeValues = new LinkedHashSet();
    public final Set otherStrings = new LinkedHashSet();
    public final Set characterContentChunks = new LinkedHashSet();
    public final Set elements = new LinkedHashSet();
    public final Set attributes = new LinkedHashSet();
}
