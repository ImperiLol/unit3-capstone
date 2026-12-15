//Sec. Class: Status for the Party
public class Status{
   private boolean isActive; 
   private boolean isBanned;
   private int membership;
   
   public Status(){
      isActive = true;
      isBanned = false;
      membership = 75000;
   }
   
   public Status(boolean isActive, boolean isBanned, int membership){
      this.isActive = isActive;
      this.isBanned = isBanned;
      this.membership = membership;
    }
    
   public boolean isExist() {
        boolean activeCheck;
        if (isActive && !isBanned && membership >= 10000) {
            activeCheck = true;
        } else {
            activeCheck = false;
        }
        return activeCheck;
    }
public String toString() {
    return "Status[active=" + isActive + ", banned=" + isBanned + ", membership=" + membership + "]";
}
}
