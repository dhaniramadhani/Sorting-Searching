public class MahasiswaBerprestasi24 {
    Mahasiswa24[] listMhs = new Mahasiswa24[5];
    int idx;

    void tambah(Mahasiswa24 m){
        if(idx < listMhs.length){
            listMhs[idx] = m;
            idx++;
        } else {
            System.out.println("Data sudah penuh!");
        }
    }
    void tampil(){
    for(int i = 0; i < idx; i++){
        listMhs[i].tampilInformasi();
    }
}
void bubbleSort(){
        for(int i = 0; i < idx-1; i++){
            for(int j = 1; j < idx-i; j++){
                if(listMhs[j].ipk > listMhs[j-1].ipk){
                    Mahasiswa24 temp = listMhs[j];
                    listMhs[j] = listMhs[j-1];
                    listMhs[j-1] = temp;
                }
            }
        }
    }
    void selectionSort(){
    for(int i = 0; i < idx-1; i++){
        int min = i;

        for(int j = i+1; j < idx; j++){
            if(listMhs[j].ipk < listMhs[min].ipk){
                min = j;
            }
        }
        Mahasiswa24 temp = listMhs[min];
        listMhs[min] = listMhs[i];
        listMhs[i] = temp;
    }
}
void insertionSortDESC(){
    for(int i = 1; i < idx; i++){
        Mahasiswa24 temp = listMhs[i];
        int j = i;

        while(j > 0 && listMhs[j-1].ipk < temp.ipk){
            listMhs[j] = listMhs[j-1];
            j--;
        }

        listMhs[j] = temp;
    }
}
int sequentialSearch(double cari){
    int posisi = -1;

    for(int j = 0; j < idx; j++){
        if(listMhs[j].ipk == cari){
            posisi = j;
            break;
        }
    }
    return posisi;
}
void tampilPosisi(double x, int pos){
    if (pos!= -1) {
        System.out.println("Data Mahasiswa Dengan IPK: "+x+" Ditemukan Pada Indeks "+pos);
    }else{
        System.out.println("Data "+x+" Tidak Ditemukan");
    }
}
void tampilDataSearch(double x, int pos){
    if(pos != -1){
        System.out.println("NIM   : " + listMhs[pos].nim);
        System.out.println("Nama  : " + listMhs[pos].nama);
        System.out.println("Kelas : " + listMhs[pos].kelas);
        System.out.println("IPK   : " + x);
    } else {
        System.out.println("Data tidak ditemukan");
    }
}
int findBinarySearch(double cari, int left, int right){
    int mid;

    if(right >= left){
        mid = (left + right) / 2;

        if(listMhs[mid].ipk == cari){
            return mid;
        } 
        else if(listMhs[mid].ipk < cari){
            return findBinarySearch(cari, left, mid-1);
        } else {
            return findBinarySearch(cari, mid+1, right);
        }
    }
    return -1;
}

}

