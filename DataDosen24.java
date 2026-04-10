public class DataDosen24 {
    Dosen24[] dataDosen = new Dosen24[10];
    int idx;

    void tambah(Dosen24 dsn){
        if(idx < dataDosen.length){
            dataDosen[idx] = dsn;
            idx++;
        } else {
            System.out.println("Data penuh!");
        }
    }

    void tampil(){
        for(int i = 0; i < idx; i++){
            dataDosen[i].tampil();
        }
    }


    void sortingASC(){
        for(int i = 0; i < idx-1; i++){
            for(int j = 1; j < idx-i; j++){
                if(dataDosen[j].usia < dataDosen[j-1].usia){
                    Dosen24 temp = dataDosen[j];
                    dataDosen[j] = dataDosen[j-1];
                    dataDosen[j-1] = temp;
                }
            }
        }
    }
    void sortingDSC(){
        for(int i = 0; i < idx-1; i++){
            int max = i;
            for(int j = i+1; j < idx; j++){
                if(dataDosen[j].usia > dataDosen[max].usia){
                    max = j;
                }
            }

            Dosen24 temp = dataDosen[max];
            dataDosen[max] = dataDosen[i];
            dataDosen[i] = temp;
        }
    }

    void insertionSort(){
        for(int i = 1; i < idx; i++){
            Dosen24 temp = dataDosen[i];
            int j = i;

            while(j > 0 && dataDosen[j-1].usia > temp.usia){
                dataDosen[j] = dataDosen[j-1];
                j--;
            }

            dataDosen[j] = temp;
        }
    }
}

