// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vocabulary.java

package com.sun.xml.fastinfoset.vocab;


public abstract class Vocabulary
{

    public Vocabulary()
    {
    }

    public boolean hasInitialVocabulary()
    {
        return _hasInitialReadOnlyVocabulary;
    }

    protected void setInitialReadOnlyVocabulary(boolean hasInitialReadOnlyVocabulary)
    {
        _hasInitialReadOnlyVocabulary = hasInitialReadOnlyVocabulary;
    }

    public boolean hasExternalVocabulary()
    {
        return _referencedVocabularyURI != null;
    }

    public String getExternalVocabularyURI()
    {
        return _referencedVocabularyURI;
    }

    protected void setExternalVocabularyURI(String referencedVocabularyURI)
    {
        _referencedVocabularyURI = referencedVocabularyURI;
    }

    public static final int RESTRICTED_ALPHABET = 0;
    public static final int ENCODING_ALGORITHM = 1;
    public static final int PREFIX = 2;
    public static final int NAMESPACE_NAME = 3;
    public static final int LOCAL_NAME = 4;
    public static final int OTHER_NCNAME = 5;
    public static final int OTHER_URI = 6;
    public static final int ATTRIBUTE_VALUE = 7;
    public static final int OTHER_STRING = 8;
    public static final int CHARACTER_CONTENT_CHUNK = 9;
    public static final int ELEMENT_NAME = 10;
    public static final int ATTRIBUTE_NAME = 11;
    protected boolean _hasInitialReadOnlyVocabulary;
    protected String _referencedVocabularyURI;
}
