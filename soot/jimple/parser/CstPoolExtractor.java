// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CstPoolExtractor.java

package soot.jimple.parser;

import java.util.HashSet;
import java.util.Set;
import soot.Scene;
import soot.jimple.parser.analysis.DepthFirstAdapter;
import soot.jimple.parser.node.AFullIdentClassName;
import soot.jimple.parser.node.AFullIdentNonvoidType;
import soot.jimple.parser.node.AIdentClassName;
import soot.jimple.parser.node.AIdentNonvoidType;
import soot.jimple.parser.node.AQuotedClassName;
import soot.jimple.parser.node.AQuotedNonvoidType;
import soot.jimple.parser.node.Start;
import soot.jimple.parser.node.TFullIdentifier;
import soot.jimple.parser.node.TIdentifier;
import soot.jimple.parser.node.TQuotedName;
import soot.util.StringTools;

class CstPoolExtractor
{
    private class CstPoolExtractorWalker extends DepthFirstAdapter
    {

        public void inStart(Start node)
        {
            defaultIn(node);
        }

        public void outAQuotedClassName(AQuotedClassName node)
        {
            String tokenString = node.getQuotedName().getText();
            tokenString = tokenString.substring(1, tokenString.length() - 1);
            tokenString = StringTools.getUnEscapedStringOf(tokenString);
            mRefTypes.add(tokenString);
        }

        public void outAIdentClassName(AIdentClassName node)
        {
            String tokenString = node.getIdentifier().getText();
            tokenString = StringTools.getUnEscapedStringOf(tokenString);
            mRefTypes.add(tokenString);
        }

        public void outAFullIdentClassName(AFullIdentClassName node)
        {
            String tokenString = node.getFullIdentifier().getText();
            Scene.v();
            tokenString = Scene.unescapeName(tokenString);
            tokenString = StringTools.getUnEscapedStringOf(tokenString);
            mRefTypes.add(tokenString);
        }

        public void outAQuotedNonvoidType(AQuotedNonvoidType node)
        {
            String tokenString = node.getQuotedName().getText();
            tokenString = tokenString.substring(1, tokenString.length() - 1);
            tokenString = StringTools.getUnEscapedStringOf(tokenString);
            mRefTypes.add(tokenString);
        }

        public void outAFullIdentNonvoidType(AFullIdentNonvoidType node)
        {
            String tokenString = node.getFullIdentifier().getText();
            Scene.v();
            tokenString = Scene.unescapeName(tokenString);
            tokenString = StringTools.getUnEscapedStringOf(tokenString);
            mRefTypes.add(tokenString);
        }

        public void outAIdentNonvoidType(AIdentNonvoidType node)
        {
            String tokenString = node.getIdentifier().getText();
            tokenString = StringTools.getUnEscapedStringOf(tokenString);
            mRefTypes.add(tokenString);
        }

        final CstPoolExtractor this$0;

        CstPoolExtractorWalker()
        {
            this$0 = CstPoolExtractor.this;
            super();
        }
    }


    public CstPoolExtractor(Start parseTree)
    {
        mRefTypes = null;
        mParseTree = parseTree;
    }

    public Set getCstPool()
    {
        if(mRefTypes == null)
        {
            mRefTypes = new HashSet();
            CstPoolExtractorWalker walker = new CstPoolExtractorWalker();
            mParseTree.apply(walker);
            mParseTree = null;
        }
        return mRefTypes;
    }

    private Set mRefTypes;
    private Start mParseTree;

}
