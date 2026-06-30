package project;

/**
 * The project.Graph class represents a graph data structure.
 * It can be used to model connections between profiles in the social network.
 *
 * Each profile is represented by a Node, and connections are represented by Edges.
 *
 * Manal Sawli
 */
public class Graph {

    /**
     * Inner class Node represents a node in the graph.
     * Each node has a label (usually a username or company name)
     * and a list of edges to other nodes.
     */
    private class Node implements Comparable {
        private Comparable label; // Node label ( username)
        private Vector edges; // List of edges from this node (Vector<Edge>)

        /**
         * Constructor for Node
         * @param label label of the node
         */
        public Node(Comparable label) {
            this.label = label;
            this.edges = new Vector(); // Initialize the edge list
        }

        /**
         * Add an edge from this node to another node
         * @param e edge to add
         */
        public void addEdge(Edge e) {
            edges.addLast(e);
        }

        /**
         * Getter for the node label
         * @return node label
         */
        public Comparable getLabel() {
            return label;
        }

        /**
         * Compare nodes based on their label
         * @param o another Node
         * @return comparison result
         */
        @Override
        public int compareTo(Object o) {
            Node n = (Node) o;
            return label.compareTo(n.label); // Compare labels
        }
    }

    /**
     * Inner class Edge represents an edge in the graph.
     * An edge connects this node to another node (toNode).
     */
    private class Edge implements Comparable {
        private Node toNode; // Destination node

        /**
         * Constructor for Edge
         * @param toNode destination node
         */
        public Edge(Node toNode) {
            this.toNode = toNode;
        }

        /**
         * Getter for the destination node
         * @return destination node
         */
        public Node getToNode() {
            return toNode;
        }

        /**
         * Compare edges based on their destination node
         * @param o another Edge
         * @return comparison result
         */
        @Override
        public int compareTo(Object o) {
            Edge e = (Edge) o;
            return toNode.compareTo(e.toNode);
        }
    }

    private Vector nodes; // List of all nodes in the graph (Vector<Nod>)

    /**
     * Constructor for Graph
     * Initializes the node list
     */
    public Graph() {
        nodes = new Vector();
    }

    /**
     * Add a node if it does not exist yet
     * @param label label of the node
     */
    public void addNodeIfAbsent(Comparable label) {
        if (findNode(label) == null) {
            nodes.addLast(new Node(label));
        }
    }

    /**
     * Add a node
     * @param label label of the node
     */
    public void addNode(Comparable label) {
        nodes.addLast(new Node(label));
    }

    /**
     * Add an edge between two existing nodes
     * @param label1 label of the first node
     * @param label2 label of the second node
     */
    public void addEdge(Comparable label1, Comparable label2) {
        Node n1 = findNode(label1);
        Node n2 = findNode(label2);
        if (n1 != null && n2 != null) {
            n1.addEdge(new Edge(n2));
        }
    }

    /**
     * Check if a node with the given label exists in the graph
     * @param label node label to search
     * @return true if the node exists, false otherwise
     */
    public boolean containsNode(Comparable label) {
        return findNode(label) != null;
    }

    /**
     * Find a node in the graph by its label
     * @param label node label to search
     * @return node if found, otherwise null
     */
    public Node findNode(Comparable label) {
        for (int i = 0; i < nodes.size(); i++) {
            Node n = (Node) nodes.get(i);
            if (n.getLabel().equals(label)) {
                return n;
            }
        }
        return null;
    }

    /**
     * Get all nodes in the graph
     * Useful for BFS or DFS traversals
     * @return vector of nodes
     */
    public Vector getNodes() {
        return nodes;
    }

    /**
     * Check if two nodes are directly connected
     * @param username1 label of the first node
     * @param username2 label of the second node
     * @return true if connected, false otherwise
     */
    public boolean areConnected(String username1, String username2) {
        Node node = findNode(username1);
        if (node == null) return false;
        for (int i = 0; i < node.edges.size(); i++) {
            Graph.Edge edge = (Graph.Edge) node.edges.get(i);
            if (edge.getToNode().getLabel().equals(username2)) return true;
        }
        return false;
    }

    /**
     * Returns the neighbors (labels) of a node
     * @param label node label
     * @return vector of neighbor labels
     */
    public Vector getNeighbors(String label) {
        Vector neighbors = new Vector();
        Node node = findNode(label);

        if (node != null) {
            for (int i = 0; i < node.edges.size(); i++) {
                Edge e = (Edge) node.edges.get(i);
                neighbors.addLast(e.getToNode().getLabel());
            }
        }
        return neighbors;
    }

}
