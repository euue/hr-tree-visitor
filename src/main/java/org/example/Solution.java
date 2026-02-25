package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Solution {

    public static Tree solve() {
        //read the tree from STDIN and return its root as a return value of this function

        try (BufferedReader reader = Reader.getReader()) {

            String line = reader.readLine();
            int n = Integer.valueOf(line.trim());

            // read list of x values
            String xLine = reader.readLine();
            String[] xNum = xLine.split(" ");
            List<Integer> listOfX = new ArrayList<Integer>();
            for (String x : xNum) {
                listOfX.add(Integer.parseInt(x));
            }

            // read list of c values
            String cLine = reader.readLine();
            String[] cNum = cLine.split(" ");
            List<Color> listOfC = new ArrayList<Color>();
            for (String c : cNum) {
                if ("0".equals(c)) {
                    listOfC.add(Color.RED);
                } else {
                    listOfC.add(Color.GREEN);
                }

            }

            Map<Integer, List<Integer>> graph = new LinkedHashMap<Integer, List<Integer>>();
            List<List<Integer>> edges = new ArrayList<List<Integer>>();
            String singleEdge = reader.readLine();
            while (!"x".equals(singleEdge)) {
                String[] edgeStringVal = singleEdge.split(" ");
                List<Integer> edgePair = new ArrayList<Integer>();
                edgePair.add(Integer.valueOf(edgeStringVal[0]));
                edgePair.add(Integer.valueOf(edgeStringVal[1]));
                Collections.sort(edgePair);

                edges.add(edgePair);


                singleEdge = reader.readLine();
            }

            // Ensure root exists in map
            graph.put(1, new ArrayList<Integer>());

            while (edges.size() > 0) {
                for (int i = 0; i < edges.size(); i++) {
                    List<Integer> item = edges.get(i);

                    // check if any of the values from item is in the graph
                    if (graph.containsKey(item.get(0)) || graph.containsKey(item.get(1))) {
                        processEdge(item, graph);

                        edges.remove(i);
                        i--;
                    }
                }
            }

            for (List<Integer> edgePair : edges) {
                processEdge(edgePair, graph);
            }

            Tree root = getChildTree(1, 0, graph, listOfX, listOfC);

            return root;
        } catch (IOException e) {
            // nothing to do in this case
            System.out.println("IOException caught" + e);
        }
        return null;
    }

    private static void processEdge(List<Integer> edgePair, Map<Integer, List<Integer>> graph) {
        int edgeA = edgePair.get(0);
        int edgeB = edgePair.get(1);

        if (graph.containsKey(edgeA)) {
            // Add child to parent's list
            graph.get(edgeA).add(edgeB);

            // Ensure child also appears as a key (even if it has no children)
            if (!graph.containsKey(edgeB)) {
                graph.put(edgeB, new ArrayList<Integer>());
            }
        } else if (graph.containsKey(edgeB)) {
            // Add child to parent's list
            graph.get(edgeB).add(edgeA);

            // Ensure child also appears as a key (even if it has no children)
            if (!graph.containsKey(edgeA)) {
                graph.put(edgeA, new ArrayList<Integer>());
            }
        } else {
            throw new IllegalArgumentException("Both edgeA and edgeB are not present in the graph");
        }
    }

    private static Tree getChildTree(int index, int depth, Map<Integer, List<Integer>> graph, List<Integer> listOfX, List<Color> listOfC) {
        List<Integer> children = graph.get(index);
        int value = listOfX.get(index -1);
        Color color = listOfC.get(index -1);

        if (isLeaf(children)) {
            return new TreeLeaf(value, color, depth);
        } else {
            TreeNode treeNode = new TreeNode(value, color, depth);
            for (Integer child : children) {
                Tree childTree = getChildTree(child, depth + 1, graph, listOfX, listOfC);
                treeNode.addChild(childTree);
            }

            return treeNode;
        }
    }

    private static boolean isLeaf(List<Integer> children) {
        return children == null || children.isEmpty();
    }




    public static void main(String[] args) {
        Tree root = solve();
        SumInLeavesVisitor vis1 = new SumInLeavesVisitor();
        ProductOfRedNodesVisitor vis2 = new ProductOfRedNodesVisitor();
        FancyVisitor vis3 = new FancyVisitor();

        root.accept(vis1);
        root.accept(vis2);
        root.accept(vis3);

        int res1 = vis1.getResult();
        int res2 = vis2.getResult();
        int res3 = vis3.getResult();

        System.out.println(res1);
        System.out.println(res2);
        System.out.println(res3);
    }
}
