// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VarDeclStmt.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            Stmt, List, Access, ASTNode, 
//            Modifiers, VariableDecl, Block, ForStmt, 
//            VariableDeclaration, NameType, Variable, TypeDecl

public class VarDeclStmt extends Stmt
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        canCompleteNormally_computed = false;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public VarDeclStmt clone()
        throws CloneNotSupportedException
    {
        VarDeclStmt node = (VarDeclStmt)super.clone();
        node.canCompleteNormally_computed = false;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public VarDeclStmt copy()
    {
        try
        {
            VarDeclStmt node = clone();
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

    public VarDeclStmt fullCopy()
    {
        VarDeclStmt tree = copy();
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

    private List createVariableDeclarationList()
    {
        List varList = new List();
        for(int j = 0; j < getNumVariableDecl(); j++)
        {
            VariableDeclaration v = getVariableDecl(j).createVariableDeclarationFrom(getModifiers().fullCopy(), (Access)getTypeAccess().fullCopy());
            if(j == 0)
            {
                v.setStart(start);
            } else
            {
                v.getModifiersNoTransform().clearLocations();
                v.getTypeAccessNoTransform().clearLocations();
            }
            varList.add(v);
        }

        return varList;
    }

    public VarDeclStmt()
    {
        canCompleteNormally_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new List(), 2);
    }

    public VarDeclStmt(Modifiers p0, Access p1, List p2)
    {
        canCompleteNormally_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setChild(p2, 2);
    }

    protected int numChildren()
    {
        return 3;
    }

    public boolean mayHaveRewrite()
    {
        return true;
    }

    public void setModifiers(Modifiers node)
    {
        setChild(node, 0);
    }

    public Modifiers getModifiers()
    {
        return (Modifiers)getChild(0);
    }

    public Modifiers getModifiersNoTransform()
    {
        return (Modifiers)getChildNoTransform(0);
    }

    public void setTypeAccess(Access node)
    {
        setChild(node, 1);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(1);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(1);
    }

    public void setVariableDeclList(List list)
    {
        setChild(list, 2);
    }

    public int getNumVariableDecl()
    {
        return getVariableDeclList().getNumChild();
    }

    public int getNumVariableDeclNoTransform()
    {
        return getVariableDeclListNoTransform().getNumChildNoTransform();
    }

    public VariableDecl getVariableDecl(int i)
    {
        return (VariableDecl)getVariableDeclList().getChild(i);
    }

    public void addVariableDecl(VariableDecl node)
    {
        List list = parent != null && state != null ? getVariableDeclList() : getVariableDeclListNoTransform();
        list.addChild(node);
    }

    public void addVariableDeclNoTransform(VariableDecl node)
    {
        List list = getVariableDeclListNoTransform();
        list.addChild(node);
    }

    public void setVariableDecl(VariableDecl node, int i)
    {
        List list = getVariableDeclList();
        list.setChild(node, i);
    }

    public List getVariableDecls()
    {
        return getVariableDeclList();
    }

    public List getVariableDeclsNoTransform()
    {
        return getVariableDeclListNoTransform();
    }

    public List getVariableDeclList()
    {
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getVariableDeclListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public boolean canCompleteNormally()
    {
        if(canCompleteNormally_computed)
            return canCompleteNormally_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        canCompleteNormally_value = canCompleteNormally_compute();
        if(isFinal && num == state().boundariesCrossed)
            canCompleteNormally_computed = true;
        return canCompleteNormally_value;
    }

    private boolean canCompleteNormally_compute()
    {
        return reachable();
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return false;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public TypeDecl Define_TypeDecl_declType(ASTNode caller, ASTNode child)
    {
        if(caller == getVariableDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return null;
        } else
        {
            return getParent().Define_TypeDecl_declType(this, caller);
        }
    }

    public ASTNode rewriteTo()
    {
        if(getNumVariableDecl() == 1)
        {
            state().duringVariableDeclarationTransformation++;
            ASTNode result = rewriteRule0();
            state().duringVariableDeclarationTransformation--;
            return result;
        }
        if((getParent().getParent() instanceof Block) && ((Block)getParent().getParent()).getStmtListNoTransform() == getParent() && getNumVariableDecl() > 1)
        {
            state().duringVariableDeclarationTransformation++;
            List list = (List)getParent();
            int i = list.getIndexOfChild(this);
            List newList = rewriteBlock_getStmt();
            for(int j = 1; j < newList.getNumChildNoTransform(); j++)
                list.insertChild(newList.getChildNoTransform(j), ++i);

            state().duringVariableDeclarationTransformation--;
            return newList.getChildNoTransform(0);
        }
        if((getParent().getParent() instanceof ForStmt) && ((ForStmt)getParent().getParent()).getInitStmtListNoTransform() == getParent() && getNumVariableDecl() > 1)
        {
            state().duringVariableDeclarationTransformation++;
            List list = (List)getParent();
            int i = list.getIndexOfChild(this);
            List newList = rewriteForStmt_getInitStmt();
            for(int j = 1; j < newList.getNumChildNoTransform(); j++)
                list.insertChild(newList.getChildNoTransform(j), ++i);

            state().duringVariableDeclarationTransformation--;
            return newList.getChildNoTransform(0);
        } else
        {
            return super.rewriteTo();
        }
    }

    private VariableDeclaration rewriteRule0()
    {
        VariableDeclaration decl = getVariableDecl(0).createVariableDeclarationFrom(getModifiers(), getTypeAccess());
        decl.setStart(start);
        decl.setEnd(end);
        return decl;
    }

    private List rewriteBlock_getStmt()
    {
        return createVariableDeclarationList();
    }

    private List rewriteForStmt_getInitStmt()
    {
        return createVariableDeclarationList();
    }

    public volatile Stmt clone()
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

    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
}
