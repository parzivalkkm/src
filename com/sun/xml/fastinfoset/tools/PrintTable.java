// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrintTable.java

package com.sun.xml.fastinfoset.tools;

import com.sun.xml.fastinfoset.QualifiedName;
import com.sun.xml.fastinfoset.util.*;
import com.sun.xml.fastinfoset.vocab.ParserVocabulary;
import java.io.File;
import java.io.PrintStream;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

// Referenced classes of package com.sun.xml.fastinfoset.tools:
//            VocabularyGenerator

public class PrintTable
{

    public PrintTable()
    {
    }

    public static void printVocabulary(ParserVocabulary vocabulary)
    {
        printArray("Attribute Name Table", vocabulary.attributeName);
        printArray("Attribute Value Table", vocabulary.attributeValue);
        printArray("Character Content Chunk Table", vocabulary.characterContentChunk);
        printArray("Element Name Table", vocabulary.elementName);
        printArray("Local Name Table", vocabulary.localName);
        printArray("Namespace Name Table", vocabulary.namespaceName);
        printArray("Other NCName Table", vocabulary.otherNCName);
        printArray("Other String Table", vocabulary.otherString);
        printArray("Other URI Table", vocabulary.otherURI);
        printArray("Prefix Table", vocabulary.prefix);
    }

    public static void printArray(String title, StringArray a)
    {
        System.out.println(title);
        for(int i = 0; i < a.getSize(); i++)
            System.out.println((new StringBuilder()).append("").append(i + 1).append(": ").append(a.getArray()[i]).toString());

    }

    public static void printArray(String title, PrefixArray a)
    {
        System.out.println(title);
        for(int i = 0; i < a.getSize(); i++)
            System.out.println((new StringBuilder()).append("").append(i + 1).append(": ").append(a.getArray()[i]).toString());

    }

    public static void printArray(String title, CharArrayArray a)
    {
        System.out.println(title);
        for(int i = 0; i < a.getSize(); i++)
            System.out.println((new StringBuilder()).append("").append(i + 1).append(": ").append(a.getArray()[i]).toString());

    }

    public static void printArray(String title, ContiguousCharArrayArray a)
    {
        System.out.println(title);
        for(int i = 0; i < a.getSize(); i++)
            System.out.println((new StringBuilder()).append("").append(i + 1).append(": ").append(a.getString(i)).toString());

    }

    public static void printArray(String title, QualifiedNameArray a)
    {
        System.out.println(title);
        for(int i = 0; i < a.getSize(); i++)
        {
            QualifiedName name = a.getArray()[i];
            System.out.println((new StringBuilder()).append("").append(name.index + 1).append(": {").append(name.namespaceName).append("}").append(name.prefix).append(":").append(name.localName).toString());
        }

    }

    public static void main(String args[])
    {
        try
        {
            SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
            saxParserFactory.setNamespaceAware(true);
            SAXParser saxParser = saxParserFactory.newSAXParser();
            ParserVocabulary referencedVocabulary = new ParserVocabulary();
            VocabularyGenerator vocabularyGenerator = new VocabularyGenerator(referencedVocabulary);
            File f = new File(args[0]);
            saxParser.parse(f, vocabularyGenerator);
            printVocabulary(referencedVocabulary);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
