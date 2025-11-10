// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GMLParserConstants.java

package org.graphstream.stream.file.gml;


public interface GMLParserConstants
{

    public static final int EOF = 0;
    public static final int EOL = 5;
    public static final int DIGIT = 6;
    public static final int HEXDIGIT = 7;
    public static final int LSQBR = 8;
    public static final int RSQBR = 9;
    public static final int REAL = 10;
    public static final int STRING = 11;
    public static final int GRAPH = 12;
    public static final int DIGRAPH = 13;
    public static final int KEY = 14;
    public static final int COMMENT = 15;
    public static final int DEFAULT = 0;
    public static final String tokenImage[] = {
        "<EOF>", "\" \"", "\"\\r\"", "\"\\t\"", "\"\\n\"", "<EOL>", "<DIGIT>", "<HEXDIGIT>", "\"[\"", "\"]\"", 
        "<REAL>", "<STRING>", "\"graph\"", "\"digraph\"", "<KEY>", "<COMMENT>"
    };

}
