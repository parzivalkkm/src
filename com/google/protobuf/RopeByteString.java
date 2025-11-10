// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RopeByteString.java

package com.google.protobuf;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            ByteString, Utf8, CodedInputStream, ByteOutput

final class RopeByteString extends ByteString
{
    private class RopeInputStream extends InputStream
    {

        public int read(byte b[], int offset, int length)
        {
            if(b == null)
                throw new NullPointerException();
            if(offset < 0 || length < 0 || length > b.length - offset)
                throw new IndexOutOfBoundsException();
            int bytesRead = readSkipInternal(b, offset, length);
            if(bytesRead == 0 && (length > 0 || availableInternal() == 0))
                return -1;
            else
                return bytesRead;
        }

        public long skip(long length)
        {
            if(length < 0L)
                throw new IndexOutOfBoundsException();
            if(length > 0x7fffffffL)
                length = 0x7fffffffL;
            return (long)readSkipInternal(null, 0, (int)length);
        }

        private int readSkipInternal(byte b[], int offset, int length)
        {
            int bytesRemaining;
            int count;
            for(bytesRemaining = length; bytesRemaining > 0; bytesRemaining -= count)
            {
                advanceIfCurrentPieceFullyRead();
                if(currentPiece == null)
                    break;
                int currentPieceRemaining = currentPieceSize - currentPieceIndex;
                count = Math.min(currentPieceRemaining, bytesRemaining);
                if(b != null)
                {
                    currentPiece.copyTo(b, currentPieceIndex, offset, count);
                    offset += count;
                }
                currentPieceIndex += count;
            }

            return length - bytesRemaining;
        }

        public int read()
            throws IOException
        {
            advanceIfCurrentPieceFullyRead();
            if(currentPiece == null)
                return -1;
            else
                return currentPiece.byteAt(currentPieceIndex++) & 0xff;
        }

        public int available()
            throws IOException
        {
            return availableInternal();
        }

        public boolean markSupported()
        {
            return true;
        }

        public void mark(int readAheadLimit)
        {
            mark = currentPieceOffsetInRope + currentPieceIndex;
        }

        public synchronized void reset()
        {
            initialize();
            readSkipInternal(null, 0, mark);
        }

        private void initialize()
        {
            pieceIterator = new PieceIterator(RopeByteString.this);
            currentPiece = pieceIterator.next();
            currentPieceSize = currentPiece.size();
            currentPieceIndex = 0;
            currentPieceOffsetInRope = 0;
        }

        private void advanceIfCurrentPieceFullyRead()
        {
            if(currentPiece != null && currentPieceIndex == currentPieceSize)
            {
                currentPieceOffsetInRope += currentPieceSize;
                currentPieceIndex = 0;
                if(pieceIterator.hasNext())
                {
                    currentPiece = pieceIterator.next();
                    currentPieceSize = currentPiece.size();
                } else
                {
                    currentPiece = null;
                    currentPieceSize = 0;
                }
            }
        }

        private int availableInternal()
        {
            int bytesRead = currentPieceOffsetInRope + currentPieceIndex;
            return size() - bytesRead;
        }

        private PieceIterator pieceIterator;
        private ByteString.LeafByteString currentPiece;
        private int currentPieceSize;
        private int currentPieceIndex;
        private int currentPieceOffsetInRope;
        private int mark;
        final RopeByteString this$0;

        public RopeInputStream()
        {
            this$0 = RopeByteString.this;
            super();
            initialize();
        }
    }

    private static final class PieceIterator
        implements Iterator
    {

        private ByteString.LeafByteString getLeafByLeft(ByteString root)
        {
            ByteString pos;
            RopeByteString rbs;
            for(pos = root; pos instanceof RopeByteString; pos = rbs.left)
            {
                rbs = (RopeByteString)pos;
                breadCrumbs.push(rbs);
            }

            return (ByteString.LeafByteString)pos;
        }

        private ByteString.LeafByteString getNextNonEmptyLeaf()
        {
            ByteString.LeafByteString result;
            do
            {
                if(breadCrumbs == null || breadCrumbs.isEmpty())
                    return null;
                result = getLeafByLeft(((RopeByteString)breadCrumbs.pop()).right);
            } while(result.isEmpty());
            return result;
        }

        public boolean hasNext()
        {
            return next != null;
        }

        public ByteString.LeafByteString next()
        {
            if(next == null)
            {
                throw new NoSuchElementException();
            } else
            {
                ByteString.LeafByteString result = next;
                next = getNextNonEmptyLeaf();
                return result;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        private final ArrayDeque breadCrumbs;
        private ByteString.LeafByteString next;

        private PieceIterator(ByteString root)
        {
            if(root instanceof RopeByteString)
            {
                RopeByteString rbs = (RopeByteString)root;
                breadCrumbs = new ArrayDeque(rbs.getTreeDepth());
                breadCrumbs.push(rbs);
                next = getLeafByLeft(rbs.left);
            } else
            {
                breadCrumbs = null;
                next = (ByteString.LeafByteString)root;
            }
        }

    }

    private static class Balancer
    {

        private ByteString balance(ByteString left, ByteString right)
        {
            doBalance(left);
            doBalance(right);
            ByteString partialString;
            ByteString newLeft;
            for(partialString = (ByteString)prefixesStack.pop(); !prefixesStack.isEmpty(); partialString = new RopeByteString(newLeft, partialString))
                newLeft = (ByteString)prefixesStack.pop();

            return partialString;
        }

        private void doBalance(ByteString root)
        {
            if(root.isBalanced())
                insert(root);
            else
            if(root instanceof RopeByteString)
            {
                RopeByteString rbs = (RopeByteString)root;
                doBalance(rbs.left);
                doBalance(rbs.right);
            } else
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Has a new type of ByteString been created? Found ").append(root.getClass()).toString());
            }
        }

        private void insert(ByteString byteString)
        {
            int depthBin = getDepthBinForLength(byteString.size());
            int binEnd = RopeByteString.minLength(depthBin + 1);
            if(prefixesStack.isEmpty() || ((ByteString)prefixesStack.peek()).size() >= binEnd)
            {
                prefixesStack.push(byteString);
            } else
            {
                int binStart = RopeByteString.minLength(depthBin);
                ByteString newTree;
                ByteString left;
                for(newTree = (ByteString)prefixesStack.pop(); !prefixesStack.isEmpty() && ((ByteString)prefixesStack.peek()).size() < binStart; newTree = new RopeByteString(left, newTree))
                    left = (ByteString)prefixesStack.pop();

                newTree = new RopeByteString(newTree, byteString);
                do
                {
                    if(prefixesStack.isEmpty())
                        break;
                    depthBin = getDepthBinForLength(newTree.size());
                    binEnd = RopeByteString.minLength(depthBin + 1);
                    if(((ByteString)prefixesStack.peek()).size() >= binEnd)
                        break;
                    ByteString left = (ByteString)prefixesStack.pop();
                    newTree = new RopeByteString(left, newTree);
                } while(true);
                prefixesStack.push(newTree);
            }
        }

        private int getDepthBinForLength(int length)
        {
            int depth = Arrays.binarySearch(RopeByteString.minLengthByDepth, length);
            if(depth < 0)
            {
                int insertionPoint = -(depth + 1);
                depth = insertionPoint - 1;
            }
            return depth;
        }

        private final ArrayDeque prefixesStack;


        private Balancer()
        {
            prefixesStack = new ArrayDeque();
        }

    }


    private RopeByteString(ByteString left, ByteString right)
    {
        this.left = left;
        this.right = right;
        leftLength = left.size();
        totalLength = leftLength + right.size();
        treeDepth = Math.max(left.getTreeDepth(), right.getTreeDepth()) + 1;
    }

    static ByteString concatenate(ByteString left, ByteString right)
    {
        if(right.size() == 0)
            return left;
        if(left.size() == 0)
            return right;
        int newLength = left.size() + right.size();
        if(newLength < 128)
            return concatenateBytes(left, right);
        if(left instanceof RopeByteString)
        {
            RopeByteString leftRope = (RopeByteString)left;
            if(leftRope.right.size() + right.size() < 128)
            {
                ByteString newRight = concatenateBytes(leftRope.right, right);
                return new RopeByteString(leftRope.left, newRight);
            }
            if(leftRope.left.getTreeDepth() > leftRope.right.getTreeDepth() && leftRope.getTreeDepth() > right.getTreeDepth())
            {
                ByteString newRight = new RopeByteString(leftRope.right, right);
                return new RopeByteString(leftRope.left, newRight);
            }
        }
        int newDepth = Math.max(left.getTreeDepth(), right.getTreeDepth()) + 1;
        if(newLength >= minLength(newDepth))
            return new RopeByteString(left, right);
        else
            return (new Balancer()).balance(left, right);
    }

    private static ByteString concatenateBytes(ByteString left, ByteString right)
    {
        int leftSize = left.size();
        int rightSize = right.size();
        byte bytes[] = new byte[leftSize + rightSize];
        left.copyTo(bytes, 0, 0, leftSize);
        right.copyTo(bytes, 0, leftSize, rightSize);
        return ByteString.wrap(bytes);
    }

    static RopeByteString newInstanceForTest(ByteString left, ByteString right)
    {
        return new RopeByteString(left, right);
    }

    static int minLength(int depth)
    {
        if(depth >= minLengthByDepth.length)
            return 0x7fffffff;
        else
            return minLengthByDepth[depth];
    }

    public byte byteAt(int index)
    {
        checkIndex(index, totalLength);
        return internalByteAt(index);
    }

    byte internalByteAt(int index)
    {
        if(index < leftLength)
            return left.internalByteAt(index);
        else
            return right.internalByteAt(index - leftLength);
    }

    public int size()
    {
        return totalLength;
    }

    public ByteString.ByteIterator iterator()
    {
        return new ByteString.AbstractByteIterator() {

            private ByteString.ByteIterator nextPiece()
            {
                return pieces.hasNext() ? pieces.next().iterator() : null;
            }

            public boolean hasNext()
            {
                return current != null;
            }

            public byte nextByte()
            {
                if(current == null)
                    throw new NoSuchElementException();
                byte b = current.nextByte();
                if(!current.hasNext())
                    current = nextPiece();
                return b;
            }

            final PieceIterator pieces;
            ByteString.ByteIterator current;
            final RopeByteString this$0;

            
            {
                this.this$0 = RopeByteString.this;
                super();
                pieces = new PieceIterator(RopeByteString.this);
                current = nextPiece();
            }
        }
;
    }

    protected int getTreeDepth()
    {
        return treeDepth;
    }

    protected boolean isBalanced()
    {
        return totalLength >= minLength(treeDepth);
    }

    public ByteString substring(int beginIndex, int endIndex)
    {
        int length = checkRange(beginIndex, endIndex, totalLength);
        if(length == 0)
            return ByteString.EMPTY;
        if(length == totalLength)
            return this;
        if(endIndex <= leftLength)
            return left.substring(beginIndex, endIndex);
        if(beginIndex >= leftLength)
        {
            return right.substring(beginIndex - leftLength, endIndex - leftLength);
        } else
        {
            ByteString leftSub = left.substring(beginIndex);
            ByteString rightSub = right.substring(0, endIndex - leftLength);
            return new RopeByteString(leftSub, rightSub);
        }
    }

    protected void copyToInternal(byte target[], int sourceOffset, int targetOffset, int numberToCopy)
    {
        if(sourceOffset + numberToCopy <= this.leftLength)
            left.copyToInternal(target, sourceOffset, targetOffset, numberToCopy);
        else
        if(sourceOffset >= this.leftLength)
        {
            right.copyToInternal(target, sourceOffset - this.leftLength, targetOffset, numberToCopy);
        } else
        {
            int leftLength = this.leftLength - sourceOffset;
            left.copyToInternal(target, sourceOffset, targetOffset, leftLength);
            right.copyToInternal(target, 0, targetOffset + leftLength, numberToCopy - leftLength);
        }
    }

    public void copyTo(ByteBuffer target)
    {
        left.copyTo(target);
        right.copyTo(target);
    }

    public ByteBuffer asReadOnlyByteBuffer()
    {
        ByteBuffer byteBuffer = ByteBuffer.wrap(toByteArray());
        return byteBuffer.asReadOnlyBuffer();
    }

    public List asReadOnlyByteBufferList()
    {
        List result = new ArrayList();
        ByteString.LeafByteString byteString;
        for(PieceIterator pieces = new PieceIterator(this); pieces.hasNext(); result.add(byteString.asReadOnlyByteBuffer()))
            byteString = pieces.next();

        return result;
    }

    public void writeTo(OutputStream outputStream)
        throws IOException
    {
        left.writeTo(outputStream);
        right.writeTo(outputStream);
    }

    void writeToInternal(OutputStream out, int sourceOffset, int numberToWrite)
        throws IOException
    {
        if(sourceOffset + numberToWrite <= leftLength)
            left.writeToInternal(out, sourceOffset, numberToWrite);
        else
        if(sourceOffset >= leftLength)
        {
            right.writeToInternal(out, sourceOffset - leftLength, numberToWrite);
        } else
        {
            int numberToWriteInLeft = leftLength - sourceOffset;
            left.writeToInternal(out, sourceOffset, numberToWriteInLeft);
            right.writeToInternal(out, 0, numberToWrite - numberToWriteInLeft);
        }
    }

    void writeTo(ByteOutput output)
        throws IOException
    {
        left.writeTo(output);
        right.writeTo(output);
    }

    void writeToReverse(ByteOutput output)
        throws IOException
    {
        right.writeToReverse(output);
        left.writeToReverse(output);
    }

    protected String toStringInternal(Charset charset)
    {
        return new String(toByteArray(), charset);
    }

    public boolean isValidUtf8()
    {
        int leftPartial = left.partialIsValidUtf8(0, 0, leftLength);
        int state = right.partialIsValidUtf8(leftPartial, 0, right.size());
        return state == 0;
    }

    protected int partialIsValidUtf8(int state, int offset, int length)
    {
        int toIndex = offset + length;
        if(toIndex <= this.leftLength)
            return left.partialIsValidUtf8(state, offset, length);
        if(offset >= this.leftLength)
        {
            return right.partialIsValidUtf8(state, offset - this.leftLength, length);
        } else
        {
            int leftLength = this.leftLength - offset;
            int leftPartial = left.partialIsValidUtf8(state, offset, leftLength);
            return right.partialIsValidUtf8(leftPartial, 0, length - leftLength);
        }
    }

    public boolean equals(Object other)
    {
        if(other == this)
            return true;
        if(!(other instanceof ByteString))
            return false;
        ByteString otherByteString = (ByteString)other;
        if(totalLength != otherByteString.size())
            return false;
        if(totalLength == 0)
            return true;
        int thisHash = peekCachedHashCode();
        int thatHash = otherByteString.peekCachedHashCode();
        if(thisHash != 0 && thatHash != 0 && thisHash != thatHash)
            return false;
        else
            return equalsFragments(otherByteString);
    }

    private boolean equalsFragments(ByteString other)
    {
        int thisOffset = 0;
        Iterator thisIter = new PieceIterator(this);
        ByteString.LeafByteString thisString = (ByteString.LeafByteString)thisIter.next();
        int thatOffset = 0;
        Iterator thatIter = new PieceIterator(other);
        ByteString.LeafByteString thatString = (ByteString.LeafByteString)thatIter.next();
        int pos = 0;
        do
        {
            int thisRemaining = thisString.size() - thisOffset;
            int thatRemaining = thatString.size() - thatOffset;
            int bytesToCompare = Math.min(thisRemaining, thatRemaining);
            boolean stillEqual = thisOffset != 0 ? thatString.equalsRange(thisString, thisOffset, bytesToCompare) : thisString.equalsRange(thatString, thatOffset, bytesToCompare);
            if(!stillEqual)
                return false;
            pos += bytesToCompare;
            if(pos >= totalLength)
                if(pos == totalLength)
                    return true;
                else
                    throw new IllegalStateException();
            if(bytesToCompare == thisRemaining)
            {
                thisOffset = 0;
                thisString = (ByteString.LeafByteString)thisIter.next();
            } else
            {
                thisOffset += bytesToCompare;
            }
            if(bytesToCompare == thatRemaining)
            {
                thatOffset = 0;
                thatString = (ByteString.LeafByteString)thatIter.next();
            } else
            {
                thatOffset += bytesToCompare;
            }
        } while(true);
    }

    protected int partialHash(int h, int offset, int length)
    {
        int toIndex = offset + length;
        if(toIndex <= this.leftLength)
            return left.partialHash(h, offset, length);
        if(offset >= this.leftLength)
        {
            return right.partialHash(h, offset - this.leftLength, length);
        } else
        {
            int leftLength = this.leftLength - offset;
            int leftPartial = left.partialHash(h, offset, leftLength);
            return right.partialHash(leftPartial, 0, length - leftLength);
        }
    }

    public CodedInputStream newCodedInput()
    {
        return CodedInputStream.newInstance(asReadOnlyByteBufferList(), true);
    }

    public InputStream newInput()
    {
        return new RopeInputStream();
    }

    Object writeReplace()
    {
        return ByteString.wrap(toByteArray());
    }

    private void readObject(ObjectInputStream in)
        throws IOException
    {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }


    static final int minLengthByDepth[] = {
        1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 
        89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 
        10946, 17711, 28657, 46368, 0x12511, 0x1da31, 0x2ff42, 0x4d973, 0x7d8b5, 0xcb228, 
        0x148add, 0x213d05, 0x35c7e2, 0x5704e7, 0x8cccc9, 0xe3d1b0, 0x1709e79, 0x2547029, 0x3c50ea2, 0x6197ecb, 
        0x9de8d6d, 0xff80c38, 0x19d699a5, 0x29cea5dd, 0x43a53f82, 0x6d73e55f, 0x7fffffff
    };
    private final int totalLength;
    private final ByteString left;
    private final ByteString right;
    private final int leftLength;
    private final int treeDepth;
    private static final long serialVersionUID = 1L;



}
