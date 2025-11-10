// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotatedCompilationUnit.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.ArrayList;
import java.util.Iterator;
import soot.tagkit.Tag;

// Referenced classes of package soot.JastAddJ:
//            CompilationUnit, ASTNode, List, ImportDecl, 
//            TypeDecl, Modifiers

public class AnnotatedCompilationUnit extends CompilationUnit
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public AnnotatedCompilationUnit clone()
        throws CloneNotSupportedException
    {
        AnnotatedCompilationUnit node = (AnnotatedCompilationUnit)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AnnotatedCompilationUnit copy()
    {
        try
        {
            AnnotatedCompilationUnit node = clone();
            node.parent = null;
            if(children != null)
                node.children = (ASTNode[])(ASTNode[])children.clone();
            return node;
        }
        catch(CloneNotSupportedException e)
        {
            throw new Error((new StringBuilder()).append("Error: clone not supported for ").append(getClass().getName()).toString());
        }
    }

    public AnnotatedCompilationUnit fullCopy()
    {
        AnnotatedCompilationUnit tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
            {
                ASTNode child = children[i];
                if(child != null)
                {
                    child = child.fullCopy();
                    tree.setChild(child, i);
                }
            }

        }
        return tree;
    }

    public void nameCheck()
    {
        super.nameCheck();
        if(!relativeName().endsWith("package-info.java"))
            error("package annotations should be in a file package-info.java");
    }

    public void toString(StringBuffer s)
    {
        getModifiers().toString(s);
        super.toString(s);
    }

    public void jimplify1phase2()
    {
        super.jimplify1phase2();
        ArrayList c = new ArrayList();
        getModifiers().addAllAnnotations(c);
        Tag tag;
        for(Iterator iter = c.iterator(); iter.hasNext();)
            tag = (Tag)iter.next();

    }

    public AnnotatedCompilationUnit()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new List(), 0);
        setChild(new List(), 1);
    }

    public AnnotatedCompilationUnit(String p0, List p1, List p2, Modifiers p3)
    {
        setPackageDecl(p0);
        setChild(p1, 0);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public AnnotatedCompilationUnit(Symbol p0, List p1, List p2, Modifiers p3)
    {
        setPackageDecl(p0);
        setChild(p1, 0);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    protected int numChildren()
    {
        return 3;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setPackageDecl(String value)
    {
        tokenjava_lang_String_PackageDecl = value;
    }

    public void setPackageDecl(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setPackageDecl is only valid for String lexemes");
        } else
        {
            tokenjava_lang_String_PackageDecl = (String)symbol.value;
            PackageDeclstart = symbol.getStart();
            PackageDeclend = symbol.getEnd();
            return;
        }
    }

    public String getPackageDecl()
    {
        return tokenjava_lang_String_PackageDecl == null ? "" : tokenjava_lang_String_PackageDecl;
    }

    public void setImportDeclList(List list)
    {
        setChild(list, 0);
    }

    public int getNumImportDecl()
    {
        return getImportDeclList().getNumChild();
    }

    public int getNumImportDeclNoTransform()
    {
        return getImportDeclListNoTransform().getNumChildNoTransform();
    }

    public ImportDecl getImportDecl(int i)
    {
        return (ImportDecl)getImportDeclList().getChild(i);
    }

    public void addImportDecl(ImportDecl node)
    {
        List list = parent != null && state != null ? getImportDeclList() : getImportDeclListNoTransform();
        list.addChild(node);
    }

    public void addImportDeclNoTransform(ImportDecl node)
    {
        List list = getImportDeclListNoTransform();
        list.addChild(node);
    }

    public void setImportDecl(ImportDecl node, int i)
    {
        List list = getImportDeclList();
        list.setChild(node, i);
    }

    public List getImportDecls()
    {
        return getImportDeclList();
    }

    public List getImportDeclsNoTransform()
    {
        return getImportDeclListNoTransform();
    }

    public List getImportDeclList()
    {
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getImportDeclListNoTransform()
    {
        return (List)getChildNoTransform(0);
    }

    public void setTypeDeclList(List list)
    {
        setChild(list, 1);
    }

    public int getNumTypeDecl()
    {
        return getTypeDeclList().getNumChild();
    }

    public int getNumTypeDeclNoTransform()
    {
        return getTypeDeclListNoTransform().getNumChildNoTransform();
    }

    public TypeDecl getTypeDecl(int i)
    {
        return (TypeDecl)getTypeDeclList().getChild(i);
    }

    public void addTypeDecl(TypeDecl node)
    {
        List list = parent != null && state != null ? getTypeDeclList() : getTypeDeclListNoTransform();
        list.addChild(node);
    }

    public void addTypeDeclNoTransform(TypeDecl node)
    {
        List list = getTypeDeclListNoTransform();
        list.addChild(node);
    }

    public void setTypeDecl(TypeDecl node, int i)
    {
        List list = getTypeDeclList();
        list.setChild(node, i);
    }

    public List getTypeDecls()
    {
        return getTypeDeclList();
    }

    public List getTypeDeclsNoTransform()
    {
        return getTypeDeclListNoTransform();
    }

    public List getTypeDeclList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getTypeDeclListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void setModifiers(Modifiers node)
    {
        setChild(node, 2);
    }

    public Modifiers getModifiers()
    {
        return (Modifiers)getChild(2);
    }

    public Modifiers getModifiersNoTransform()
    {
        return (Modifiers)getChildNoTransform(2);
    }

    public boolean Define_boolean_mayUseAnnotationTarget(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getModifiersNoTransform())
            return name.equals("PACKAGE");
        else
            return getParent().Define_boolean_mayUseAnnotationTarget(this, caller, name);
    }

    public String Define_String_hostPackage(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return packageName();
        else
            return super.Define_String_hostPackage(caller, child);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile CompilationUnit fullCopy()
    {
        return fullCopy();
    }

    public volatile CompilationUnit copy()
    {
        return copy();
    }

    public volatile CompilationUnit clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ASTNode fullCopy()
    {
        return fullCopy();
    }

    public volatile ASTNode copy()
    {
        return copy();
    }

    public volatile ASTNode clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Symbol clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }
}
