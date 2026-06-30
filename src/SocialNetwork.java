package project;

/**
 * project.SocialNetwork implements the project.iSocialNetwork interface.
 * It manages user profiles, corporate profiles, connections, status updates, and advertisements.
 *
 * Manal Sawli
 */
public class SocialNetwork implements iSocialNetwork {

    /** Vector of user profiles */
    private Vector users;

    /** Vector of corporate profiles */
    private Vector companies;

    /** Tree of ads posted by companies */
    private Tree ads;

    /** Graph representing connections between users and companies */
    private Graph connections;

    /**
     * Constructor for SocialNetwork
     * Initializes empty vectors for users, companies, ads tree, and a new connections graph
     */
    public SocialNetwork() {
        users = new Vector();
        companies = new Vector();
        ads = new Tree();
        connections = new Graph();
    }

    /**
     * Creates a user profile and adds it to the network
     *
     * @param username The username of the new user
     * @param age Age of the user
     */
    @Override
    public void createUserProfile(String username, int age) {
        // Check if user already exists
        for (int i = 0; i < users.size(); i++) {
            UserProfile u1 = (UserProfile) users.get(i);
            if (u1.getUsername().equals(username)) {
                System.out.println("User already exists");
                return;
            }
        }
        users.addLast(new UserProfile(username, age));
    }

    /**
     * Creates a corporate profile and adds it to the network
     *
     * @param companyName Name of the company
     */
    @Override
    public void createCorporateProfile(String companyName) {
        // Check if company already exists
        for (int i = 0; i < companies.size(); i++) {
            CorporateProfile company = (CorporateProfile) companies.get(i);
            if (company.getCompanyName().equals(companyName)) {
                System.out.println("Company already exists");
                return;
            }
        }
        companies.addLast(new CorporateProfile(companyName));
    }

    /**
     * Posts a status update for a user
     *
     * @param username The username posting the status
     * @param status The status content
     * @param privacy Privacy level (0=public,1=friends,2=private)
     * @param ageLimit Minimum age required to view
     * @param timestamp Timestamp of the post
     */
    @Override
    public void postStatus(String username, String status, int privacy, int ageLimit, int timestamp) {
        for (int i = 0; i < users.size(); i++) {
            UserProfile u1 = (UserProfile) users.get(i);
            if (u1.getUsername().equals(username)) {
                StatusUpdate newStatus = new StatusUpdate(status, username, privacy, ageLimit, timestamp);
                u1.addStatus(newStatus);
                return;
            }
        }
        System.out.println("User " + username + " not found");
    }

    /**
     * Posts an advertisement for a company
     *
     * @param companyName Name of the company
     * @param ad The ad content
     * @param ageLimit Minimum age to view
     * @param paid Whether the ad is paid
     * @param timestamp Timestamp of the ad
     */
    @Override
    public void postAd(String companyName, String ad, int ageLimit, boolean paid, int timestamp) {
        for (int i = 0; i < companies.size(); i++) {
            CorporateProfile c = (CorporateProfile) companies.get(i);
            if (c.getCompanyName().equals(companyName)) {
                ads.insert(new Ad(ad, companyName, ageLimit, paid, timestamp));
                return;
            }
        }
    }

    /**
     * Connects two users bidirectionally
     *
     * @param username1 first user
     * @param username2 second user
     */
    @Override
    public void connect(String username1, String username2) {
        connections.addNodeIfAbsent(username1);
        connections.addNodeIfAbsent(username2);
        connections.addEdge(username1, username2);
        connections.addEdge(username2, username1); // bidirectional connection
    }

    /**
     * User follows a corporate profile
     *
     * @param username user who follows
     * @param corporateName corporate profile to follow
     */
    @Override
    public void follow(String username, String corporateName) {
        connections.addNodeIfAbsent(username);
        connections.addNodeIfAbsent(corporateName);
        connections.addEdge(username, corporateName); // follow company
        System.out.println("You are following the " + corporateName);
    }

    /**
     * Prints all friends of a user (excluding corporate profiles)
     *
     * @param username user whose friends are printed
     */
    @Override
    public void printFriendListOf(String username) {
        Vector neighbors = connections.getNeighbors(username);

        if (neighbors.isEmpty()) {
            System.out.println("User not found");
            return;
        }

        System.out.print(username + " friends: ");

        for (int i = 0; i < neighbors.size(); i++) {
            String label = (String) neighbors.get(i);

            if (!isCorporate(label)) {
                System.out.print(label + " ");
            }
        }
        System.out.println();
    }


    /**
     * method to find a user profile by username
     */
    private UserProfile findUser(String username) {
        for (int i = 0; i < users.size(); i++) {
            UserProfile u = (UserProfile) users.get(i);
            if (u.getUsername().equals(username)) return u;
        }
        return null;
    }

    /**
     * Prints the wall of a friend with privacy and age checks
     * Only displays status updates that the viewer is allowed to see based on:
     * - Privacy settings (public or friends-only)
     * - Age restrictions
     *
     * @param username The username of the viewer
     * @param friendUsername The username of the friend whose wall to display
     */
    @Override
    public void printWallOfAFriend(String username, String friendUsername) {
        // Find both user profiles
        UserProfile viewer = findUser(username);
        UserProfile friend = findUser(friendUsername);

        // Check if both users exist
        if (viewer == null || friend == null) {
            System.out.println("User not found");
            return;
        }

        // Verify that the two users are connected (friends)
        if (!connections.areConnected(username, friendUsername)) {
            System.out.println(username + " is not connected with " + friendUsername);
            return;
        }

        System.out.println(friendUsername + "'s wall (friend view):");

        // Store viewer's age for privacy checks
        final int viewerAge = viewer.getAge();

        // Traverse the friend's wall and filter status updates
        friend.getWall().traverseInOrder(new Tree.TreeAction() {
            @Override
            public void run(Tree.TreeNode n) {
                StatusUpdate s = (StatusUpdate) n.getValue();
                // Display only if privacy allows (0=public, 1=friends) and age requirement is met
                if (s.getPrivacy() <= 1 && viewerAge >= s.getAgeLimit()) {
                    System.out.println(s);
                }
            }
        });
    }

    /**
     * Returns distance between two users (number of steps)
     */
    @Override
    public int distance(String username1, String username2) {
        Vector path = bfs(username1, username2, false);
        if (path == null) return -1;
        return path.size() - 1; // distance = number of nodes - 1
    }

    /**
     * Returns distance excluding corporate profiles
     */
    @Override
    public int distanceExcludeCorporate(String username1, String username2) {
        Vector path = bfs(username1, username2, true);
        if (path == null) return -1;
        return path.size() - 1;
    }

    /**
     * Prints the path between two users
     */
    @Override
    public void printPath(String username1, String username2) {
        Vector path = bfs(username1, username2, false);
        if (path == null) {
            System.out.println("No path between " + username1 + " and " + username2);
        } else {
            printPathVector(path);
        }
    }

    /**
     * Prints the path excluding corporate profiles
     */
    @Override
    public void printPathExcludeCorporate(String username1, String username2) {
        Vector path = bfs(username1, username2, true);
        if (path == null) {
            System.out.println("No path (excluding corporate) between " + username1 + " and " + username2);
        } else {
            printPathVector(path);
        }
    }

    /**
     *  method to print a path vector in "A -> B -> C" format
     */
    private void printPathVector(Vector path) {
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }

    /**
     * Breadth-First Search that returns the shortest path between two users.
     * Corporate profiles can optionally be excluded.
     *
     * @param startLabel starting user
     * @param endLabel target user
     * @param excludeCorporate true to ignore corporate profiles
     * @return Vector containing the path from start to end, or null if no path exists
     */
    private Vector bfs(String startLabel, String endLabel, boolean excludeCorporate) {

        // Case 1 start and end are th same
        if (startLabel.equals(endLabel)) {
            Vector path = new Vector();
            path.addLast(startLabel);
            return path;
        }

        // Check that both users exist
        if (!connections.containsNode(startLabel) || !connections.containsNode(endLabel)) {
            return null;
        }

        // Queue for BFS traversal
        Vector queue = new Vector();
        // Stores the path corresponding to each queued node
        Vector paths = new Vector();
        Vector visited = new Vector();

        // Initialize BFS
        queue.addLast(startLabel);
        visited.addLast(startLabel);

        Vector initialPath = new Vector();
        initialPath.addLast(startLabel);
        paths.addLast(initialPath);

        // BFS loop
        while (!queue.isEmpty()) {

            // current user and its path
            String current = (String) queue.removeFirst();
            Vector currentPath = (Vector) paths.removeFirst();

            // Get neighbors
            Vector neighbors = connections.getNeighbors(current);

            for (int i = 0; i < neighbors.size(); i++) {
                String neighbor = (String) neighbors.get(i);

                // Skip corporate profiles if required
                if (excludeCorporate && isCorporate(neighbor)) {
                    continue;
                }

                // Process only unvisited neighbors
                if (!visited.contains(neighbor)) {
                    visited.addLast(neighbor);

                    // Build new path
                    Vector newPath = new Vector();
                    for (int j = 0; j < currentPath.size(); j++) {
                        newPath.addLast(currentPath.get(j));
                    }
                    newPath.addLast(neighbor);

                    // Target found so return shortest path
                    if (neighbor.equals(endLabel)) {
                        return newPath;
                    }

                    // Continue BFS
                    queue.addLast(neighbor);
                    paths.addLast(newPath);
                }
            }
        }

        // No path found
        return null;
    }


    /**
     * Checks if a name is a corporate profile
     */
    private boolean isCorporate(String name) {
        for (int i = 0; i < companies.size(); i++) {
            CorporateProfile c = (CorporateProfile) companies.get(i);
            if (c.getCompanyName().equals(name)) return true;
        }
        return false;
    }

    /**
     * Prints the wall of a user including status updates and ads
     */
    @Override
    public void printWallOf(String username) {
        UserProfile user = findUser(username);

        if (user == null) {
            System.out.println("User not found");
            return;
        }

        System.out.println("\n" + username + " wall");
        System.out.println(user);

        // Collect all status updates
        final Vector statusList = new Vector();
        user.getWall().traverseInOrder(new Tree.TreeAction() {
            @Override
            public void run(Tree.TreeNode n) {
                statusList.addLast(n.getValue());
            }
        });

        // Collect all ads
        final Vector adsList = new Vector();
        ads.traverseInOrder(new Tree.TreeAction() {
            @Override
            public void run(Tree.TreeNode n) {
                adsList.addLast(n.getValue());
            }
        });

        // Print 4 status updates, then 1 ad
        int adIndex = 0;
        for (int i = 0; i < statusList.size(); i++) {
            System.out.println(statusList.get(i));

            if ((i + 1) % 4 == 0 && adIndex < adsList.size()) {
                System.out.println(adsList.get(adIndex));
                adIndex++;
            }
        }
    }
}
