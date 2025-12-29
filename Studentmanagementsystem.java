public class Studentmanagementsystem {
    public static void main(String[] args) {
        String name[]={"varshi","sudheer"};
        int roll[]={1,2};
        String course[]={"Java","Python"};
        int n=2;
        System.out.println("Display Students:");
        for (int i=0;i<n;i++){
            System.out.println(roll[i] + " " + name[i] + " " + course[i]);
        }
        //remove 1 student
        for(int i=0;i<n-2;i++){
            name[i]=name[i+2];
            roll[i]=roll[i+2];
            course[i]=course[i+2];
        }
        n--;
        System.out.println("\nDisplay After Removing:");
        for(int i=0;i<n;i++){
            System.out.println(roll[i] + " " + name[i] + " " + course[i]);
        }
            
    }
}