// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparkLibraryHelper.java

package soot.jimple.spark.internal;

import soot.*;
import soot.jimple.spark.pag.*;

public class SparkLibraryHelper extends TypeSwitch
{

    public SparkLibraryHelper(PAG pag, Node node, SootMethod method)
    {
        this.pag = pag;
        this.node = node;
        this.method = method;
    }

    public void caseRefType(RefType t)
    {
        soot.jimple.spark.pag.VarNode local = pag.makeLocalVarNode(new Object(), t, method);
        soot.jimple.spark.pag.AllocNode alloc = pag.makeAllocNode(new Object(), AnySubType.v(t), method);
        pag.addAllocEdge(alloc, local);
        pag.addEdge(local, node);
    }

    public void caseArrayType(ArrayType type)
    {
        Node array = node;
        for(Type t = type; t instanceof ArrayType; t = ((ArrayType)t).getElementType())
        {
            ArrayType at = (ArrayType)t;
            if(!(at.baseType instanceof RefType))
                continue;
            soot.jimple.spark.pag.LocalVarNode localArray = pag.makeLocalVarNode(new Object(), t, method);
            pag.addEdge(localArray, array);
            soot.jimple.spark.pag.AllocNode newArray = pag.makeAllocNode(new Object(), at, method);
            pag.addEdge(newArray, localArray);
            soot.jimple.spark.pag.FieldRefNode arrayRef = pag.makeFieldRefNode(localArray, ArrayElement.v());
            soot.jimple.spark.pag.LocalVarNode local = pag.makeLocalVarNode(new Object(), at.getElementType(), method);
            pag.addEdge(local, arrayRef);
            array = local;
            if(at.numDimensions == 1)
            {
                soot.jimple.spark.pag.AllocNode alloc = pag.makeAllocNode(new Object(), AnySubType.v((RefType)at.baseType), method);
                pag.addEdge(alloc, local);
            }
        }

    }

    private PAG pag;
    private Node node;
    private SootMethod method;
}
