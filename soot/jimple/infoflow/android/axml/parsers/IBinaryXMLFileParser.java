// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IBinaryXMLFileParser.java

package soot.jimple.infoflow.android.axml.parsers;

import java.io.IOException;
import java.util.List;
import soot.jimple.infoflow.android.axml.AXmlDocument;

public interface IBinaryXMLFileParser
{

    public abstract void parseFile(byte abyte0[])
        throws IOException;

    public abstract AXmlDocument getDocument();

    public abstract List getNodesWithTag(String s);
}
