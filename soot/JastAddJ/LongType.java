// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongType.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Type;

// Referenced classes of package soot.JastAddJ:
//            IntegralType, ASTNode, Opt, List, 
//            Modifiers, Access, BodyDecl, Constant, 
//            Expr, TypeDecl, NumericType, PrimitiveType

public class LongType extends IntegralType
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        boxed_computed = false;
        boxed_value = null;
        jvmName_computed = false;
        jvmName_value = null;
        getSootType_computed = false;
        getSootType_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public LongType clone()
        throws CloneNotSupportedException
    {
        LongType node = (LongType)super.clone();
        node.boxed_computed = false;
        node.boxed_value = null;
        node.jvmName_computed = false;
        node.jvmName_value = null;
        node.getSootType_computed = false;
        node.getSootType_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public LongType copy()
    {
        try
        {
            LongType node = clone();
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

    public LongType fullCopy()
    {
        LongType tree = copy();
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

    public void toString(StringBuffer s)
    {
        s.append("long");
    }

    public LongType()
    {
        boxed_computed = false;
        jvmName_computed = false;
        getSootType_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new Opt(), 1);
        setChild(new List(), 2);
    }

    public LongType(Modifiers p0, String p1, Opt p2, List p3)
    {
        boxed_computed = false;
        jvmName_computed = false;
        getSootType_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public LongType(Modifiers p0, Symbol p1, Opt p2, List p3)
    {
        boxed_computed = false;
        jvmName_computed = false;
        getSootType_computed = false;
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
        return Constant.create(c.longValue());
    }

    public Constant plus(Constant c)
    {
        ASTNode.State state = state();
        return c;
    }

    public Constant minus(Constant c)
    {
        ASTNode.State state = state();
        return Constant.create(-c.longValue());
    }

    public Constant bitNot(Constant c)
    {
        ASTNode.State state = state();
        return Constant.create(~c.longValue());
    }

    public Constant mul(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() * c2.longValue());
    }

    public Constant div(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() / c2.longValue());
    }

    public Constant mod(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() % c2.longValue());
    }

    public Constant add(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() + c2.longValue());
    }

    public Constant sub(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() - c2.longValue());
    }

    public Constant lshift(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() << (int)c2.longValue());
    }

    public Constant rshift(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() >> (int)c2.longValue());
    }

    public Constant urshift(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() >>> (int)c2.longValue());
    }

    public Constant andBitwise(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() & c2.longValue());
    }

    public Constant xorBitwise(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() ^ c2.longValue());
    }

    public Constant orBitwise(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(c1.longValue() | c2.longValue());
    }

    public Constant questionColon(Constant cond, Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(cond.booleanValue() ? c1.longValue() : c2.longValue());
    }

    public boolean eqIsTrue(Expr left, Expr right)
    {
        ASTNode.State state = state();
        return left.constant().longValue() == right.constant().longValue();
    }

    public boolean ltIsTrue(Expr left, Expr right)
    {
        ASTNode.State state = state();
        return left.constant().longValue() < right.constant().longValue();
    }

    public boolean leIsTrue(Expr left, Expr right)
    {
        ASTNode.State state = state();
        return left.constant().longValue() <= right.constant().longValue();
    }

    public boolean assignableToInt()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isLong()
    {
        ASTNode.State state = state();
        return true;
    }

    public TypeDecl boxed()
    {
        if(boxed_computed)
            return boxed_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boxed_value = boxed_compute();
        if(isFinal && num == state().boundariesCrossed)
            boxed_computed = true;
        return boxed_value;
    }

    private TypeDecl boxed_compute()
    {
        return lookupType("java.lang", "Long");
    }

    public String jvmName()
    {
        if(jvmName_computed)
            return jvmName_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        jvmName_value = jvmName_compute();
        if(isFinal && num == state().boundariesCrossed)
            jvmName_computed = true;
        return jvmName_value;
    }

    private String jvmName_compute()
    {
        return "J";
    }

    public String primitiveClassName()
    {
        ASTNode.State state = state();
        return "Long";
    }

    public Type getSootType()
    {
        if(getSootType_computed)
            return getSootType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getSootType_value = getSootType_compute();
        if(isFinal && num == state().boundariesCrossed)
            getSootType_computed = true;
        return getSootType_value;
    }

    private Type getSootType_compute()
    {
        return soot.LongType.v();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile IntegralType clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile NumericType clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile PrimitiveType fullCopy()
    {
        return fullCopy();
    }

    public volatile PrimitiveType copy()
    {
        return copy();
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

    protected boolean boxed_computed;
    protected TypeDecl boxed_value;
    protected boolean jvmName_computed;
    protected String jvmName_value;
    protected boolean getSootType_computed;
    protected Type getSootType_value;
}
