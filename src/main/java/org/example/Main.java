package org.example;

import java.util.ArrayList;
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

import java.util.ArrayList;
import java.util.Scanner;

enum Color {
    RED, GREEN
}

abstract class Tree {

    private int value;
    private Color color;
    private int depth;

    public Tree(int value, Color color, int depth) {
        this.value = value;
        this.color = color;
        this.depth = depth;
    }

    public int getValue() {
        return value;
    }

    public Color getColor() {
        return color;
    }

    public int getDepth() {
        return depth;
    }

    public abstract void accept(TreeVis visitor);
}

class TreeNode extends Tree {

    private ArrayList<Tree> children = new ArrayList<>();

    public TreeNode(int value, Color color, int depth) {
        super(value, color, depth);
    }

    public void accept(TreeVis visitor) {
        visitor.visitNode(this);

        for (Tree child : children) {
            child.accept(visitor);
        }
    }

    public void addChild(Tree child) {
        children.add(child);
    }
}

class TreeLeaf extends Tree {

    public TreeLeaf(int value, Color color, int depth) {
        super(value, color, depth);
    }

    public void accept(TreeVis visitor) {
        visitor.visitLeaf(this);
    }
}

abstract class TreeVis
{
    public abstract int getResult();
    public abstract void visitNode(TreeNode node);
    public abstract void visitLeaf(TreeLeaf leaf);

}

class SumInLeavesVisitor extends TreeVis {

    private int leafValueSum = 0;

    public int getResult() {
        //implement this
        return leafValueSum;
    }

    public void visitNode(TreeNode node) {
        //implement this
    }

    public void visitLeaf(TreeLeaf leaf) {
        //implement this
        leafValueSum += leaf.getValue();
    }
}

class ProductOfRedNodesVisitor extends TreeVis {

    BigInteger result = BigInteger.ONE;
    BigInteger mod = new BigInteger("1000000007");

    public int getResult() {
        BigInteger finalResult = result.mod(mod);
        return finalResult.intValue();
    }

    public void visitNode(TreeNode node) {
        if (Color.RED == node.getColor()) {
            result = result.multiply(BigInteger.valueOf(node.getValue())).mod(mod);
        }
    }

    public void visitLeaf(TreeLeaf leaf) {
        if (Color.RED == leaf.getColor()) {
            result = result.multiply(BigInteger.valueOf(leaf.getValue())).mod(mod);
        }
    }
}

class FancyVisitor extends TreeVis {

    private int sumAtEvenDepth = 0;
    private int greenSum = 0;

    public int getResult() {
        //implement this
        return Math.abs(sumAtEvenDepth - greenSum);

    }

    public void visitNode(TreeNode node) {
        //implement this
        if (node.getDepth() % 2 == 0) {
            sumAtEvenDepth += node.getValue();
        }
    }

    public void visitLeaf(TreeLeaf leaf) {
        //implement this
        if (Color.GREEN == leaf.getColor()) {
            greenSum += leaf.getValue();
        }
    }
}

