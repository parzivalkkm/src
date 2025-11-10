// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DVariableDeclarationStmt.java

package soot.dava.internal.javaRep;

import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.DavaUnitPrinter;
import soot.dava.toolkits.base.renamer.RemoveFullyQualifiedName;
import soot.grimp.Grimp;
import soot.jimple.*;
import soot.util.IterableSet;

public class DVariableDeclarationStmt extends AbstractUnit
    implements Stmt
{

    public DVariableDeclarationStmt(Type decType, DavaBody davaBody)
    {
        declarationType = null;
        declarations = null;
        this.davaBody = null;
        if(declarationType != null)
        {
            throw new RuntimeException("creating a VariableDeclaration which has already been created");
        } else
        {
            declarationType = decType;
            declarations = new ArrayList();
            this.davaBody = davaBody;
            return;
        }
    }

    public List getDeclarations()
    {
        return declarations;
    }

    public void addLocal(Local add)
    {
        declarations.add(add);
    }

    public void removeLocal(Local remove)
    {
        for(int i = 0; i < declarations.size(); i++)
        {
            Local temp = (Local)declarations.get(i);
            if(temp.getName().compareTo(remove.getName()) == 0)
            {
                declarations.remove(i);
                return;
            }
        }

    }

    public Type getType()
    {
        return declarationType;
    }

    public boolean isOfType(Type type)
    {
        return type.toString().compareTo(declarationType.toString()) == 0;
    }

    public Object clone()
    {
        DVariableDeclarationStmt temp = new DVariableDeclarationStmt(declarationType, davaBody);
        Iterator it = declarations.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Local obj = (Local)it.next();
            soot.Value temp1 = Grimp.cloneIfNecessary(obj);
            if(temp1 instanceof Local)
                temp.addLocal((Local)temp1);
        } while(true);
        return temp;
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        if(declarations.size() == 0)
            return b.toString();
        String type = declarationType.toString();
        if(type.equals("null_type"))
            b.append("Object");
        else
            b.append(type);
        b.append(" ");
        Iterator decIt = declarations.iterator();
        do
        {
            if(!decIt.hasNext())
                break;
            Local tempDec = (Local)decIt.next();
            b.append(tempDec.getName());
            if(decIt.hasNext())
                b.append(", ");
        } while(true);
        return b.toString();
    }

    public void toString(UnitPrinter up)
    {
        if(declarations.size() == 0)
            return;
        if(!(up instanceof DavaUnitPrinter))
            throw new RuntimeException("DavaBody should always be printed using the DavaUnitPrinter");
        DavaUnitPrinter dup = (DavaUnitPrinter)up;
        String type = declarationType.toString();
        if(type.equals("null_type"))
        {
            dup.printString("Object");
        } else
        {
            IterableSet importSet = davaBody.getImportList();
            if(!importSet.contains(type))
                davaBody.addToImportList(type);
            type = RemoveFullyQualifiedName.getReducedName(davaBody.getImportList(), type, declarationType);
            dup.printString(type);
        }
        dup.printString(" ");
        Iterator decIt = declarations.iterator();
        do
        {
            if(!decIt.hasNext())
                break;
            Local tempDec = (Local)decIt.next();
            dup.printString(tempDec.getName());
            if(decIt.hasNext())
                dup.printString(", ");
        } while(true);
    }

    public boolean fallsThrough()
    {
        return true;
    }

    public boolean branches()
    {
        return false;
    }

    public boolean containsInvokeExpr()
    {
        return false;
    }

    public InvokeExpr getInvokeExpr()
    {
        throw new RuntimeException("getInvokeExpr() called with no invokeExpr present!");
    }

    public ValueBox getInvokeExprBox()
    {
        throw new RuntimeException("getInvokeExprBox() called with no invokeExpr present!");
    }

    public boolean containsArrayRef()
    {
        return false;
    }

    public ArrayRef getArrayRef()
    {
        throw new RuntimeException("getArrayRef() called with no ArrayRef present!");
    }

    public ValueBox getArrayRefBox()
    {
        throw new RuntimeException("getArrayRefBox() called with no ArrayRef present!");
    }

    public boolean containsFieldRef()
    {
        return false;
    }

    public FieldRef getFieldRef()
    {
        throw new RuntimeException("getFieldRef() called with no FieldRef present!");
    }

    public ValueBox getFieldRefBox()
    {
        throw new RuntimeException("getFieldRefBox() called with no FieldRef present!");
    }

    Type declarationType;
    List declarations;
    DavaBody davaBody;
}
