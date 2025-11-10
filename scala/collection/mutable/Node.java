// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AVLTree.scala

package scala.collection.mutable;

import scala.MatchError;
import scala.Product;
import scala.Tuple2;
import scala.collection.Iterator;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;
import scala.sys.package$;

// Referenced classes of package scala.collection.mutable:
//            AVLTree, AVLIterator, Leaf$

public class Node
    implements AVLTree, Product
{

    public Object data()
    {
        return data;
    }

    public AVLTree left()
    {
        return left;
    }

    public AVLTree right()
    {
        return right;
    }

    public int balance()
    {
        return balance;
    }

    public int depth()
    {
        return depth;
    }

    public Iterator iterator()
    {
        return new AVLIterator(this);
    }

    public boolean contains(Object value, Ordering ordering)
    {
        int ord = ordering.compare(value, data());
        return 0 != ord ? ord >= 0 ? right().contains(value, ordering) : left().contains(value, ordering) : true;
    }

    public AVLTree insert(Object value, Ordering ordering)
    {
        int ord = ordering.compare(value, data());
        if(0 == ord)
            throw new IllegalArgumentException();
        else
            return ord >= 0 ? (new Node(data(), left(), right().insert(value, ordering))).rebalance() : (new Node(data(), left().insert(value, ordering), right())).rebalance();
    }

    public AVLTree remove(Object value, Ordering ordering)
    {
        int ord = ordering.compare(value, data());
        if(ord != 0) goto _L2; else goto _L1
_L1:
        Leaf$.MODULE$;
        AVLTree avltree = left();
        if(Leaf$.MODULE$ != null) goto _L4; else goto _L3
_L3:
        JVM INSTR pop ;
        if(avltree == null) goto _L6; else goto _L5
_L4:
        avltree;
        equals();
        JVM INSTR ifeq 165;
           goto _L6 _L5
_L6:
        Leaf$.MODULE$;
        AVLTree avltree1 = right();
        if(Leaf$.MODULE$ != null) goto _L8; else goto _L7
_L7:
        JVM INSTR pop ;
        if(avltree1 == null) goto _L10; else goto _L9
_L8:
        avltree1;
        equals();
        JVM INSTR ifeq 82;
           goto _L10 _L9
_L10:
        Leaf$.MODULE$;
          goto _L11
_L9:
        Tuple2 tuple2_1 = right().removeMin();
        if(tuple2_1 == null) goto _L13; else goto _L12
_L12:
        Object min;
        AVLTree newRight;
        Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
        min = tuple2._1();
        newRight = (AVLTree)tuple2._2();
        (new Node(min, left(), newRight)).rebalance();
          goto _L11
_L13:
        throw new MatchError(tuple2_1);
_L5:
        Tuple2 tuple2_3 = left().removeMax();
        if(tuple2_3 == null) goto _L15; else goto _L14
_L14:
        Object max;
        AVLTree newLeft;
        Tuple2 tuple2_2 = new Tuple2(tuple2_3._1(), tuple2_3._2());
        max = tuple2_2._1();
        newLeft = (AVLTree)tuple2_2._2();
        (new Node(max, newLeft, right())).rebalance();
          goto _L11
_L15:
        throw new MatchError(tuple2_3);
_L2:
        ord >= 0 ? (new Node(data(), left(), right().remove(value, ordering))).rebalance() : (new Node(data(), left().remove(value, ordering), right())).rebalance();
_L11:
        return;
    }

    public Tuple2 removeMin()
    {
        Leaf$.MODULE$;
        AVLTree avltree = left();
        if(Leaf$.MODULE$ != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(avltree == null) goto _L4; else goto _L3
_L2:
        avltree;
        equals();
        JVM INSTR ifeq 45;
           goto _L4 _L3
_L4:
        new Tuple2(data(), right());
          goto _L5
_L3:
        Tuple2 tuple2_1 = left().removeMin();
        if(tuple2_1 == null) goto _L7; else goto _L6
_L6:
        Object min;
        AVLTree newLeft;
        Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
        min = tuple2._1();
        newLeft = (AVLTree)tuple2._2();
        new Tuple2(min, (new Node(data(), newLeft, right())).rebalance());
_L5:
        return;
_L7:
        throw new MatchError(tuple2_1);
    }

    public Tuple2 removeMax()
    {
        Leaf$.MODULE$;
        AVLTree avltree = right();
        if(Leaf$.MODULE$ != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(avltree == null) goto _L4; else goto _L3
_L2:
        avltree;
        equals();
        JVM INSTR ifeq 45;
           goto _L4 _L3
_L4:
        new Tuple2(data(), left());
          goto _L5
_L3:
        Tuple2 tuple2_1 = right().removeMax();
        if(tuple2_1 == null) goto _L7; else goto _L6
_L6:
        Object max;
        AVLTree newRight;
        Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
        max = tuple2._1();
        newRight = (AVLTree)tuple2._2();
        new Tuple2(max, (new Node(data(), left(), newRight)).rebalance());
_L5:
        return;
_L7:
        throw new MatchError(tuple2_1);
    }

    public Node rebalance()
    {
        return -2 != balance() ? 2 != balance() ? this : -1 != right().balance() ? leftRotation() : doubleLeftRotation() : 1 != left().balance() ? rightRotation() : doubleRightRotation();
    }

    public Node leftRotation()
    {
        Leaf$.MODULE$;
        AVLTree avltree;
        avltree = right();
        if(Leaf$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_20;
        JVM INSTR pop ;
        if(avltree != null)
            break MISSING_BLOCK_LABEL_36;
        break MISSING_BLOCK_LABEL_27;
        avltree;
        equals();
        JVM INSTR ifeq 36;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_27;
_L2:
        break MISSING_BLOCK_LABEL_36;
        throw package$.MODULE$.error("Should not happen.");
        Node r = (Node)right();
        return new Node(r.data(), new Node(data(), left(), r.left()), r.right());
    }

    public Node rightRotation()
    {
        Leaf$.MODULE$;
        AVLTree avltree;
        avltree = left();
        if(Leaf$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_20;
        JVM INSTR pop ;
        if(avltree != null)
            break MISSING_BLOCK_LABEL_36;
        break MISSING_BLOCK_LABEL_27;
        avltree;
        equals();
        JVM INSTR ifeq 36;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_27;
_L2:
        break MISSING_BLOCK_LABEL_36;
        throw package$.MODULE$.error("Should not happen.");
        Node l = (Node)left();
        return new Node(l.data(), l.left(), new Node(data(), l.right(), right()));
    }

    public Node doubleLeftRotation()
    {
        Leaf$.MODULE$;
        AVLTree avltree;
        avltree = right();
        if(Leaf$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_20;
        JVM INSTR pop ;
        if(avltree != null)
            break MISSING_BLOCK_LABEL_36;
        break MISSING_BLOCK_LABEL_27;
        avltree;
        equals();
        JVM INSTR ifeq 36;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_27;
_L2:
        break MISSING_BLOCK_LABEL_36;
        throw package$.MODULE$.error("Should not happen.");
        Node r = (Node)right();
        Node rightRotated = r.rightRotation();
        return new Node(rightRotated.data(), new Node(data(), left(), rightRotated.left()), rightRotated.right());
    }

    public Node doubleRightRotation()
    {
        Leaf$.MODULE$;
        AVLTree avltree;
        avltree = left();
        if(Leaf$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_20;
        JVM INSTR pop ;
        if(avltree != null)
            break MISSING_BLOCK_LABEL_36;
        break MISSING_BLOCK_LABEL_27;
        avltree;
        equals();
        JVM INSTR ifeq 36;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_27;
_L2:
        break MISSING_BLOCK_LABEL_36;
        throw package$.MODULE$.error("Should not happen.");
        Node l = (Node)left();
        Node leftRotated = l.leftRotation();
        return new Node(leftRotated.data(), leftRotated.left(), new Node(data(), leftRotated.right(), right()));
    }

    public Node copy(Object data, AVLTree left, AVLTree right)
    {
        return new Node(data, left, right);
    }

    public Object copy$default$1()
    {
        return data();
    }

    public AVLTree copy$default$2()
    {
        return left();
    }

    public AVLTree copy$default$3()
    {
        return right();
    }

    public String productPrefix()
    {
        return "Node";
    }

    public int productArity()
    {
        return 3;
    }

    public Object productElement(int x$1)
    {
        x$1;
        JVM INSTR tableswitch 0 2: default 28
    //                   0 57
    //                   1 50
    //                   2 43;
           goto _L1 _L2 _L3 _L4
_L1:
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L4:
        right();
          goto _L5
_L3:
        left();
          goto _L5
_L2:
        data();
_L5:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Node;
    }

    public int hashCode()
    {
        return ScalaRunTime$.MODULE$._hashCode(this);
    }

    public String toString()
    {
        return ScalaRunTime$.MODULE$._toString(this);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof Node)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        Node node;
        Object obj2;
        node = (Node)x$1;
        obj2 = data();
        obj1 = node.data();
        obj = obj2;
        if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
        AVLTree avltree;
        AVLTree avltree2 = left();
        avltree2;
        avltree2;
        avltree = node.left();
        JVM INSTR ifnonnull 130;
           goto _L7 _L8
_L7:
        JVM INSTR pop ;
        if(avltree == null) goto _L9; else goto _L6
_L8:
        avltree;
        equals();
        JVM INSTR ifeq 183;
           goto _L9 _L6
_L9:
        AVLTree avltree1;
        AVLTree avltree3 = right();
        avltree3;
        avltree3;
        avltree1 = node.right();
        JVM INSTR ifnonnull 162;
           goto _L10 _L11
_L10:
        JVM INSTR pop ;
        if(avltree1 == null) goto _L12; else goto _L6
_L11:
        avltree1;
        equals();
        JVM INSTR ifeq 183;
           goto _L12 _L6
_L12:
        if(!node.canEqual(this)) goto _L6; else goto _L13
_L13:
        if(true) goto _L2; else goto _L4
_L6:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L14
_L4:
        false;
_L14:
        return;
    }

    public volatile AVLTree rebalance()
    {
        return rebalance();
    }

    public Node(Object data, AVLTree left, AVLTree right)
    {
        this.data = data;
        this.left = left;
        this.right = right;
        super();
        AVLTree.class.$init$(this);
        scala.Product.class.$init$(this);
        balance = right.depth() - left.depth();
        depth = scala.math.package$.MODULE$.max(left.depth(), right.depth()) + 1;
    }

    private final Object data;
    private final AVLTree left;
    private final AVLTree right;
    private final int balance;
    private final int depth;
}
