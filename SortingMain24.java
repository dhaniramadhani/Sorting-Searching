public class SortingMain24 {
    public static void main(String[] args) {
    int a[]={20,10,2,7,12};
    int b[]={30,20,2,8,14};
    int c[]={40,10,4,9,3};

    Sorting24 dataurut1 = new Sorting24(a, a.length);
    Sorting24 dataurut2 = new Sorting24(b, b.length);
    Sorting24 dataurut3 = new Sorting24(c, c.length);


    System.out.println("Data Awal 1");
    dataurut1.tampil();
    dataurut1.bubbleSort();
    System.out.println("Data sudah diurutkan dengan BUBBLE SORT (ASC)");
    dataurut1.tampil();

    System.out.println("Data Awal 2");
    dataurut2.tampil();
    dataurut2.bubbleSort();
    System.out.println("Data sudah diurutkan dengan SELECTION SORT (ASC)");
    dataurut2.tampil();    
    
    System.out.println("Data Awal 3");
    dataurut3.tampil();
    dataurut3.bubbleSort();
    System.out.println("Data sudah diurutkan dengan INSERTION SORT (ASC)");
    dataurut3.tampil();
    }
}
