// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparkNativeHelper.java

package soot.jimple.spark.internal;

import soot.*;
import soot.jimple.spark.builder.GlobalNodeFactory;
import soot.jimple.spark.pag.*;
import soot.jimple.toolkits.pointer.representations.AbstractObject;
import soot.jimple.toolkits.pointer.representations.ReferenceVariable;
import soot.jimple.toolkits.pointer.util.NativeHelper;
import soot.toolkits.scalar.Pair;

public class SparkNativeHelper extends NativeHelper
{

    public SparkNativeHelper(PAG pag)
    {
        this.pag = pag;
    }

    protected void assignImpl(ReferenceVariable lhs, ReferenceVariable rhs)
    {
        pag.addEdge((Node)rhs, (Node)lhs);
    }

    protected void assignObjectToImpl(ReferenceVariable lhs, AbstractObject obj)
    {
        AllocNode objNode = pag.makeAllocNode(new Pair("AbstractObject", obj.getType()), obj.getType(), null);
        VarNode var;
        if(lhs instanceof FieldRefNode)
        {
            var = pag.makeGlobalVarNode(objNode, objNode.getType());
            pag.addEdge((Node)lhs, var);
        } else
        {
            var = (VarNode)lhs;
        }
        pag.addEdge(objNode, var);
    }

    protected void throwExceptionImpl(AbstractObject obj)
    {
        AllocNode objNode = pag.makeAllocNode(new Pair("AbstractObject", obj.getType()), obj.getType(), null);
        pag.addEdge(objNode, pag.nodeFactory().caseThrow());
    }

    protected ReferenceVariable arrayElementOfImpl(ReferenceVariable base)
    {
        VarNode l;
        if(base instanceof VarNode)
        {
            l = (VarNode)base;
        } else
        {
            FieldRefNode b = (FieldRefNode)base;
            l = pag.makeGlobalVarNode(b, b.getType());
            pag.addEdge(b, l);
        }
        return pag.makeFieldRefNode(l, ArrayElement.v());
    }

    protected ReferenceVariable cloneObjectImpl(ReferenceVariable source)
    {
        return source;
    }

    protected ReferenceVariable newInstanceOfImpl(ReferenceVariable cls)
    {
        return pag.nodeFactory().caseNewInstance((VarNode)cls);
    }

    protected ReferenceVariable staticFieldImpl(String className, String fieldName)
    {
        SootClass c = RefType.v(className).getSootClass();
        SootField f = c.getFieldByName(fieldName);
        return pag.makeGlobalVarNode(f, f.getType());
    }

    protected ReferenceVariable tempFieldImpl(String fieldsig)
    {
        return pag.makeGlobalVarNode(new Pair("tempField", fieldsig), Scene.v().getObjectType());
    }

    protected ReferenceVariable tempVariableImpl()
    {
        return pag.makeGlobalVarNode(new Pair("TempVar", new Integer(++G.v().SparkNativeHelper_tempVar)), Scene.v().getObjectType());
    }

    protected ReferenceVariable tempLocalVariableImpl(SootMethod method)
    {
        return pag.makeLocalVarNode(new Pair("TempVar", new Integer(++G.v().SparkNativeHelper_tempVar)), Scene.v().getObjectType(), method);
    }

    protected PAG pag;
}
