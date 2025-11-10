// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BSPTreeVisitor.java

package org.apache.commons.math3.geometry.partitioning;


// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            BSPTree

public interface BSPTreeVisitor
{
    public static final class Order extends Enum
    {

        public static Order[] values()
        {
            return (Order[])$VALUES.clone();
        }

        public static Order valueOf(String name)
        {
            return (Order)Enum.valueOf(org/apache/commons/math3/geometry/partitioning/BSPTreeVisitor$Order, name);
        }

        public static final Order PLUS_MINUS_SUB;
        public static final Order PLUS_SUB_MINUS;
        public static final Order MINUS_PLUS_SUB;
        public static final Order MINUS_SUB_PLUS;
        public static final Order SUB_PLUS_MINUS;
        public static final Order SUB_MINUS_PLUS;
        private static final Order $VALUES[];

        static 
        {
            PLUS_MINUS_SUB = new Order("PLUS_MINUS_SUB", 0);
            PLUS_SUB_MINUS = new Order("PLUS_SUB_MINUS", 1);
            MINUS_PLUS_SUB = new Order("MINUS_PLUS_SUB", 2);
            MINUS_SUB_PLUS = new Order("MINUS_SUB_PLUS", 3);
            SUB_PLUS_MINUS = new Order("SUB_PLUS_MINUS", 4);
            SUB_MINUS_PLUS = new Order("SUB_MINUS_PLUS", 5);
            $VALUES = (new Order[] {
                PLUS_MINUS_SUB, PLUS_SUB_MINUS, MINUS_PLUS_SUB, MINUS_SUB_PLUS, SUB_PLUS_MINUS, SUB_MINUS_PLUS
            });
        }

        private Order(String s, int i)
        {
            super(s, i);
        }
    }


    public abstract Order visitOrder(BSPTree bsptree);

    public abstract void visitInternalNode(BSPTree bsptree);

    public abstract void visitLeafNode(BSPTree bsptree);
}
