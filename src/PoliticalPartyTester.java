public class PoliticalPartyTester {
    public static void main(String[] args) {
        PoliticalParty defaultParty = new PoliticalParty();
        Status customStatus = new Status(true, false, 120000);
        PoliticalParty fullParty = new PoliticalParty(
                "Liberal Democrats",
                "Liberalism",
                "United Kingdom",
                true,
                2024,
                12.2,
                customStatus
        );
        PoliticalParty regionalParty = new PoliticalParty(
                "Cascadia Green Alliance",
                "Green Politics",
                "Pacific Northwest"
        );

        regionalParty.setIsMainstream(true);
        regionalParty.setLastElectionYear(2026);
        regionalParty.setVoteShare(8.5);
        regionalParty.setPartyStatus(new Status(true, false, 14500));

        System.out.println("Name: " + regionalParty.getName());
        System.out.println("Ideology: " + regionalParty.getIdeology());
        System.out.println("Region: " + regionalParty.getRegion());
        System.out.println("Mainstream: " + regionalParty.getIsMainstream());
        System.out.println("Last Election Year: " + regionalParty.getLastElectionYear());
        System.out.println("Vote Share: " + regionalParty.getVoteShare());
        System.out.println("Party Status: " + regionalParty.getPartyStatus());
        System.out.println("Party Exists: " + regionalParty.getPartyStatus().isExist());

        System.out.println(defaultParty);
        System.out.println(fullParty);
        System.out.println(regionalParty);
        System.out.println("Total parties created: " + PoliticalParty.getPartyCount());
    }
}
