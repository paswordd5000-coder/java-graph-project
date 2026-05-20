// 前回の演習で作成した Graph.java をこれへ上書きコピーし、
// 課題1で指定された拡張を施せ。
//
// （なお、前回のGraphクラスを継承した新たなクラスとして作成しても構わない）
//

import java.util.*;
import java.io.*;

class Edge {
    private int to;
    private double weight;

    Edge(int to, double weight) {
        this.to = to;
        this.weight = weight;
    }

    int To() {
        return to;
    }

    double Weight() {
        return weight;
    }

    @Override
    public String toString() {
        return to + "@" + weight;
    }
}

class Node {
    int id;
    ArrayList<Edge> list;

    Node(int id) {
        this.id = id;
        list = new ArrayList<>();
    }

    Node(int id, String line) {
        this(id);

        String[] sp1 = line.split(":");
        if (sp1.length != 2) return;

        String[] neighbors = sp1[1].trim().split(",");

        for (String s : neighbors) {
            if (!s.trim().isEmpty()) {
                String[] parts = s.trim().split("@");
                if (parts.length == 2) {
                    int nid = Integer.parseInt(parts[0].trim());
                    double weight = Double.parseDouble(parts[1].trim());
                    addToList(nid, weight);
                }
            }
        }
    }

    void addToList(int nid, double weight) {
        list.add(new Edge(nid, weight));
    }

    ArrayList<Edge> getList() {
        return list;
    }

    String toTextLine() {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(":");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).toString());
            if (i < list.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }
}

public class Graph {
    ArrayList<Node> nodes;

    public Graph() {
        nodes = new ArrayList<>();
    }

    public void printGraph() {
        for (Node node : nodes) {
            System.out.println(node.toTextLine());
        }
    }

    public void loadGraph(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            nodes.clear();
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] sp = line.split(":");
                if (sp.length != 2) continue;
                int id = Integer.parseInt(sp[0].trim());
                while (nodes.size() <= id) nodes.add(null);
                nodes.set(id, new Node(id, line));
            }
            for (int i = 0; i < nodes.size(); i++) {
                if (nodes.get(i) == null) {
                    nodes.set(i, new Node(i));
                }
            }
        } catch (IOException e) {
            System.err.println("エラー：" + e.getMessage());
        }
    }

    public ArrayList<Node> getNodes() {
        return nodes;
    }
}
