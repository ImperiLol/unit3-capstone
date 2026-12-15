public class PoliticalParty {
    private String name;
    private String ideology;
    private String region;
    private boolean isMainstream;
    private int lastElectionYear;
    private double voteShare;
    private Status partyStatus;
    private static int partyCount = 0;

    public PoliticalParty() {
        name = "Social Democratic Party";
        ideology = "Social Democracy";
        region = "Germany";
        isMainstream = true;
        lastElectionYear = 2025;
        voteShare = 16.4;
        partyStatus = new Status();
        partyCount++;
    }
   public PoliticalParty(String name, String ideology, String region, boolean isMainstream, int lastElectionYear, double voteShare, Status partyStatus) {
      this.name = name;
      this.ideology = ideology;
      this.region = region;
      this.isMainstream = isMainstream;
      this.lastElectionYear = lastElectionYear;
      this.voteShare = voteShare;
      this.partyStatus = partyStatus;
      partyCount++;
   }
   
