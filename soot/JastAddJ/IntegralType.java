// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegralType.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            NumericType, ASTNode, Opt, List, 
//            Modifiers, Access, BodyDecl, Constant, 
//            Expr, PrimitiveType, TypeDecl

public abstract class IntegralType extends NumericType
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

    public IntegralType clone()
        throws CloneNotSupportedException
    {
        IntegralType node = (IntegralType)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public IntegralType()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new Opt(), 1);
        setChild(new List(), 2);
    }

    public IntegralType(Modifiers p0, String p1, Opt p2, List p3)
    {
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public IntegralType(Modifiers p0, Symbol p1, Opt p2, List p3)
    {
        setChild(p0, 0);
        setID(p1);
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

    public void setID(String value)
    {
        tokenString_ID = value;
    }

    public void setID(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setID is only valid for String lexemes");
        } else
        {
            tokenString_ID = (String)symbol.value;
            IDstart = symbol.getStart();
            IDend = symbol.getEnd();
            return;
        }
    }

    public String getID()
    {
        return tokenString_ID == null ? "" : tokenString_ID;
    }

    public void setSuperClassAccessOpt(Opt opt)
    {
        setChild(opt, 1);
    }

    public boolean hasSuperClassAccess()
    {
        return getSuperClassAccessOpt().getNumChild() != 0;
    }

    public Access getSuperClassAccess()
    {
        return (Access)getSuperClassAccessOpt().getChild(0);
    }

    public void setSuperClassAccess(Access node)
    {
        getSuperClassAccessOpt().setChild(node, 0);
    }

    public Opt getSuperClassAccessOpt()
    {
        return (Opt)getChild(1);
    }

    public Opt getSuperClassAccessOptNoTransform()
    {
        return (Opt)getChildNoTransform(1);
    }

    public void setBodyDeclList(List list)
    {
        setChild(list, 2);
    }

    public int getNumBodyDecl()
    {
        return getBodyDeclList().getNumChild();
    }

    public int getNumBodyDeclNoTransform()
    {
        return getBodyDeclListNoTransform().getNumChildNoTransform();
    }

    public BodyDecl getBodyDecl(int i)
    {
        return (BodyDecl)getBodyDeclList().getChild(i);
    }

    public void addBodyDecl(BodyDecl node)
    {
        List list = parent != null && state != null ? getBodyDeclList() : getBodyDeclListNoTransform();
        list.addChild(node);
    }

    public void addBodyDeclNoTransform(BodyDecl node)
    {
        List list = getBodyDeclListNoTransform();
        list.addChild(node);
    }

    public void setBodyDecl(BodyDecl node, int i)
    {
        List list = getBodyDeclList();
        list.setChild(node, i);
    }

    public List getBodyDecls()
    {
        return getBodyDeclList();
    }

    public List getBodyDeclsNoTransform()
    {
        return getBodyDeclListNoTransform();
    }

    public List getBodyDeclList()
    {
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getBodyDeclListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public Constant cast(Constant c)
    {
        ASTNode.State state = state();
        return Constant.create(c.intValue());
    }

    public Constant plus(Constant c)
    {
        ASTNode.State state = state();
        return c;
    }

    public Constant minus(Constant c)
    {
        ASTNode.State state = state();
        return Constant.create(-c.intValue());
    }

    public Constant bitNot(Constant c)
    {
        ASTNode.State state = state();
        return Constant.create(~c.intValue());
    }

    public Constant mul(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() * c2.intValue());
    }

    public Constant div(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() / c2.intValue());
    }

    public Constant mod(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() % c2.intValue());
    }

    public Constant add(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() + c2.intValue());
    }

    public Constant sub(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() - c2.intValue());
    }

    public Constant lshift(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() << c2.intValue());
    }

    public Constant rshift(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() >> c2.intValue());
    }

    public Constant urshift(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() >>> c2.intValue());
    }

    public Constant andBitwise(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() & c2.intValue());
    }

    public Constant xorBitwise(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() ^ c2.intValue());
    }

    public Constant orBitwise(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.intValue() | c2.intValue());
    }

    public Constant questionColon(Constant cond, Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(cond.booleanValue() ? c1.intValue() : c2.intValue());
    }

    public boolean eqIsTrue(Expr left, Expr right)
    {
        ASTNode.State state = state();
        return left.constant().intValue() == right.constant().intValue();
    }

    public boolean ltIsTrue(Expr left, Expr right)
    {
        ASTNode.State state = state();
        return left.constant().intValue() < right.constant().intValue();
    }

    public boolean leIsTrue(Expr left, Expr right)
    {
        ASTNode.State state = state();
        return left.constant().intValue() <= right.constant().intValue();
    }

    public boolean assignableToInt()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isIntegralType()
    {
        ASTNode.State state = state();
        return true;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile NumericType clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile PrimitiveType clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile TypeDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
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
