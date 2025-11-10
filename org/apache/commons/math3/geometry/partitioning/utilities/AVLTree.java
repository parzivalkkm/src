// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AVLTree.java

package org.apache.commons.math3.geometry.partitioning.utilities;


/**
 * @deprecated Class AVLTree is deprecated
 */

public class AVLTree
{
    public class Node
    {

        public Comparable getElement()
        {
            return element;
        }

        int size()
        {
            return 1 + (left != null ? left.size() : 0) + (right != null ? right.size() : 0);
        }

        Node getSmallest()
        {
            Node node;
            for(node = this; node.left != null; node = node.left);
            return node;
        }

        Node getLargest()
        {
            Node node;
            for(node = this; node.right != null; node = node.right);
            return node;
        }

        public Node getPrevious()
        {
            if(left != null)
            {
                Node node = left.getLargest();
                if(node != null)
                    return node;
            }
            for(Node node = this; node.parent != null; node = node.parent)
                if(node != node.parent.left)
                    return node.parent;

            return null;
        }

        public Node getNext()
        {
            if(right != null)
            {
                Node node = right.getSmallest();
                if(node != null)
                    return node;
            }
            for(Node node = this; node.parent != null; node = node.parent)
                if(node != node.parent.right)
                    return node.parent;

            return null;
        }

        boolean insert(Comparable newElement)
        {
            if(newElement.compareTo(element) < 0)
                if(left == null)
                {
                    left = new Node(newElement, this);
                    return rebalanceLeftGrown();
                } else
                {
                    return left.insert(newElement) ? rebalanceLeftGrown() : false;
                }
            if(right == null)
            {
                right = new Node(newElement, this);
                return rebalanceRightGrown();
            } else
            {
                return right.insert(newElement) ? rebalanceRightGrown() : false;
            }
        }

        public void delete()
        {
            if(parent == null && left == null && right == null)
            {
                element = null;
                top = null;
            } else
            {
                Node node;
                Node child;
                boolean leftShrunk;
                if(left == null && right == null)
                {
                    node = this;
                    element = null;
                    leftShrunk = node == node.parent.left;
                    child = null;
                } else
                {
                    node = left == null ? right.getSmallest() : left.getLargest();
                    element = node.element;
                    leftShrunk = node == node.parent.left;
                    child = node.left == null ? node.right : node.left;
                }
                node = node.parent;
                if(leftShrunk)
                    node.left = child;
                else
                    node.right = child;
                if(child != null)
                    child.parent = node;
                while(leftShrunk ? !node.rebalanceLeftShrunk() : !node.rebalanceRightShrunk()) 
                {
                    if(node.parent == null)
                        return;
                    leftShrunk = node == node.parent.left;
                    node = node.parent;
                }
            }
        }

        private boolean rebalanceLeftGrown()
        {
            static class _cls1
            {

                static final int $SwitchMap$org$apache$commons$math3$geometry$partitioning$utilities$AVLTree$Skew[];

                static 
                {
                    $SwitchMap$org$apache$commons$math3$geometry$partitioning$utilities$AVLTree$Skew = new int[Skew.values().length];
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$geometry$partitioning$utilities$AVLTree$Skew[Skew.LEFT_HIGH.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$geometry$partitioning$utilities$AVLTree$Skew[Skew.RIGHT_HIGH.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                }
            }

            switch(_cls1..SwitchMap.org.apache.commons.math3.geometry.partitioning.utilities.AVLTree.Skew[skew.ordinal()])
            {
            case 1: // '\001'
                if(left.skew == Skew.LEFT_HIGH)
                {
                    rotateCW();
                    skew = Skew.BALANCED;
                    right.skew = Skew.BALANCED;
                } else
                {
                    Skew s = left.right.skew;
                    left.rotateCCW();
                    rotateCW();
                    switch(_cls1..SwitchMap.org.apache.commons.math3.geometry.partitioning.utilities.AVLTree.Skew[s.ordinal()])
                    {
                    case 1: // '\001'
                        left.skew = Skew.BALANCED;
                        right.skew = Skew.RIGHT_HIGH;
                        break;

                    case 2: // '\002'
                        left.skew = Skew.LEFT_HIGH;
                        right.skew = Skew.BALANCED;
                        break;

                    default:
                        left.skew = Skew.BALANCED;
                        right.skew = Skew.BALANCED;
                        break;
                    }
                    skew = Skew.BALANCED;
                }
                return false;

            case 2: // '\002'
                skew = Skew.BALANCED;
                return false;
            }
            skew = Skew.LEFT_HIGH;
            return true;
        }

        private boolean rebalanceRightGrown()
        {
            switch(_cls1..SwitchMap.org.apache.commons.math3.geometry.partitioning.utilities.AVLTree.Skew[skew.ordinal()])
            {
            case 1: // '\001'
                skew = Skew.BALANCED;
                return false;

            case 2: // '\002'
                if(right.skew == Skew.RIGHT_HIGH)
                {
                    rotateCCW();
                    skew = Skew.BALANCED;
                    left.skew = Skew.BALANCED;
                } else
                {
                    Skew s = right.left.skew;
                    right.rotateCW();
                    rotateCCW();
                    switch(_cls1..SwitchMap.org.apache.commons.math3.geometry.partitioning.utilities.AVLTree.Skew[s.ordinal()])
                    {
                    case 1: // '\001'
                        left.skew = Skew.BALANCED;
                        right.skew = Skew.RIGHT_HIGH;
                        break;

                    case 2: // '\002'
                        left.skew = Skew.LEFT_HIGH;
                        right.skew = Skew.BALANCED;
                        break;

                    default:
                        left.skew = Skew.BALANCED;
                        right.skew = Skew.BALANCED;
                        break;
                    }
                    skew = Skew.BALANCED;
                }
                return false;
            }
            skew = Skew.RIGHT_HIGH;
            return true;
        }

        private boolean rebalanceLeftShrunk()
        {
            switch(_cls1..SwitchMap.org.apache.commons.math3.geometry.partitioning.utilities.AVLTree.Skew[skew.ordinal()])
            {
            case 1: // '\001'
                skew = Skew.BALANCED;
                return true;

            case 2: // '\002'
                if(right.skew == Skew.RIGHT_HIGH)
                {
                    rotateCCW();
                    skew = Skew.BALANCED;
                    left.skew = Skew.BALANCED;
                    return true;
                }
                if(right.skew == Skew.BALANCED)
                {
                    rotateCCW();
                    skew = Skew.LEFT_HIGH;
                    left.skew = Skew.RIGHT_HIGH;
                    return false;
                }
                Skew s = right.left.skew;
                right.rotateCW();
                rotateCCW();
                switch(_cls1..SwitchMap.org.apache.commons.math3.geometry.partitioning.utilities.AVLTree.Skew[s.ordinal()])
                {
                case 1: // '\001'
                    left.skew = Skew.BALANCED;
                    right.skew = Skew.RIGHT_HIGH;
                    break;

                case 2: // '\002'
                    left.skew = Skew.LEFT_HIGH;
                    right.skew = Skew.BALANCED;
                    break;

                default:
                    left.skew = Skew.BALANCED;
                    right.skew = Skew.BALANCED;
                    break;
                }
                skew = Skew.BALANCED;
                return true;
            }
            skew = Skew.RIGHT_HIGH;
            return false;
        }

        private boolean rebalanceRightShrunk()
        {
            switch(_cls1..SwitchMap.org.apache.commons.math3.geometry.partitioning.utilities.AVLTree.Skew[skew.ordinal()])
            {
            case 2: // '\002'
                skew = Skew.BALANCED;
                return true;

            case 1: // '\001'
                if(left.skew == Skew.LEFT_HIGH)
                {
                    rotateCW();
                    skew = Skew.BALANCED;
                    right.skew = Skew.BALANCED;
                    return true;
                }
                if(left.skew == Skew.BALANCED)
                {
                    rotateCW();
                    skew = Skew.RIGHT_HIGH;
                    right.skew = Skew.LEFT_HIGH;
                    return false;
                }
                Skew s = left.right.skew;
                left.rotateCCW();
                rotateCW();
                switch(_cls1..SwitchMap.org.apache.commons.math3.geometry.partitioning.utilities.AVLTree.Skew[s.ordinal()])
                {
                case 1: // '\001'
                    left.skew = Skew.BALANCED;
                    right.skew = Skew.RIGHT_HIGH;
                    break;

                case 2: // '\002'
                    left.skew = Skew.LEFT_HIGH;
                    right.skew = Skew.BALANCED;
                    break;

                default:
                    left.skew = Skew.BALANCED;
                    right.skew = Skew.BALANCED;
                    break;
                }
                skew = Skew.BALANCED;
                return true;
            }
            skew = Skew.LEFT_HIGH;
            return false;
        }

        private void rotateCW()
        {
            Comparable tmpElt = element;
            element = left.element;
            left.element = tmpElt;
            Node tmpNode = left;
            left = tmpNode.left;
            tmpNode.left = tmpNode.right;
            tmpNode.right = right;
            right = tmpNode;
            if(left != null)
                left.parent = this;
            if(right.right != null)
                right.right.parent = right;
        }

        private void rotateCCW()
        {
            Comparable tmpElt = element;
            element = right.element;
            right.element = tmpElt;
            Node tmpNode = right;
            right = tmpNode.right;
            tmpNode.right = tmpNode.left;
            tmpNode.left = left;
            left = tmpNode;
            if(right != null)
                right.parent = this;
            if(left.left != null)
                left.left.parent = left;
        }

        private Comparable element;
        private Node left;
        private Node right;
        private Node parent;
        private Skew skew;
        final AVLTree this$0;




        Node(Comparable element, Node parent)
        {
            this$0 = AVLTree.this;
            super();
            this.element = element;
            left = null;
            right = null;
            this.parent = parent;
            skew = Skew.BALANCED;
        }
    }

    private static final class Skew extends Enum
    {

        public static Skew[] values()
        {
            return (Skew[])$VALUES.clone();
        }

        public static Skew valueOf(String name)
        {
            return (Skew)Enum.valueOf(org/apache/commons/math3/geometry/partitioning/utilities/AVLTree$Skew, name);
        }

        public static final Skew LEFT_HIGH;
        public static final Skew RIGHT_HIGH;
        public static final Skew BALANCED;
        private static final Skew $VALUES[];

        static 
        {
            LEFT_HIGH = new Skew("LEFT_HIGH", 0);
            RIGHT_HIGH = new Skew("RIGHT_HIGH", 1);
            BALANCED = new Skew("BALANCED", 2);
            $VALUES = (new Skew[] {
                LEFT_HIGH, RIGHT_HIGH, BALANCED
            });
        }

        private Skew(String s, int i)
        {
            super(s, i);
        }
    }


    public AVLTree()
    {
        top = null;
    }

    public void insert(Comparable element)
    {
        if(element != null)
            if(top == null)
                top = new Node(element, null);
            else
                top.insert(element);
    }

    public boolean delete(Comparable element)
    {
        if(element != null)
        {
            for(Node node = getNotSmaller(element); node != null; node = node.getNext())
            {
                if(node.element == element)
                {
                    node.delete();
                    return true;
                }
                if(node.element.compareTo(element) > 0)
                    return false;
            }

        }
        return false;
    }

    public boolean isEmpty()
    {
        return top == null;
    }

    public int size()
    {
        return top != null ? top.size() : 0;
    }

    public Node getSmallest()
    {
        return top != null ? top.getSmallest() : null;
    }

    public Node getLargest()
    {
        return top != null ? top.getLargest() : null;
    }

    public Node getNotSmaller(Comparable reference)
    {
        Node candidate = null;
        for(Node node = top; node != null;)
            if(node.element.compareTo(reference) < 0)
            {
                if(node.right == null)
                    return candidate;
                node = node.right;
            } else
            {
                candidate = node;
                if(node.left == null)
                    return candidate;
                node = node.left;
            }

        return null;
    }

    public Node getNotLarger(Comparable reference)
    {
        Node candidate = null;
        for(Node node = top; node != null;)
            if(node.element.compareTo(reference) > 0)
            {
                if(node.left == null)
                    return candidate;
                node = node.left;
            } else
            {
                candidate = node;
                if(node.right == null)
                    return candidate;
                node = node.right;
            }

        return null;
    }

    private Node top;

}
