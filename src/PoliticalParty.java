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
        this.name = "Social Democratic Party";
        this.ideology = "Social Democracy";
        this.region = "Germany";
        this.isMainstream = true;
        this.lastElectionYear = 2025;
        this.voteShare = 16.4;
        this.partyStatus = new Status();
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

    public PoliticalParty(String name, String ideology, String region) {
        this.name = name;
        this.ideology = ideology;
        this.region = region;
        this.isMainstream = false;
        this.lastElectionYear = 2024;
        this.voteShare = 0.0;
        this.partyStatus = new Status();
        partyCount++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdeology() {
        return ideology;
    }

    public void setIdeology(String ideology) {
        this.ideology = ideology;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public boolean getIsMainstream() {
        return isMainstream;
    }

    public void setIsMainstream(boolean isMainstream) {
        this.isMainstream = isMainstream;
    }

    public int getLastElectionYear() {
        return lastElectionYear;
    }

    public void setLastElectionYear(int lastElectionYear) {
        this.lastElectionYear = lastElectionYear;
    }

    public double getVoteShare() {
        return voteShare;
    }

    public void setVoteShare(double voteShare) {
        this.voteShare = voteShare;
    }

    public Status getPartyStatus() {
        return partyStatus;
    }

    public void setPartyStatus(Status partyStatus) {
        this.partyStatus = partyStatus;
    }

    public static int getPartyCount() {
        return partyCount;
    }

    @Override
    public String toString() {
        return "PoliticalParty{" +
                "name='" + name + '\'' +
                ", ideology='" + ideology + '\'' +
                ", region='" + region + '\'' +
                ", isMainstream=" + isMainstream +
                ", lastElectionYear=" + lastElectionYear +
                ", voteShare=" + voteShare +
                ", partyStatus=" + partyStatus +
                '}';
    }
}
