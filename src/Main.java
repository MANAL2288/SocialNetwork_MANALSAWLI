package project;

public class Main {
    public static void main(String[] args) {
        SocialNetwork sn = new SocialNetwork();

        // PART 1
        sn.createUserProfile("MANAL", 22);
        sn.createUserProfile("AMEL", 25);
        sn.createUserProfile("KHADIJA", 19);

        sn.createCorporateProfile("VUB");
        sn.createCorporateProfile("ULB");


        sn.postStatus("MANAL", "Hello world!", 0, 0, 101);
        sn.postStatus("MANAL", "Studying Java", 1, 0, 102);
        sn.postStatus("MANAL", "Working on project", 0, 0, 103);
        sn.postStatus("MANAL", "Happy day!", 0, 0, 104);
        sn.postStatus("MANAL", "Coffee time", 0, 0, 105);

        sn.postStatus("AMEL", "Hi everyone", 0, 25, 201);
        sn.postStatus("AMEL", "Learning algorithms", 1, 0, 202);

        sn.postStatus("KHADIJA", "This is fun", 0, 0, 301);


        sn.postAd("VUB", "welcome to our new exchange students!", 0, true, 401);
        sn.postAd("ULB", "bienvenue a nos etudiant internationaux!", 0, false, 402);



        sn.printWallOf("MANAL");

        sn.printWallOf("AMEL");
        sn.printWallOf("KHADIJA");

        // PART 2
        sn.connect("MANAL", "AMEL");
        sn.connect("AMEL", "KHADIJA");
        //sn.connect("MANAL", "KHADIJA");



        System.out.println("\n Lists of friends ");
        sn.printFriendListOf("MANAL");
        sn.printFriendListOf("AMEL");
        sn.printFriendListOf("KHADIJA");


        System.out.println("\n MANAL watch the wall of AMEL ");
        sn.printWallOfAFriend("MANAL", "AMEL");

        System.out.println("\nKHADIJA watches the wall of MANAL");
        sn.printWallOfAFriend("KHADIJA", "MANAL");


        sn.follow("MANAL", "VUB");
        sn.follow("AMEL", "ULB");


        int dist1 = sn.distance("MANAL", "KHADIJA");
        System.out.println("\nDistanc between MANAL AND KHADIJA : " + dist1);

        int dist2 = sn.distanceExcludeCorporate("MANAL", "KHADIJA");
        System.out.println("Distanc between MANAL AND KHADIJA (without company) : " + dist2);

        System.out.println("\npath between MANAL and KHADIJA :");
        sn.printPath("MANAL", "KHADIJA");

        System.out.println("\npath between MANAL and KHADIJA (without company) :");
        sn.printPathExcludeCorporate("MANAL", "KHADIJA");
    }
}
